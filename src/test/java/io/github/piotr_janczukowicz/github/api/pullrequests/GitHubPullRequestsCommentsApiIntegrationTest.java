package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestReviewComment;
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
class GitHubPullRequestsCommentsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubPullRequestsCommentsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubPullRequestsCommentsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubPullRequestsCommentsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubPullRequestsCommentsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listReviewCommentsForRepo_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/pulls/comments",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubPullRequestReviewComment.class, "pull-request-review-comment.json")
                                + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/pulls/comments?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubPullRequestReviewComment.class, "pull-request-review-comment.json")
                        + "]"));

        final List<GitHubPullRequestReviewComment> items =
                call(api -> api.listReviewCommentsForRepo("owner", "repo").all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.pullRequestReviewComment(),
                        CommonCatalogFixtures.pullRequestReviewComment());
        HTTP.verifyRequested(GET, "/repos/owner/repo/pulls/comments", 2);
    }

    @Test
    void getReviewComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/pulls/comments/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubPullRequestReviewComment.class, "pull-request-review-comment.json")));

        final Optional<GitHubPullRequestReviewComment> result =
                call(api -> api.getReviewComment("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.pullRequestReviewComment());
        HTTP.verifyRequested(GET, "/repos/owner/repo/pulls/comments/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/pulls/comments/3000000000");
    }

    @Test
    void getReviewComment_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/pulls/comments/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubPullRequestReviewComment> result =
                call(api -> api.getReviewComment("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/pulls/comments/3000000000");
    }

    @Test
    void updateReviewComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/pulls/comments/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubPullRequestReviewComment.class, "pull-request-review-comment.json")));

        final GitHubPullRequestReviewComment result = call(api -> api.updateReviewComment(
                "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.updateReviewCommentPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequestReviewComment());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/pulls/comments/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/pulls/comments/3000000000",
                GitHubApiStubSupport.json(PullRequestsCatalogFixtures.updateReviewCommentPayload()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/pulls/comments/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateReviewComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/pulls/comments/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestsCommentsApi, Object> request = api -> api.updateReviewComment(
                "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.updateReviewCommentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/pulls/comments/3000000000");
    }

    @Test
    void deleteReviewComment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/pulls/comments/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteReviewComment("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/pulls/comments/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/pulls/comments/3000000000");
    }

    @Test
    void deleteReviewComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/pulls/comments/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubPullRequestsCommentsApi> request =
                api -> api.deleteReviewComment("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/pulls/comments/3000000000");
    }

    @Test
    void listReviewComments_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/pulls/3000000000/comments",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubPullRequestReviewComment.class, "pull-request-review-comment.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/pulls/3000000000/comments?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubPullRequestReviewComment.class, "pull-request-review-comment.json")
                        + "]"));

        final List<GitHubPullRequestReviewComment> items = call(
                api -> api.listReviewComments("owner", "repo", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.pullRequestReviewComment(),
                        CommonCatalogFixtures.pullRequestReviewComment());
        HTTP.verifyRequested(GET, "/repos/owner/repo/pulls/3000000000/comments", 2);
    }

    @Test
    void createReviewComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/pulls/3000000000/comments",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubPullRequestReviewComment.class, "pull-request-review-comment.json")));

        final GitHubPullRequestReviewComment result = call(api -> api.createReviewComment(
                "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.createReviewCommentPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequestReviewComment());
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls/3000000000/comments");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/pulls/3000000000/comments",
                GitHubApiStubSupport.json(PullRequestsCatalogFixtures.createReviewCommentPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/pulls/3000000000/comments", "Content-Type", "application/json");
    }

    @Test
    void createReviewComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/pulls/3000000000/comments", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestsCommentsApi, Object> request = api -> api.createReviewComment(
                "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.createReviewCommentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls/3000000000/comments");
    }

    @Test
    void createReplyForReviewComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/pulls/3000000000/comments/3000000000/replies",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubPullRequestReviewComment.class, "pull-request-review-comment.json")));

        final GitHubPullRequestReviewComment result = call(api -> api.createReplyForReviewComment(
                "owner",
                "repo",
                3_000_000_000L,
                3_000_000_000L,
                PullRequestsCatalogFixtures.createReviewCommentReplyPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequestReviewComment());
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls/3000000000/comments/3000000000/replies");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/pulls/3000000000/comments/3000000000/replies",
                GitHubApiStubSupport.json(PullRequestsCatalogFixtures.createReviewCommentReplyPayload()));
        HTTP.verifyHeader(
                POST,
                "/repos/owner/repo/pulls/3000000000/comments/3000000000/replies",
                "Content-Type",
                "application/json");
    }

    @Test
    void createReplyForReviewComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/repos/owner/repo/pulls/3000000000/comments/3000000000/replies",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestsCommentsApi, Object> request = api -> api.createReplyForReviewComment(
                "owner",
                "repo",
                3_000_000_000L,
                3_000_000_000L,
                PullRequestsCatalogFixtures.createReviewCommentReplyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls/3000000000/comments/3000000000/replies");
    }
}
