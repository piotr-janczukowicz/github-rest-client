package io.github.piotr_janczukowicz.github.api.secretscanning;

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
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubSecretScanningAlertDismissalRequestsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubSecretScanningAlertDismissalRequestsApi, R> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubSecretScanningAlertDismissalRequestsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listEnterpriseDismissalRequests_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/dismissal-requests/secret-scanning",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubSecretScanningDismissalRequest.class,
                                        "secret-scanning-dismissal-request.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/enterprises/enterprise/dismissal-requests/secret-scanning?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubSecretScanningDismissalRequest.class, "secret-scanning-dismissal-request.json")
                        + "]"));

        final List<GitHubSecretScanningDismissalRequest> items =
                call(api -> api.listEnterpriseDismissalRequests("enterprise").all());

        assertThat(items)
                .containsExactly(
                        SecretScanningCatalogFixtures.secretScanningDismissalRequest(),
                        SecretScanningCatalogFixtures.secretScanningDismissalRequest());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/dismissal-requests/secret-scanning", 2);
    }

    @Test
    void listOrgDismissalRequests_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/dismissal-requests/secret-scanning",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubSecretScanningDismissalRequest.class,
                                        "secret-scanning-dismissal-request.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base + "/orgs/org/dismissal-requests/secret-scanning?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubSecretScanningDismissalRequest.class, "secret-scanning-dismissal-request.json")
                        + "]"));

        final List<GitHubSecretScanningDismissalRequest> items =
                call(api -> api.listOrgDismissalRequests("org").all());

        assertThat(items)
                .containsExactly(
                        SecretScanningCatalogFixtures.secretScanningDismissalRequest(),
                        SecretScanningCatalogFixtures.secretScanningDismissalRequest());
        HTTP.verifyRequested(GET, "/orgs/org/dismissal-requests/secret-scanning", 2);
    }

    @Test
    void listRepoDismissalRequests_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/dismissal-requests/secret-scanning",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubSecretScanningDismissalRequest.class,
                                        "secret-scanning-dismissal-request.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/repos/owner/repo/dismissal-requests/secret-scanning?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubSecretScanningDismissalRequest.class, "secret-scanning-dismissal-request.json")
                        + "]"));

        final List<GitHubSecretScanningDismissalRequest> items =
                call(api -> api.listRepoDismissalRequests("owner", "repo").all());

        assertThat(items)
                .containsExactly(
                        SecretScanningCatalogFixtures.secretScanningDismissalRequest(),
                        SecretScanningCatalogFixtures.secretScanningDismissalRequest());
        HTTP.verifyRequested(GET, "/repos/owner/repo/dismissal-requests/secret-scanning", 2);
    }

    @Test
    void getDismissalRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/dismissal-requests/secret-scanning/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubSecretScanningDismissalRequest.class, "secret-scanning-dismissal-request.json")));

        final Optional<GitHubSecretScanningDismissalRequest> result =
                call(api -> api.getDismissalRequest("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(SecretScanningCatalogFixtures.secretScanningDismissalRequest());
        HTTP.verifyRequested(GET, "/repos/owner/repo/dismissal-requests/secret-scanning/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/dismissal-requests/secret-scanning/3000000000");
    }

    @Test
    void getDismissalRequest_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/dismissal-requests/secret-scanning/3000000000",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubSecretScanningDismissalRequest> result =
                call(api -> api.getDismissalRequest("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/dismissal-requests/secret-scanning/3000000000");
    }

    @Test
    void reviewDismissalRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/dismissal-requests/secret-scanning/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubReviewDismissalRequestResult.class, "review-dismissal-request-result.json")));

        final GitHubReviewDismissalRequestResult result = call(api -> api.reviewDismissalRequest(
                "owner", "repo", 3_000_000_000L, SecretScanningCatalogFixtures.reviewDismissalRequestPayload()));

        assertThat(result).isEqualTo(SecretScanningCatalogFixtures.reviewDismissalRequestResult());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/dismissal-requests/secret-scanning/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/dismissal-requests/secret-scanning/3000000000",
                GitHubApiStubSupport.json(SecretScanningCatalogFixtures.reviewDismissalRequestPayload()));
        HTTP.verifyHeader(
                PATCH,
                "/repos/owner/repo/dismissal-requests/secret-scanning/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void reviewDismissalRequest_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/dismissal-requests/secret-scanning/3000000000",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecretScanningAlertDismissalRequestsApi, Object> request =
                api -> api.reviewDismissalRequest(
                        "owner", "repo", 3_000_000_000L, SecretScanningCatalogFixtures.reviewDismissalRequestPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/dismissal-requests/secret-scanning/3000000000");
    }
}
