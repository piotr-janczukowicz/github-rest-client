package io.github.piotr_janczukowicz.github.api.codescanning;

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
class GitHubCodeScanningAlertDismissalRequestsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCodeScanningAlertDismissalRequestsApi api() {
        return new GitHubCodeScanningAlertDismissalRequestsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCodeScanningAlertDismissalRequestsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listOrgDismissalRequests_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodeScanningAlertDismissalRequestsApi otherFlavor = new GitHubCodeScanningAlertDismissalRequestsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listOrgDismissalRequests("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listOrgDismissalRequests_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodeScanningAlertDismissalRequestsApi otherFlavor = new GitHubCodeScanningAlertDismissalRequestsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listOrgDismissalRequests("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listOrgDismissalRequests_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeScanningAlertDismissalRequest.class,
                                        "code-scanning-alert-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningAlertDismissalRequest> page = api().listOrgDismissalRequests("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeScanningCatalogFixtures.codeScanningAlertDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/dismissal-requests/code-scanning");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listOrgDismissalRequests_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeScanningAlertDismissalRequest.class,
                                        "code-scanning-alert-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningAlertDismissalRequest> page =
                api().listOrgDismissalRequests("org", CodeScanningCatalogFixtures.listOrgDismissalRequestsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeScanningCatalogFixtures.codeScanningAlertDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/dismissal-requests/code-scanning");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("reviewer", "reviewer");
        });
    }

    @Test
    void listOrgDismissalRequests_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeScanningAlertDismissalRequest.class,
                                        "code-scanning-alert-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningAlertDismissalRequest> page =
                api().listOrgDismissalRequests("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeScanningCatalogFixtures.codeScanningAlertDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/dismissal-requests/code-scanning");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listOrgDismissalRequests_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeScanningAlertDismissalRequest.class,
                                        "code-scanning-alert-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningAlertDismissalRequest> page = api().listOrgDismissalRequests(
                        "org",
                        CodeScanningCatalogFixtures.listOrgDismissalRequestsFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeScanningCatalogFixtures.codeScanningAlertDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/dismissal-requests/code-scanning");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("reviewer", "reviewer");
        });
    }

    @Test
    void listOrgDismissalRequests_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCodeScanningAlertDismissalRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listOrgDismissalRequests("org", (GitHubListOrgDismissalRequestsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrgDismissalRequests_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCodeScanningAlertDismissalRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgDismissalRequests("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrgDismissalRequests_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCodeScanningAlertDismissalRequestsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listOrgDismissalRequests("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listOrgDismissalRequests_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertDismissalRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgDismissalRequests(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDismissalRequestsForRepo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodeScanningAlertDismissalRequestsApi otherFlavor = new GitHubCodeScanningAlertDismissalRequestsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listDismissalRequestsForRepo("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listDismissalRequestsForRepo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodeScanningAlertDismissalRequestsApi otherFlavor = new GitHubCodeScanningAlertDismissalRequestsApi(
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
                                        GitHubCodeScanningAlertDismissalRequest.class,
                                        "code-scanning-alert-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningAlertDismissalRequest> page =
                api().listDismissalRequestsForRepo("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeScanningCatalogFixtures.codeScanningAlertDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/dismissal-requests/code-scanning");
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
                                        GitHubCodeScanningAlertDismissalRequest.class,
                                        "code-scanning-alert-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningAlertDismissalRequest> page = api().listDismissalRequestsForRepo(
                        "owner", "repo", CodeScanningCatalogFixtures.listDismissalRequestsForRepoFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeScanningCatalogFixtures.codeScanningAlertDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/dismissal-requests/code-scanning");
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
                                        GitHubCodeScanningAlertDismissalRequest.class,
                                        "code-scanning-alert-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningAlertDismissalRequest> page =
                api().listDismissalRequestsForRepo("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeScanningCatalogFixtures.codeScanningAlertDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/dismissal-requests/code-scanning");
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
                                        GitHubCodeScanningAlertDismissalRequest.class,
                                        "code-scanning-alert-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningAlertDismissalRequest> page = api().listDismissalRequestsForRepo(
                        "owner",
                        "repo",
                        CodeScanningCatalogFixtures.listDismissalRequestsForRepoFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeScanningCatalogFixtures.codeScanningAlertDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/dismissal-requests/code-scanning");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("reviewer", "reviewer");
        });
    }

    @Test
    void listDismissalRequestsForRepo_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCodeScanningAlertDismissalRequestsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listDismissalRequestsForRepo("owner", "repo", (GitHubListDismissalRequestsForRepoFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDismissalRequestsForRepo_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCodeScanningAlertDismissalRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listDismissalRequestsForRepo("owner", "repo", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDismissalRequestsForRepo_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCodeScanningAlertDismissalRequestsApi api = api();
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
        final GitHubCodeScanningAlertDismissalRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listDismissalRequestsForRepo(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getDismissalRequestForRepo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodeScanningAlertDismissalRequestsApi otherFlavor = new GitHubCodeScanningAlertDismissalRequestsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getDismissalRequestForRepo("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getDismissalRequestForRepo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodeScanningAlertDismissalRequestsApi otherFlavor = new GitHubCodeScanningAlertDismissalRequestsApi(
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
                                GitHubCodeScanningAlertDismissalRequest.class,
                                "code-scanning-alert-dismissal-request.json")));

        final Optional<GitHubCodeScanningAlertDismissalRequest> result =
                api().getDismissalRequestForRepo("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CodeScanningCatalogFixtures.codeScanningAlertDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/dismissal-requests/code-scanning/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getDismissalRequestForRepo_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCodeScanningAlertDismissalRequest> result =
                api().getDismissalRequestForRepo("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getDismissalRequestForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertDismissalRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getDismissalRequestForRepo(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void reviewDismissalRequestForRepo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodeScanningAlertDismissalRequestsApi otherFlavor = new GitHubCodeScanningAlertDismissalRequestsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.reviewDismissalRequestForRepo(
                "owner", "repo", 3_000_000_000L, CodeScanningCatalogFixtures.reviewDismissalRequestPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void reviewDismissalRequestForRepo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodeScanningAlertDismissalRequestsApi otherFlavor = new GitHubCodeScanningAlertDismissalRequestsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.reviewDismissalRequestForRepo(
                "owner", "repo", 3_000_000_000L, CodeScanningCatalogFixtures.reviewDismissalRequestPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void reviewDismissalRequestForRepo_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().reviewDismissalRequestForRepo(
                        "owner", "repo", 3_000_000_000L, CodeScanningCatalogFixtures.reviewDismissalRequestPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/dismissal-requests/code-scanning/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"status\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void reviewDismissalRequestForRepo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().reviewDismissalRequestForRepo(
                        "owner", "repo", 3_000_000_000L, CodeScanningCatalogFixtures.reviewDismissalRequestPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void reviewDismissalRequestForRepo_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodeScanningAlertDismissalRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.reviewDismissalRequestForRepo("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void reviewDismissalRequestForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertDismissalRequestsApi api = api();
        final GitHubReviewDismissalRequestPayload payload = CodeScanningCatalogFixtures.reviewDismissalRequestPayload();

        final Throwable thrown =
                catchThrowable(() -> api.reviewDismissalRequestForRepo(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
