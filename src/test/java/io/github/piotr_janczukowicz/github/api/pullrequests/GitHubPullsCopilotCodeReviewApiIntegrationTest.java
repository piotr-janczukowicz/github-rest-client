package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubPullsCopilotCodeReviewApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubPullsCopilotCodeReviewApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubPullsCopilotCodeReviewApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void requestCopilotCodeReview_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/pulls/3000000000/copilot-code-review",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCopilotCodeReviewRequest.class, "copilot-code-review-request.json")));

        final GitHubCopilotCodeReviewRequest result = call(api -> api.requestCopilotCodeReview(
                "owner", "repo", 3_000_000_000L, PullrequestsCatalogFixtures.requestCopilotCodeReviewPayload()));

        assertThat(result).isEqualTo(PullrequestsCatalogFixtures.copilotCodeReviewRequest());
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls/3000000000/copilot-code-review");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/pulls/3000000000/copilot-code-review",
                GitHubApiStubSupport.json(PullrequestsCatalogFixtures.requestCopilotCodeReviewPayload()));
        HTTP.verifyHeader(
                POST, "/repos/owner/repo/pulls/3000000000/copilot-code-review", "Content-Type", "application/json");
    }

    @Test
    void requestCopilotCodeReview_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/pulls/3000000000/copilot-code-review", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullsCopilotCodeReviewApi, Object> request = api -> api.requestCopilotCodeReview(
                "owner", "repo", 3_000_000_000L, PullrequestsCatalogFixtures.requestCopilotCodeReviewPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls/3000000000/copilot-code-review");
    }

    @Test
    void requestCopilotCodeReviewWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/pulls/3000000000/copilot-code-review",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCopilotCodeReviewRequest.class, "copilot-code-review-request.json")));

        final GitHubCopilotCodeReviewRequest result =
                call(api -> api.requestCopilotCodeReview("owner", "repo", 3_000_000_000L));

        assertThat(result).isEqualTo(PullrequestsCatalogFixtures.copilotCodeReviewRequest());
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls/3000000000/copilot-code-review");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/pulls/3000000000/copilot-code-review");
    }

    @Test
    void requestCopilotCodeReviewWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/pulls/3000000000/copilot-code-review", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullsCopilotCodeReviewApi, Object> request =
                api -> api.requestCopilotCodeReview("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls/3000000000/copilot-code-review");
    }
}
