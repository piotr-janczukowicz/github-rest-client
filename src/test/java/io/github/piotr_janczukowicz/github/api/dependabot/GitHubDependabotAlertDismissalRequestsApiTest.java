package io.github.piotr_janczukowicz.github.api.dependabot;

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
class GitHubDependabotAlertDismissalRequestsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubDependabotAlertDismissalRequestsApi api() {
        return new GitHubDependabotAlertDismissalRequestsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubDependabotAlertDismissalRequestsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listDismissalRequestsForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubDependabotAlertDismissalRequestsApi otherFlavor = new GitHubDependabotAlertDismissalRequestsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listDismissalRequestsForOrg("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listDismissalRequestsForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubDependabotAlertDismissalRequestsApi otherFlavor = new GitHubDependabotAlertDismissalRequestsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listDismissalRequestsForOrg("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listDismissalRequestsForOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubDependabotDismissalRequest.class, "dependabot-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubDependabotDismissalRequest> page = api().listDismissalRequestsForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DependabotCatalogFixtures.dependabotDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/dismissal-requests/dependabot");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listDismissalRequestsForOrg_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubDependabotDismissalRequest.class, "dependabot-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubDependabotDismissalRequest> page =
                api().listDismissalRequestsForOrg("org", DependabotCatalogFixtures.listDismissalRequestsForOrgFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DependabotCatalogFixtures.dependabotDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/dismissal-requests/dependabot");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("repository_name", "repository_name");
        });
    }

    @Test
    void listDismissalRequestsForOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubDependabotDismissalRequest.class, "dependabot-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubDependabotDismissalRequest> page =
                api().listDismissalRequestsForOrg("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DependabotCatalogFixtures.dependabotDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/dismissal-requests/dependabot");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listDismissalRequestsForOrg_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubDependabotDismissalRequest.class, "dependabot-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubDependabotDismissalRequest> page = api().listDismissalRequestsForOrg(
                        "org",
                        DependabotCatalogFixtures.listDismissalRequestsForOrgFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DependabotCatalogFixtures.dependabotDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/dismissal-requests/dependabot");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("repository_name", "repository_name");
        });
    }

    @Test
    void listDismissalRequestsForOrg_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubDependabotAlertDismissalRequestsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listDismissalRequestsForOrg("org", (GitHubListDismissalRequestsForOrgFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDismissalRequestsForOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubDependabotAlertDismissalRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listDismissalRequestsForOrg("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDismissalRequestsForOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubDependabotAlertDismissalRequestsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listDismissalRequestsForOrg("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listDismissalRequestsForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependabotAlertDismissalRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listDismissalRequestsForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDismissalRequestsForRepo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubDependabotAlertDismissalRequestsApi otherFlavor = new GitHubDependabotAlertDismissalRequestsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listDismissalRequestsForRepo("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listDismissalRequestsForRepo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubDependabotAlertDismissalRequestsApi otherFlavor = new GitHubDependabotAlertDismissalRequestsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listDismissalRequestsForRepo("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listDismissalRequestsForRepo_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubDependabotDismissalRequest.class, "dependabot-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubDependabotDismissalRequest> page = api().listDismissalRequestsForRepo("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DependabotCatalogFixtures.dependabotDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/dismissal-requests/dependabot");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listDismissalRequestsForRepo_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubDependabotDismissalRequest.class, "dependabot-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubDependabotDismissalRequest> page = api().listDismissalRequestsForRepo(
                        "owner", "repo", DependabotCatalogFixtures.listDismissalRequestsForRepoFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DependabotCatalogFixtures.dependabotDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/dismissal-requests/dependabot");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("reviewer", "reviewer");
        });
    }

    @Test
    void listDismissalRequestsForRepo_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubDependabotDismissalRequest.class, "dependabot-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubDependabotDismissalRequest> page =
                api().listDismissalRequestsForRepo("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DependabotCatalogFixtures.dependabotDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/dismissal-requests/dependabot");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listDismissalRequestsForRepo_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubDependabotDismissalRequest.class, "dependabot-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubDependabotDismissalRequest> page = api().listDismissalRequestsForRepo(
                        "owner",
                        "repo",
                        DependabotCatalogFixtures.listDismissalRequestsForRepoFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DependabotCatalogFixtures.dependabotDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/dismissal-requests/dependabot");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("reviewer", "reviewer");
        });
    }

    @Test
    void listDismissalRequestsForRepo_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubDependabotAlertDismissalRequestsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listDismissalRequestsForRepo("owner", "repo", (GitHubListDismissalRequestsForRepoFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDismissalRequestsForRepo_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubDependabotAlertDismissalRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listDismissalRequestsForRepo("owner", "repo", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDismissalRequestsForRepo_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubDependabotAlertDismissalRequestsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listDismissalRequestsForRepo("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listDismissalRequestsForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependabotAlertDismissalRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listDismissalRequestsForRepo(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getDismissalRequestForRepo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubDependabotAlertDismissalRequestsApi otherFlavor = new GitHubDependabotAlertDismissalRequestsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getDismissalRequestForRepo("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getDismissalRequestForRepo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubDependabotAlertDismissalRequestsApi otherFlavor = new GitHubDependabotAlertDismissalRequestsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getDismissalRequestForRepo("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getDismissalRequestForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubDependabotDismissalRequest.class, "dependabot-dismissal-request.json")));

        final Optional<GitHubDependabotDismissalRequest> result =
                api().getDismissalRequestForRepo("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(DependabotCatalogFixtures.dependabotDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/dismissal-requests/dependabot/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getDismissalRequestForRepo_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubDependabotDismissalRequest> result =
                api().getDismissalRequestForRepo("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getDismissalRequestForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependabotAlertDismissalRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getDismissalRequestForRepo(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createDismissalRequestForRepo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubDependabotAlertDismissalRequestsApi otherFlavor = new GitHubDependabotAlertDismissalRequestsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createDismissalRequestForRepo(
                "owner", "repo", 3_000_000_000L, DependabotCatalogFixtures.createDismissalRequestPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createDismissalRequestForRepo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubDependabotAlertDismissalRequestsApi otherFlavor = new GitHubDependabotAlertDismissalRequestsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createDismissalRequestForRepo(
                "owner", "repo", 3_000_000_000L, DependabotCatalogFixtures.createDismissalRequestPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createDismissalRequestForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubDependabotDismissalRequest.class, "dependabot-dismissal-request.json")));

        final GitHubDependabotDismissalRequest result = api().createDismissalRequestForRepo(
                        "owner", "repo", 3_000_000_000L, DependabotCatalogFixtures.createDismissalRequestPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DependabotCatalogFixtures.dependabotDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/dismissal-requests/dependabot/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"dismissed_reason\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createDismissalRequestForRepo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createDismissalRequestForRepo(
                        "owner", "repo", 3_000_000_000L, DependabotCatalogFixtures.createDismissalRequestPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createDismissalRequestForRepo_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubDependabotAlertDismissalRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createDismissalRequestForRepo("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createDismissalRequestForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependabotAlertDismissalRequestsApi api = api();
        final GitHubCreateDismissalRequestPayload payload = DependabotCatalogFixtures.createDismissalRequestPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createDismissalRequestForRepo(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void reviewDismissalRequestForRepo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubDependabotAlertDismissalRequestsApi otherFlavor = new GitHubDependabotAlertDismissalRequestsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.reviewDismissalRequestForRepo(
                "owner", "repo", 3_000_000_000L, DependabotCatalogFixtures.reviewDismissalRequestPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void reviewDismissalRequestForRepo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubDependabotAlertDismissalRequestsApi otherFlavor = new GitHubDependabotAlertDismissalRequestsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.reviewDismissalRequestForRepo(
                "owner", "repo", 3_000_000_000L, DependabotCatalogFixtures.reviewDismissalRequestPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void reviewDismissalRequestForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubReviewDismissalRequestResult.class, "review-dismissal-request-result.json")));

        final GitHubReviewDismissalRequestResult result = api().reviewDismissalRequestForRepo(
                        "owner", "repo", 3_000_000_000L, DependabotCatalogFixtures.reviewDismissalRequestPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DependabotCatalogFixtures.reviewDismissalRequestResult());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/dismissal-requests/dependabot/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"status\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void reviewDismissalRequestForRepo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().reviewDismissalRequestForRepo(
                        "owner", "repo", 3_000_000_000L, DependabotCatalogFixtures.reviewDismissalRequestPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void reviewDismissalRequestForRepo_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubDependabotAlertDismissalRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.reviewDismissalRequestForRepo("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void reviewDismissalRequestForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependabotAlertDismissalRequestsApi api = api();
        final GitHubReviewDismissalRequestPayload payload = DependabotCatalogFixtures.reviewDismissalRequestPayload();

        final Throwable thrown =
                catchThrowable(() -> api.reviewDismissalRequestForRepo(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void cancelDismissalRequestForRepo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubDependabotAlertDismissalRequestsApi otherFlavor = new GitHubDependabotAlertDismissalRequestsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.cancelDismissalRequestForRepo("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void cancelDismissalRequestForRepo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubDependabotAlertDismissalRequestsApi otherFlavor = new GitHubDependabotAlertDismissalRequestsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.cancelDismissalRequestForRepo("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void cancelDismissalRequestForRepo_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().cancelDismissalRequestForRepo("owner", "repo", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/dismissal-requests/dependabot/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void cancelDismissalRequestForRepo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().cancelDismissalRequestForRepo("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void cancelDismissalRequestForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependabotAlertDismissalRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.cancelDismissalRequestForRepo(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
