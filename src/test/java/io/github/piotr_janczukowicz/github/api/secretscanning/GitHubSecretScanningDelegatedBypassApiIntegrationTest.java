package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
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
class GitHubSecretScanningDelegatedBypassApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubSecretScanningDelegatedBypassApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubSecretScanningDelegatedBypassApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubSecretScanningDelegatedBypassApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubSecretScanningDelegatedBypassApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listEnterpriseBypassRequests_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/bypass-requests/secret-scanning",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubSecretScanningBypassRequest.class, "secret-scanning-bypass-request.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/enterprises/enterprise/bypass-requests/secret-scanning?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubSecretScanningBypassRequest.class, "secret-scanning-bypass-request.json")
                        + "]"));

        final List<GitHubSecretScanningBypassRequest> items =
                call(api -> api.listEnterpriseBypassRequests("enterprise").all());

        assertThat(items)
                .containsExactly(
                        SecretScanningCatalogFixtures.secretScanningBypassRequest(),
                        SecretScanningCatalogFixtures.secretScanningBypassRequest());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/bypass-requests/secret-scanning", 2);
    }

    @Test
    void listOrgBypassRequests_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/bypass-requests/secret-scanning",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubSecretScanningBypassRequest.class, "secret-scanning-bypass-request.json")
                                + "]")
                        .header("Link", "<" + base + "/orgs/org/bypass-requests/secret-scanning?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubSecretScanningBypassRequest.class, "secret-scanning-bypass-request.json")
                        + "]"));

        final List<GitHubSecretScanningBypassRequest> items =
                call(api -> api.listOrgBypassRequests("org").all());

        assertThat(items)
                .containsExactly(
                        SecretScanningCatalogFixtures.secretScanningBypassRequest(),
                        SecretScanningCatalogFixtures.secretScanningBypassRequest());
        HTTP.verifyRequested(GET, "/orgs/org/bypass-requests/secret-scanning", 2);
    }

    @Test
    void listRepoBypassRequests_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/bypass-requests/secret-scanning",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubSecretScanningBypassRequest.class, "secret-scanning-bypass-request.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/bypass-requests/secret-scanning?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubSecretScanningBypassRequest.class, "secret-scanning-bypass-request.json")
                        + "]"));

        final List<GitHubSecretScanningBypassRequest> items =
                call(api -> api.listRepoBypassRequests("owner", "repo").all());

        assertThat(items)
                .containsExactly(
                        SecretScanningCatalogFixtures.secretScanningBypassRequest(),
                        SecretScanningCatalogFixtures.secretScanningBypassRequest());
        HTTP.verifyRequested(GET, "/repos/owner/repo/bypass-requests/secret-scanning", 2);
    }

    @Test
    void getBypassRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/bypass-requests/secret-scanning/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubSecretScanningBypassRequest.class, "secret-scanning-bypass-request.json")));

        final Optional<GitHubSecretScanningBypassRequest> result =
                call(api -> api.getBypassRequest("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(SecretScanningCatalogFixtures.secretScanningBypassRequest());
        HTTP.verifyRequested(GET, "/repos/owner/repo/bypass-requests/secret-scanning/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/bypass-requests/secret-scanning/3000000000");
    }

    @Test
    void getBypassRequest_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/bypass-requests/secret-scanning/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubSecretScanningBypassRequest> result =
                call(api -> api.getBypassRequest("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/bypass-requests/secret-scanning/3000000000");
    }

    @Test
    void reviewBypassRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/bypass-requests/secret-scanning/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubReviewBypassRequestResult.class, "review-bypass-request-result.json")));

        final GitHubReviewBypassRequestResult result = call(api -> api.reviewBypassRequest(
                "owner", "repo", 3_000_000_000L, SecretScanningCatalogFixtures.reviewBypassRequestPayload()));

        assertThat(result).isEqualTo(SecretScanningCatalogFixtures.reviewBypassRequestResult());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/bypass-requests/secret-scanning/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/bypass-requests/secret-scanning/3000000000",
                GitHubApiStubSupport.json(SecretScanningCatalogFixtures.reviewBypassRequestPayload()));
        HTTP.verifyHeader(
                PATCH,
                "/repos/owner/repo/bypass-requests/secret-scanning/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void reviewBypassRequest_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH, "/repos/owner/repo/bypass-requests/secret-scanning/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecretScanningDelegatedBypassApi, Object> request = api -> api.reviewBypassRequest(
                "owner", "repo", 3_000_000_000L, SecretScanningCatalogFixtures.reviewBypassRequestPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/bypass-requests/secret-scanning/3000000000");
    }

    @Test
    void dismissBypassResponse_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/bypass-responses/secret-scanning/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.dismissBypassResponse("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/bypass-responses/secret-scanning/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/bypass-responses/secret-scanning/3000000000");
    }

    @Test
    void dismissBypassResponse_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/bypass-responses/secret-scanning/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubSecretScanningDelegatedBypassApi> request =
                api -> api.dismissBypassResponse("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/bypass-responses/secret-scanning/3000000000");
    }
}
