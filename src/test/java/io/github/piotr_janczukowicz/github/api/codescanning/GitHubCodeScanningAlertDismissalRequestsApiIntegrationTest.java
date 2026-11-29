package io.github.piotr_janczukowicz.github.api.codescanning;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubCodeScanningAlertDismissalRequestsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCodeScanningAlertDismissalRequestsApi, R> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCodeScanningAlertDismissalRequestsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubCodeScanningAlertDismissalRequestsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubCodeScanningAlertDismissalRequestsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listOrgDismissalRequests_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/dismissal-requests/code-scanning",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubCodeScanningAlertDismissalRequest.class,
                                        "code-scanning-alert-dismissal-request.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base + "/orgs/org/dismissal-requests/code-scanning?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubCodeScanningAlertDismissalRequest.class,
                                "code-scanning-alert-dismissal-request.json")
                        + "]"));

        final List<GitHubCodeScanningAlertDismissalRequest> items =
                call(api -> api.listOrgDismissalRequests("org").all());

        assertThat(items)
                .containsExactly(
                        CodeScanningCatalogFixtures.codeScanningAlertDismissalRequest(),
                        CodeScanningCatalogFixtures.codeScanningAlertDismissalRequest());
        HTTP.verifyRequested(GET, "/orgs/org/dismissal-requests/code-scanning", 2);
    }

    @Test
    void listDismissalRequestsForRepo_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/dismissal-requests/code-scanning",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubCodeScanningAlertDismissalRequest.class,
                                        "code-scanning-alert-dismissal-request.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/repos/owner/repo/dismissal-requests/code-scanning?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubCodeScanningAlertDismissalRequest.class,
                                "code-scanning-alert-dismissal-request.json")
                        + "]"));

        final List<GitHubCodeScanningAlertDismissalRequest> items =
                call(api -> api.listDismissalRequestsForRepo("owner", "repo").all());

        assertThat(items)
                .containsExactly(
                        CodeScanningCatalogFixtures.codeScanningAlertDismissalRequest(),
                        CodeScanningCatalogFixtures.codeScanningAlertDismissalRequest());
        HTTP.verifyRequested(GET, "/repos/owner/repo/dismissal-requests/code-scanning", 2);
    }

    @Test
    void getDismissalRequestForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/dismissal-requests/code-scanning/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodeScanningAlertDismissalRequest.class, "code-scanning-alert-dismissal-request.json")));

        final Optional<GitHubCodeScanningAlertDismissalRequest> result =
                call(api -> api.getDismissalRequestForRepo("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(CodeScanningCatalogFixtures.codeScanningAlertDismissalRequest());
        HTTP.verifyRequested(GET, "/repos/owner/repo/dismissal-requests/code-scanning/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/dismissal-requests/code-scanning/3000000000");
    }

    @Test
    void getDismissalRequestForRepo_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET, "/repos/owner/repo/dismissal-requests/code-scanning/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubCodeScanningAlertDismissalRequest> result =
                call(api -> api.getDismissalRequestForRepo("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/dismissal-requests/code-scanning/3000000000");
    }

    @Test
    void reviewDismissalRequestForRepo_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/dismissal-requests/code-scanning/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.reviewDismissalRequestForRepo(
                "owner", "repo", 3_000_000_000L, CodeScanningCatalogFixtures.reviewDismissalRequestPayload()));

        HTTP.verifyRequested(PATCH, "/repos/owner/repo/dismissal-requests/code-scanning/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/dismissal-requests/code-scanning/3000000000",
                GitHubApiStubSupport.json(CodeScanningCatalogFixtures.reviewDismissalRequestPayload()));
        HTTP.verifyHeader(
                PATCH,
                "/repos/owner/repo/dismissal-requests/code-scanning/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void reviewDismissalRequestForRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/dismissal-requests/code-scanning/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCodeScanningAlertDismissalRequestsApi> request =
                api -> api.reviewDismissalRequestForRepo(
                        "owner", "repo", 3_000_000_000L, CodeScanningCatalogFixtures.reviewDismissalRequestPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/dismissal-requests/code-scanning/3000000000");
    }
}
