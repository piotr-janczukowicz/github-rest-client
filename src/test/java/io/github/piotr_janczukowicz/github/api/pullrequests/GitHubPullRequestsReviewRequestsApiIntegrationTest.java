package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestSimple;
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
class GitHubPullRequestsReviewRequestsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubPullRequestsReviewRequestsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubPullRequestsReviewRequestsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listRequestedReviewers_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/pulls/3000000000/requested_reviewers",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubPullRequestReviewRequest.class, "pull-request-review-request.json")));

        final GitHubPullRequestReviewRequest result =
                call(api -> api.listRequestedReviewers("owner", "repo", 3_000_000_000L));

        assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestReviewRequest());
        HTTP.verifyRequested(GET, "/repos/owner/repo/pulls/3000000000/requested_reviewers");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/pulls/3000000000/requested_reviewers");
    }

    @Test
    void listRequestedReviewers_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/pulls/3000000000/requested_reviewers", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestsReviewRequestsApi, Object> request =
                api -> api.listRequestedReviewers("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/pulls/3000000000/requested_reviewers");
    }

    @Test
    void requestReviewers_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/pulls/3000000000/requested_reviewers",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPullRequestSimple.class, "pull-request-simple.json")));

        final GitHubPullRequestSimple result = call(api -> api.requestReviewers(
                "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.requestReviewersPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequestSimple());
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls/3000000000/requested_reviewers");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/pulls/3000000000/requested_reviewers",
                GitHubApiStubSupport.json(PullRequestsCatalogFixtures.requestReviewersPayload()));
        HTTP.verifyHeader(
                POST, "/repos/owner/repo/pulls/3000000000/requested_reviewers", "Content-Type", "application/json");
    }

    @Test
    void requestReviewers_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/pulls/3000000000/requested_reviewers", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestsReviewRequestsApi, Object> request = api -> api.requestReviewers(
                "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.requestReviewersPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls/3000000000/requested_reviewers");
    }

    @Test
    void requestReviewersWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/pulls/3000000000/requested_reviewers",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPullRequestSimple.class, "pull-request-simple.json")));

        final GitHubPullRequestSimple result = call(api -> api.requestReviewers("owner", "repo", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequestSimple());
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls/3000000000/requested_reviewers");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/pulls/3000000000/requested_reviewers");
    }

    @Test
    void requestReviewersWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/pulls/3000000000/requested_reviewers", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestsReviewRequestsApi, Object> request =
                api -> api.requestReviewers("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls/3000000000/requested_reviewers");
    }

    @Test
    void removeRequestedReviewers_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/pulls/3000000000/requested_reviewers",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPullRequestSimple.class, "pull-request-simple.json")));

        final GitHubPullRequestSimple result = call(api -> api.removeRequestedReviewers(
                "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.removeReviewersPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequestSimple());
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/pulls/3000000000/requested_reviewers");
        HTTP.verifyBody(
                DELETE,
                "/repos/owner/repo/pulls/3000000000/requested_reviewers",
                GitHubApiStubSupport.json(PullRequestsCatalogFixtures.removeReviewersPayload()));
        HTTP.verifyHeader(
                DELETE, "/repos/owner/repo/pulls/3000000000/requested_reviewers", "Content-Type", "application/json");
    }

    @Test
    void removeRequestedReviewers_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/pulls/3000000000/requested_reviewers", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestsReviewRequestsApi, Object> request = api -> api.removeRequestedReviewers(
                "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.removeReviewersPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/pulls/3000000000/requested_reviewers");
    }

    @Test
    void rerequestReviewers_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/pulls/3000000000/requested_reviewers/rerequest",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPullRequestSimple.class, "pull-request-simple.json")));

        final GitHubPullRequestSimple result = call(api -> api.rerequestReviewers(
                "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.rerequestReviewersPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequestSimple());
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls/3000000000/requested_reviewers/rerequest");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/pulls/3000000000/requested_reviewers/rerequest",
                GitHubApiStubSupport.json(PullRequestsCatalogFixtures.rerequestReviewersPayload()));
        HTTP.verifyHeader(
                POST,
                "/repos/owner/repo/pulls/3000000000/requested_reviewers/rerequest",
                "Content-Type",
                "application/json");
    }

    @Test
    void rerequestReviewers_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/repos/owner/repo/pulls/3000000000/requested_reviewers/rerequest",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestsReviewRequestsApi, Object> request = api -> api.rerequestReviewers(
                "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.rerequestReviewersPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls/3000000000/requested_reviewers/rerequest");
    }

    @Test
    void rerequestReviewersWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/pulls/3000000000/requested_reviewers/rerequest",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPullRequestSimple.class, "pull-request-simple.json")));

        final GitHubPullRequestSimple result = call(api -> api.rerequestReviewers("owner", "repo", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequestSimple());
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls/3000000000/requested_reviewers/rerequest");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/pulls/3000000000/requested_reviewers/rerequest");
    }

    @Test
    void rerequestReviewersWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/repos/owner/repo/pulls/3000000000/requested_reviewers/rerequest",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestsReviewRequestsApi, Object> request =
                api -> api.rerequestReviewers("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls/3000000000/requested_reviewers/rerequest");
    }
}
