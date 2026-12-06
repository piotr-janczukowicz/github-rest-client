package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubPullRequestsAgentMergeApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubPullRequestsAgentMergeApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubPullRequestsAgentMergeApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubPullRequestsAgentMergeApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubPullRequestsAgentMergeApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getAgentMergeEnrollment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/agents/repos/owner/repo/pulls/3000000000/agent-merge",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubGetAgentMergeEnrollmentResponse.class, "get-agent-merge-enrollment-response.json")));

        final Optional<GitHubGetAgentMergeEnrollmentResponse> result =
                call(api -> api.getAgentMergeEnrollment("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(PullRequestsCatalogFixtures.getAgentMergeEnrollmentResponse());
        HTTP.verifyRequested(GET, "/agents/repos/owner/repo/pulls/3000000000/agent-merge");
        HTTP.verifyAbsentBody(GET, "/agents/repos/owner/repo/pulls/3000000000/agent-merge");
    }

    @Test
    void getAgentMergeEnrollment_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/agents/repos/owner/repo/pulls/3000000000/agent-merge", GitHubApiStubSupport.notFound());

        final Optional<GitHubGetAgentMergeEnrollmentResponse> result =
                call(api -> api.getAgentMergeEnrollment("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/agents/repos/owner/repo/pulls/3000000000/agent-merge");
    }

    @Test
    void putAgentMergeEnrollment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/agents/repos/owner/repo/pulls/3000000000/agent-merge",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubPutAgentMergeEnrollmentResponse.class, "put-agent-merge-enrollment-response.json")));

        final GitHubPutAgentMergeEnrollmentResponse result = call(api -> api.putAgentMergeEnrollment(
                "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.putAgentMergeEnrollmentPayload()));

        assertThat(result).isEqualTo(PullRequestsCatalogFixtures.putAgentMergeEnrollmentResponse());
        HTTP.verifyRequested(PUT, "/agents/repos/owner/repo/pulls/3000000000/agent-merge");
        HTTP.verifyBody(
                PUT,
                "/agents/repos/owner/repo/pulls/3000000000/agent-merge",
                GitHubApiStubSupport.json(PullRequestsCatalogFixtures.putAgentMergeEnrollmentPayload()));
        HTTP.verifyHeader(
                PUT, "/agents/repos/owner/repo/pulls/3000000000/agent-merge", "Content-Type", "application/json");
    }

    @Test
    void putAgentMergeEnrollment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/agents/repos/owner/repo/pulls/3000000000/agent-merge", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestsAgentMergeApi, Object> request = api -> api.putAgentMergeEnrollment(
                "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.putAgentMergeEnrollmentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/agents/repos/owner/repo/pulls/3000000000/agent-merge");
    }

    @Test
    void deleteAgentMergeEnrollment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/agents/repos/owner/repo/pulls/3000000000/agent-merge", GitHubApiStubSupport.noContent());

        run(api -> api.deleteAgentMergeEnrollment("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/agents/repos/owner/repo/pulls/3000000000/agent-merge");
        HTTP.verifyAbsentBody(DELETE, "/agents/repos/owner/repo/pulls/3000000000/agent-merge");
    }

    @Test
    void deleteAgentMergeEnrollment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/agents/repos/owner/repo/pulls/3000000000/agent-merge", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubPullRequestsAgentMergeApi> request =
                api -> api.deleteAgentMergeEnrollment("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/agents/repos/owner/repo/pulls/3000000000/agent-merge");
    }
}
