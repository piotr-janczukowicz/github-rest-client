package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubFullRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubCursorRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubSinceRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Map;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubRepositoryApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubRepositoryApi api() {
        return new GitHubRepositoryApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubRepositoryApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listForOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final GitHubPage<GitHubMinimalRepository> page = api().listForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.minimalRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/repos");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listForOrg_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final GitHubPage<GitHubMinimalRepository> page =
                api().listForOrg("org", RepositoriesCatalogFixtures.listRepositoriesForOrgFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.minimalRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/repos");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("type", "all");
        });
    }

    @Test
    void listForOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final GitHubPage<GitHubMinimalRepository> page = api().listForOrg("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.minimalRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/repos");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listForOrg_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final GitHubPage<GitHubMinimalRepository> page = api().listForOrg(
                        "org",
                        RepositoriesCatalogFixtures.listRepositoriesForOrgFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.minimalRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/repos");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("type", "all");
        });
    }

    @Test
    void listForOrg_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForOrg("org", (GitHubListRepositoriesForOrgFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForOrg("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubRepositoryApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listForOrg("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createInOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubFullRepository.class, "full-repository.json")));

        final GitHubFullRepository result =
                api().createInOrg("org", RepositoriesCatalogFixtures.createRepositoryInOrgPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.fullRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /orgs/org/repos");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createInOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createInOrg("org", RepositoriesCatalogFixtures.createRepositoryInOrgPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createInOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createInOrg("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createInOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();
        final GitHubCreateRepositoryInOrgPayload payload = RepositoriesCatalogFixtures.createRepositoryInOrgPayload();

        final Throwable thrown = catchThrowable(() -> api.createInOrg(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubFullRepository.class, "full-repository.json")));

        final Optional<GitHubFullRepository> result = api().get("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.fullRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void get_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubFullRepository> result = api().get("owner", "repo");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void get_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.get(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubFullRepository.class, "full-repository.json")));

        final GitHubFullRepository result =
                api().update("owner", "repo", RepositoriesCatalogFixtures.updateRepositoryPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.fullRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /repos/owner/repo");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void update_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().update("owner", "repo", RepositoriesCatalogFixtures.updateRepositoryPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void update_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.update("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void update_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();
        final GitHubUpdateRepositoryPayload payload = RepositoriesCatalogFixtures.updateRepositoryPayload();

        final Throwable thrown = catchThrowable(() -> api.update(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubFullRepository.class, "full-repository.json")));

        final GitHubFullRepository result = api().update("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.fullRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /repos/owner/repo");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().update("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.update(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().delete("owner", "repo");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /repos/owner/repo");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void delete_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().delete("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void delete_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.delete(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listActivities_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubRepositoryActivity.class, "repository-activity.json") + "]"));

        final GitHubPage<GitHubRepositoryActivity> page = api().listActivities("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.repositoryActivity());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/activity");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listActivities_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubRepositoryActivity.class, "repository-activity.json") + "]"));

        final GitHubPage<GitHubRepositoryActivity> page =
                api().listActivities("owner", "repo", RepositoriesCatalogFixtures.listActivitiesFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.repositoryActivity());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/activity");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("direction", "asc");
        });
    }

    @Test
    void listActivities_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubRepositoryActivity.class, "repository-activity.json") + "]"));

        final GitHubPage<GitHubRepositoryActivity> page =
                api().listActivities("owner", "repo", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.repositoryActivity());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/activity");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listActivities_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubRepositoryActivity.class, "repository-activity.json") + "]"));

        final GitHubPage<GitHubRepositoryActivity> page = api().listActivities(
                        "owner",
                        "repo",
                        RepositoriesCatalogFixtures.listActivitiesFilter(),
                        GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.repositoryActivity());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/activity");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("direction", "asc");
        });
    }

    @Test
    void listActivities_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listActivities("owner", "repo", (GitHubListActivitiesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listActivities_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listActivities("owner", "repo", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listActivities_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubRepositoryApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listActivities("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listActivities_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listActivities(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void checkAutomatedSecurityFixes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubAutomatedSecurityFixesStatus.class, "automated-security-fixes-status.json")));

        final Optional<GitHubAutomatedSecurityFixesStatus> result = api().checkAutomatedSecurityFixes("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(RepositoriesCatalogFixtures.automatedSecurityFixesStatus());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/automated-security-fixes");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void checkAutomatedSecurityFixes_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubAutomatedSecurityFixesStatus> result = api().checkAutomatedSecurityFixes("owner", "repo");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void checkAutomatedSecurityFixes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.checkAutomatedSecurityFixes(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void enableAutomatedSecurityFixes_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubRepositoryApi otherFlavor =
                new GitHubRepositoryApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.enableAutomatedSecurityFixes("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void enableAutomatedSecurityFixes_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubRepositoryApi otherFlavor =
                new GitHubRepositoryApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.enableAutomatedSecurityFixes("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void enableAutomatedSecurityFixes_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().enableAutomatedSecurityFixes("owner", "repo");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/automated-security-fixes");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void enableAutomatedSecurityFixes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().enableAutomatedSecurityFixes("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void enableAutomatedSecurityFixes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.enableAutomatedSecurityFixes(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void disableAutomatedSecurityFixes_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubRepositoryApi otherFlavor =
                new GitHubRepositoryApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.disableAutomatedSecurityFixes("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void disableAutomatedSecurityFixes_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubRepositoryApi otherFlavor =
                new GitHubRepositoryApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.disableAutomatedSecurityFixes("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void disableAutomatedSecurityFixes_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().disableAutomatedSecurityFixes("owner", "repo");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/automated-security-fixes");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void disableAutomatedSecurityFixes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().disableAutomatedSecurityFixes("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void disableAutomatedSecurityFixes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.disableAutomatedSecurityFixes(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void codeownersErrors_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubCodeownersErrors.class, "codeowners-errors.json")));

        final Optional<GitHubCodeownersErrors> result = api().codeownersErrors("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(RepositoriesCatalogFixtures.codeownersErrors());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/codeowners/errors");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void codeownersErrors_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCodeownersErrors> result = api().codeownersErrors("owner", "repo");

        assertThat(result).isEmpty();
    }

    @Test
    void codeownersErrors_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubCodeownersErrors.class, "codeowners-errors.json")));

        api().codeownersErrors("owner", "repo", RepositoriesCatalogFixtures.codeownersErrorsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("ref", "ref");
    }

    @Test
    void codeownersErrors_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.codeownersErrors("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void codeownersErrors_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.codeownersErrors(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listContributors_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubContributor.class, "contributor.json") + "]"));

        final GitHubPage<GitHubContributor> page = api().listContributors("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.contributor());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/contributors");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listContributors_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubContributor.class, "contributor.json") + "]"));

        final GitHubPage<GitHubContributor> page =
                api().listContributors("owner", "repo", RepositoriesCatalogFixtures.listContributorsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.contributor());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/contributors");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("anon", "anon");
        });
    }

    @Test
    void listContributors_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubContributor.class, "contributor.json") + "]"));

        final GitHubPage<GitHubContributor> page =
                api().listContributors("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.contributor());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/contributors");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listContributors_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubContributor.class, "contributor.json") + "]"));

        final GitHubPage<GitHubContributor> page = api().listContributors(
                        "owner",
                        "repo",
                        RepositoriesCatalogFixtures.listContributorsFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.contributor());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/contributors");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("anon", "anon");
        });
    }

    @Test
    void listContributors_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listContributors("owner", "repo", (GitHubListContributorsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listContributors_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listContributors("owner", "repo", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listContributors_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubRepositoryApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listContributors("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listContributors_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listContributors(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createDispatchEvent_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createDispatchEvent("owner", "repo", RepositoriesCatalogFixtures.createDispatchEventPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /repos/owner/repo/dispatches");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"event_type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createDispatchEvent_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().createDispatchEvent("owner", "repo", RepositoriesCatalogFixtures.createDispatchEventPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createDispatchEvent_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createDispatchEvent("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createDispatchEvent_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();
        final GitHubCreateDispatchEventPayload payload = RepositoriesCatalogFixtures.createDispatchEventPayload();

        final Throwable thrown = catchThrowable(() -> api.createDispatchEvent(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getHashAlgorithm_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubRepositoryApi otherFlavor =
                new GitHubRepositoryApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getHashAlgorithm("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getHashAlgorithm_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubRepositoryApi otherFlavor =
                new GitHubRepositoryApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getHashAlgorithm("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getHashAlgorithm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRepositoryHashAlgorithmResponse.class,
                                "repository-hash-algorithm-response.json")));

        final GitHubRepositoryHashAlgorithmResponse result = api().getHashAlgorithm("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(RepositoriesCatalogFixtures.repositoryHashAlgorithmResponse());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/hash-algorithm");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getHashAlgorithm_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getHashAlgorithm("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getHashAlgorithm_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getHashAlgorithm(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void checkImmutableReleases_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubImmutableReleasesStatus.class, "immutable-releases-status.json")));

        final Optional<GitHubImmutableReleasesStatus> result = api().checkImmutableReleases("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(RepositoriesCatalogFixtures.immutableReleasesStatus());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/immutable-releases");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void checkImmutableReleases_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubImmutableReleasesStatus> result = api().checkImmutableReleases("owner", "repo");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void checkImmutableReleases_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.checkImmutableReleases(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void enableImmutableReleases_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().enableImmutableReleases("owner", "repo");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /repos/owner/repo/immutable-releases");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void enableImmutableReleases_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().enableImmutableReleases("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void enableImmutableReleases_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.enableImmutableReleases(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void disableImmutableReleases_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().disableImmutableReleases("owner", "repo");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/immutable-releases");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void disableImmutableReleases_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().disableImmutableReleases("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void disableImmutableReleases_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.disableImmutableReleases(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listLanguages_shouldReturnTheValuesByName_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "{\"alpha\":1}"));

        final Map<String, Integer> result = api().listLanguages("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsOnly(Map.entry("alpha", 1));
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/languages");
        });
    }

    @Test
    void listLanguages_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().listLanguages("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listLanguages_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listLanguages(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void checkPrivateVulnerabilityReporting_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubRepositoryApi otherFlavor =
                new GitHubRepositoryApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.checkPrivateVulnerabilityReporting("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void checkPrivateVulnerabilityReporting_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubRepositoryApi otherFlavor =
                new GitHubRepositoryApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.checkPrivateVulnerabilityReporting("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void checkPrivateVulnerabilityReporting_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubPrivateVulnerabilityReportingStatus.class,
                                "private-vulnerability-reporting-status.json")));

        final GitHubPrivateVulnerabilityReportingStatus result =
                api().checkPrivateVulnerabilityReporting("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(RepositoriesCatalogFixtures.privateVulnerabilityReportingStatus());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/private-vulnerability-reporting");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void checkPrivateVulnerabilityReporting_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().checkPrivateVulnerabilityReporting("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void checkPrivateVulnerabilityReporting_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.checkPrivateVulnerabilityReporting(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void enablePrivateVulnerabilityReporting_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubRepositoryApi otherFlavor =
                new GitHubRepositoryApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.enablePrivateVulnerabilityReporting("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void enablePrivateVulnerabilityReporting_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubRepositoryApi otherFlavor =
                new GitHubRepositoryApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.enablePrivateVulnerabilityReporting("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void enablePrivateVulnerabilityReporting_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().enablePrivateVulnerabilityReporting("owner", "repo");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/private-vulnerability-reporting");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void enablePrivateVulnerabilityReporting_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().enablePrivateVulnerabilityReporting("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void enablePrivateVulnerabilityReporting_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.enablePrivateVulnerabilityReporting(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void disablePrivateVulnerabilityReporting_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubRepositoryApi otherFlavor =
                new GitHubRepositoryApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.disablePrivateVulnerabilityReporting("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void disablePrivateVulnerabilityReporting_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubRepositoryApi otherFlavor =
                new GitHubRepositoryApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.disablePrivateVulnerabilityReporting("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void disablePrivateVulnerabilityReporting_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().disablePrivateVulnerabilityReporting("owner", "repo");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/private-vulnerability-reporting");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void disablePrivateVulnerabilityReporting_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().disablePrivateVulnerabilityReporting("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void disablePrivateVulnerabilityReporting_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.disablePrivateVulnerabilityReporting(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listTags_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubRepositoryTag.class, "repository-tag.json") + "]"));

        final GitHubPage<GitHubRepositoryTag> page = api().listTags("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.repositoryTag());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/tags");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listTags_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubRepositoryTag.class, "repository-tag.json") + "]"));

        final GitHubPage<GitHubRepositoryTag> page = api().listTags("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.repositoryTag());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/tags");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listTags_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listTags("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listTags_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubRepositoryApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listTags("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listTags_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listTags(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listTeams_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final GitHubPage<GitHubTeam> page = api().listTeams("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.team());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/teams");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listTeams_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final GitHubPage<GitHubTeam> page = api().listTeams("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.team());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/teams");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listTeams_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listTeams("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listTeams_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubRepositoryApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listTeams("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listTeams_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listTeams(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAllTopics_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubRepositoryTopics.class, "repository-topics.json")));

        final GitHubPage<String> page = api().getAllTopics("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            RepositoriesCatalogFixtures.repositoryTopics().names());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/topics");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void getAllTopics_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubRepositoryTopics.class, "repository-topics.json")));

        final GitHubPage<String> page = api().getAllTopics("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            RepositoriesCatalogFixtures.repositoryTopics().names());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/topics");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void getAllTopics_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAllTopics("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAllTopics_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubRepositoryApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.getAllTopics("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAllTopics_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAllTopics(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void replaceAllTopics_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubRepositoryTopics.class, "repository-topics.json")));

        final GitHubRepositoryTopics result =
                api().replaceAllTopics("owner", "repo", RepositoriesCatalogFixtures.replaceAllTopicsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(RepositoriesCatalogFixtures.repositoryTopics());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /repos/owner/repo/topics");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"names\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void replaceAllTopics_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().replaceAllTopics("owner", "repo", RepositoriesCatalogFixtures.replaceAllTopicsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void replaceAllTopics_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.replaceAllTopics("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void replaceAllTopics_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();
        final GitHubReplaceAllTopicsPayload payload = RepositoriesCatalogFixtures.replaceAllTopicsPayload();

        final Throwable thrown = catchThrowable(() -> api.replaceAllTopics(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void transfer_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json")));

        final GitHubMinimalRepository result =
                api().transfer("owner", "repo", RepositoriesCatalogFixtures.transferRepositoryPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.minimalRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /repos/owner/repo/transfer");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"new_owner\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void transfer_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().transfer("owner", "repo", RepositoriesCatalogFixtures.transferRepositoryPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void transfer_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.transfer("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void transfer_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();
        final GitHubTransferRepositoryPayload payload = RepositoriesCatalogFixtures.transferRepositoryPayload();

        final Throwable thrown = catchThrowable(() -> api.transfer(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void checkVulnerabilityAlerts_shouldReturnTrue_whenTheResourceExists() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, null));

        final boolean exists = api().checkVulnerabilityAlerts("owner", "repo");

        assertThat(exists).isTrue();
    }

    @Test
    void checkVulnerabilityAlerts_shouldReturnFalse_whenTheResourceIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final boolean exists = api().checkVulnerabilityAlerts("owner", "repo");

        assertThat(exists).isFalse();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void checkVulnerabilityAlerts_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.checkVulnerabilityAlerts(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void enableVulnerabilityAlerts_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().enableVulnerabilityAlerts("owner", "repo");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/vulnerability-alerts");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void enableVulnerabilityAlerts_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().enableVulnerabilityAlerts("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void enableVulnerabilityAlerts_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.enableVulnerabilityAlerts(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void disableVulnerabilityAlerts_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().disableVulnerabilityAlerts("owner", "repo");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/vulnerability-alerts");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void disableVulnerabilityAlerts_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().disableVulnerabilityAlerts("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void disableVulnerabilityAlerts_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.disableVulnerabilityAlerts(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createUsingTemplate_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubFullRepository.class, "full-repository.json")));

        final GitHubFullRepository result = api().createUsingTemplate(
                        "template_owner",
                        "template_repo",
                        RepositoriesCatalogFixtures.createRepositoryUsingTemplatePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.fullRepository());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/template_owner/template_repo/generate");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"owner\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createUsingTemplate_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createUsingTemplate(
                        "template_owner",
                        "template_repo",
                        RepositoriesCatalogFixtures.createRepositoryUsingTemplatePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createUsingTemplate_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createUsingTemplate("template_owner", "template_repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createUsingTemplate_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();
        final GitHubCreateRepositoryUsingTemplatePayload payload =
                RepositoriesCatalogFixtures.createRepositoryUsingTemplatePayload();

        final Throwable thrown = catchThrowable(() -> api.createUsingTemplate(value, "template_repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("templateOwner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPublic_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final GitHubPage<GitHubMinimalRepository> page = api().listPublic();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.minimalRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repositories");
        });
    }

    @Test
    void listPublic_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final GitHubPage<GitHubMinimalRepository> page =
                api().listPublic(RepositoriesCatalogFixtures.listPublicRepositoriesFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.minimalRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repositories");
            softly.assertThat(request.uri()).hasParameter("visibility", "all");
        });
    }

    @Test
    void listPublic_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final GitHubPage<GitHubMinimalRepository> page = api().listPublic(GitHubSinceRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.minimalRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repositories");
            softly.assertThat(request.uri()).hasParameter("since", "2");
        });
    }

    @Test
    void listPublic_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final GitHubPage<GitHubMinimalRepository> page =
                api().listPublic(RepositoriesCatalogFixtures.listPublicRepositoriesFilter(), GitHubSinceRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.minimalRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repositories");
            softly.assertThat(request.uri()).hasParameter("since", "2");
            softly.assertThat(request.uri()).hasParameter("visibility", "all");
        });
    }

    @Test
    void listPublic_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPublic((GitHubListPublicRepositoriesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPublic_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPublic((GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPublic_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubRepositoryApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listPublic(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForAuthenticatedUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubRepository.class, "repository.json") + "]"));

        final GitHubPage<GitHubRepository> page = api().listForAuthenticatedUser();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.repository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/repos");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listForAuthenticatedUser_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubRepository.class, "repository.json") + "]"));

        final GitHubPage<GitHubRepository> page = api().listForAuthenticatedUser(
                        RepositoriesCatalogFixtures.listRepositoriesForAuthenticatedUserFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.repository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/repos");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("visibility", "all");
        });
    }

    @Test
    void listForAuthenticatedUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubRepository.class, "repository.json") + "]"));

        final GitHubPage<GitHubRepository> page = api().listForAuthenticatedUser(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.repository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/repos");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listForAuthenticatedUser_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubRepository.class, "repository.json") + "]"));

        final GitHubPage<GitHubRepository> page = api().listForAuthenticatedUser(
                        RepositoriesCatalogFixtures.listRepositoriesForAuthenticatedUserFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.repository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/repos");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("visibility", "all");
        });
    }

    @Test
    void listForAuthenticatedUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listForAuthenticatedUser((GitHubListRepositoriesForAuthenticatedUserFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForAuthenticatedUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForAuthenticatedUser((GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForAuthenticatedUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubRepositoryApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listForAuthenticatedUser(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubFullRepository.class, "full-repository.json")));

        final GitHubFullRepository result = api().createForAuthenticatedUser(
                        RepositoriesCatalogFixtures.createRepositoryForAuthenticatedUserPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.fullRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /user/repos");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createForAuthenticatedUser(
                        RepositoriesCatalogFixtures.createRepositoryForAuthenticatedUserPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createForAuthenticatedUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createForAuthenticatedUser(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final GitHubPage<GitHubMinimalRepository> page = api().listForUser("username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.minimalRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/repos");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listForUser_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final GitHubPage<GitHubMinimalRepository> page =
                api().listForUser("username", RepositoriesCatalogFixtures.listRepositoriesForUserFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.minimalRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/repos");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("type", "all");
        });
    }

    @Test
    void listForUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final GitHubPage<GitHubMinimalRepository> page = api().listForUser("username", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.minimalRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/repos");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listForUser_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final GitHubPage<GitHubMinimalRepository> page = api().listForUser(
                        "username",
                        RepositoriesCatalogFixtures.listRepositoriesForUserFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.minimalRepository());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/repos");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("type", "all");
        });
    }

    @Test
    void listForUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listForUser("username", (GitHubListRepositoriesForUserFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForUser("username", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubRepositoryApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listForUser("username", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCacheInfo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubRepositoryApi otherFlavor =
                new GitHubRepositoryApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listCacheInfo("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listCacheInfo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubRepositoryApi otherFlavor =
                new GitHubRepositoryApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listCacheInfo("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listCacheInfo_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubListCacheInfoItem.class, "list-cache-info-item.json") + "]"));

        final GitHubPage<GitHubListCacheInfoItem> page = api().listCacheInfo("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.listCacheInfoItem());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/replicas/caches");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listCacheInfo_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubListCacheInfoItem.class, "list-cache-info-item.json") + "]"));

        final GitHubPage<GitHubListCacheInfoItem> page =
                api().listCacheInfo("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.listCacheInfoItem());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/replicas/caches");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listCacheInfo_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCacheInfo("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCacheInfo_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubRepositoryApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listCacheInfo("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCacheInfo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCacheInfo(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
