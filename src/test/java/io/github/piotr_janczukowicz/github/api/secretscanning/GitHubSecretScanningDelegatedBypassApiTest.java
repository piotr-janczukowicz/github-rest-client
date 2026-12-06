package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubSecretScanningDelegatedBypassApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubSecretScanningDelegatedBypassApi api() {
        return new GitHubSecretScanningDelegatedBypassApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubSecretScanningDelegatedBypassApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listEnterpriseBypassRequests_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningDelegatedBypassApi otherFlavor =
                new GitHubSecretScanningDelegatedBypassApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listEnterpriseBypassRequests("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listEnterpriseBypassRequests_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningDelegatedBypassApi otherFlavor =
                new GitHubSecretScanningDelegatedBypassApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listEnterpriseBypassRequests("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listEnterpriseBypassRequests_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningBypassRequest.class, "secret-scanning-bypass-request.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningBypassRequest> page = api().listEnterpriseBypassRequests("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningBypassRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/bypass-requests/secret-scanning");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listEnterpriseBypassRequests_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningBypassRequest.class, "secret-scanning-bypass-request.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningBypassRequest> page = api().listEnterpriseBypassRequests(
                        "enterprise", SecretScanningCatalogFixtures.listEnterpriseBypassRequestsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningBypassRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/bypass-requests/secret-scanning");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("organization_name", "organization_name");
        });
    }

    @Test
    void listEnterpriseBypassRequests_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningBypassRequest.class, "secret-scanning-bypass-request.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningBypassRequest> page =
                api().listEnterpriseBypassRequests("enterprise", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningBypassRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/bypass-requests/secret-scanning");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listEnterpriseBypassRequests_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningBypassRequest.class, "secret-scanning-bypass-request.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningBypassRequest> page = api().listEnterpriseBypassRequests(
                        "enterprise",
                        SecretScanningCatalogFixtures.listEnterpriseBypassRequestsFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningBypassRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/bypass-requests/secret-scanning");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("organization_name", "organization_name");
        });
    }

    @Test
    void listEnterpriseBypassRequests_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSecretScanningDelegatedBypassApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listEnterpriseBypassRequests("enterprise", (GitHubListEnterpriseBypassRequestsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEnterpriseBypassRequests_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSecretScanningDelegatedBypassApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listEnterpriseBypassRequests("enterprise", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEnterpriseBypassRequests_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSecretScanningDelegatedBypassApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listEnterpriseBypassRequests("enterprise", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listEnterpriseBypassRequests_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningDelegatedBypassApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listEnterpriseBypassRequests(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrgBypassRequests_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningDelegatedBypassApi otherFlavor =
                new GitHubSecretScanningDelegatedBypassApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listOrgBypassRequests("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listOrgBypassRequests_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningDelegatedBypassApi otherFlavor =
                new GitHubSecretScanningDelegatedBypassApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listOrgBypassRequests("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listOrgBypassRequests_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningBypassRequest.class, "secret-scanning-bypass-request.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningBypassRequest> page = api().listOrgBypassRequests("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningBypassRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/bypass-requests/secret-scanning");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listOrgBypassRequests_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningBypassRequest.class, "secret-scanning-bypass-request.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningBypassRequest> page =
                api().listOrgBypassRequests("org", SecretScanningCatalogFixtures.listOrgBypassRequestsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningBypassRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/bypass-requests/secret-scanning");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("repository_name", "repository_name");
        });
    }

    @Test
    void listOrgBypassRequests_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningBypassRequest.class, "secret-scanning-bypass-request.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningBypassRequest> page =
                api().listOrgBypassRequests("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningBypassRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/bypass-requests/secret-scanning");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listOrgBypassRequests_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningBypassRequest.class, "secret-scanning-bypass-request.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningBypassRequest> page = api().listOrgBypassRequests(
                        "org",
                        SecretScanningCatalogFixtures.listOrgBypassRequestsFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningBypassRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/bypass-requests/secret-scanning");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("repository_name", "repository_name");
        });
    }

    @Test
    void listOrgBypassRequests_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSecretScanningDelegatedBypassApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listOrgBypassRequests("org", (GitHubListOrgBypassRequestsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrgBypassRequests_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSecretScanningDelegatedBypassApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgBypassRequests("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrgBypassRequests_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSecretScanningDelegatedBypassApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listOrgBypassRequests("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listOrgBypassRequests_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningDelegatedBypassApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgBypassRequests(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoBypassRequests_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningDelegatedBypassApi otherFlavor =
                new GitHubSecretScanningDelegatedBypassApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listRepoBypassRequests("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listRepoBypassRequests_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningDelegatedBypassApi otherFlavor =
                new GitHubSecretScanningDelegatedBypassApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listRepoBypassRequests("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listRepoBypassRequests_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningBypassRequest.class, "secret-scanning-bypass-request.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningBypassRequest> page = api().listRepoBypassRequests("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningBypassRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/bypass-requests/secret-scanning");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listRepoBypassRequests_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningBypassRequest.class, "secret-scanning-bypass-request.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningBypassRequest> page = api().listRepoBypassRequests(
                        "owner", "repo", SecretScanningCatalogFixtures.listRepoBypassRequestsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningBypassRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/bypass-requests/secret-scanning");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("reviewer", "reviewer");
        });
    }

    @Test
    void listRepoBypassRequests_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningBypassRequest.class, "secret-scanning-bypass-request.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningBypassRequest> page =
                api().listRepoBypassRequests("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningBypassRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/bypass-requests/secret-scanning");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listRepoBypassRequests_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningBypassRequest.class, "secret-scanning-bypass-request.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningBypassRequest> page = api().listRepoBypassRequests(
                        "owner",
                        "repo",
                        SecretScanningCatalogFixtures.listRepoBypassRequestsFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningBypassRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/bypass-requests/secret-scanning");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("reviewer", "reviewer");
        });
    }

    @Test
    void listRepoBypassRequests_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSecretScanningDelegatedBypassApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listRepoBypassRequests("owner", "repo", (GitHubListRepoBypassRequestsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoBypassRequests_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSecretScanningDelegatedBypassApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listRepoBypassRequests("owner", "repo", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoBypassRequests_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSecretScanningDelegatedBypassApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listRepoBypassRequests("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepoBypassRequests_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningDelegatedBypassApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepoBypassRequests(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getBypassRequest_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningDelegatedBypassApi otherFlavor =
                new GitHubSecretScanningDelegatedBypassApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getBypassRequest("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getBypassRequest_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningDelegatedBypassApi otherFlavor =
                new GitHubSecretScanningDelegatedBypassApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getBypassRequest("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getBypassRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSecretScanningBypassRequest.class, "secret-scanning-bypass-request.json")));

        final Optional<GitHubSecretScanningBypassRequest> result =
                api().getBypassRequest("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(SecretScanningCatalogFixtures.secretScanningBypassRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/bypass-requests/secret-scanning/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getBypassRequest_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubSecretScanningBypassRequest> result =
                api().getBypassRequest("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getBypassRequest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningDelegatedBypassApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getBypassRequest(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void reviewBypassRequest_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningDelegatedBypassApi otherFlavor =
                new GitHubSecretScanningDelegatedBypassApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.reviewBypassRequest(
                "owner", "repo", 3_000_000_000L, SecretScanningCatalogFixtures.reviewBypassRequestPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void reviewBypassRequest_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningDelegatedBypassApi otherFlavor =
                new GitHubSecretScanningDelegatedBypassApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.reviewBypassRequest(
                "owner", "repo", 3_000_000_000L, SecretScanningCatalogFixtures.reviewBypassRequestPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void reviewBypassRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubReviewBypassRequestResult.class, "review-bypass-request-result.json")));

        final GitHubReviewBypassRequestResult result = api().reviewBypassRequest(
                        "owner", "repo", 3_000_000_000L, SecretScanningCatalogFixtures.reviewBypassRequestPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(SecretScanningCatalogFixtures.reviewBypassRequestResult());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/bypass-requests/secret-scanning/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"status\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void reviewBypassRequest_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().reviewBypassRequest(
                        "owner", "repo", 3_000_000_000L, SecretScanningCatalogFixtures.reviewBypassRequestPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void reviewBypassRequest_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubSecretScanningDelegatedBypassApi api = api();

        final Throwable thrown = catchThrowable(() -> api.reviewBypassRequest("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void reviewBypassRequest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningDelegatedBypassApi api = api();
        final GitHubReviewBypassRequestPayload payload = SecretScanningCatalogFixtures.reviewBypassRequestPayload();

        final Throwable thrown = catchThrowable(() -> api.reviewBypassRequest(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void dismissBypassResponse_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningDelegatedBypassApi otherFlavor =
                new GitHubSecretScanningDelegatedBypassApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.dismissBypassResponse("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void dismissBypassResponse_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningDelegatedBypassApi otherFlavor =
                new GitHubSecretScanningDelegatedBypassApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.dismissBypassResponse("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void dismissBypassResponse_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().dismissBypassResponse("owner", "repo", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/bypass-responses/secret-scanning/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void dismissBypassResponse_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().dismissBypassResponse("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void dismissBypassResponse_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningDelegatedBypassApi api = api();

        final Throwable thrown = catchThrowable(() -> api.dismissBypassResponse(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
