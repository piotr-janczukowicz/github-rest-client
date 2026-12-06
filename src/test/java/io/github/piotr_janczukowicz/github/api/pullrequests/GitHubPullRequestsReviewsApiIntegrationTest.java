package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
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
class GitHubPullRequestsReviewsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubPullRequestsReviewsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubPullRequestsReviewsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listReviews_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/pulls/3000000000/reviews",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubPullRequestReview.class, "pull-request-review.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/pulls/3000000000/reviews?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubPullRequestReview.class, "pull-request-review.json") + "]"));

        final List<GitHubPullRequestReview> items =
                call(api -> api.listReviews("owner", "repo", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(
                        PullRequestsCatalogFixtures.pullRequestReview(),
                        PullRequestsCatalogFixtures.pullRequestReview());
        HTTP.verifyRequested(GET, "/repos/owner/repo/pulls/3000000000/reviews", 2);
    }

    @Test
    void createReview_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/pulls/3000000000/reviews",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPullRequestReview.class, "pull-request-review.json")));

        final GitHubPullRequestReview result = call(api ->
                api.createReview("owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.createReviewPayload()));

        assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestReview());
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls/3000000000/reviews");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/pulls/3000000000/reviews",
                GitHubApiStubSupport.json(PullRequestsCatalogFixtures.createReviewPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/pulls/3000000000/reviews", "Content-Type", "application/json");
    }

    @Test
    void createReview_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/pulls/3000000000/reviews", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestsReviewsApi, Object> request = api ->
                api.createReview("owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.createReviewPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls/3000000000/reviews");
    }

    @Test
    void createReviewWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/pulls/3000000000/reviews",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPullRequestReview.class, "pull-request-review.json")));

        final GitHubPullRequestReview result = call(api -> api.createReview("owner", "repo", 3_000_000_000L));

        assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestReview());
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls/3000000000/reviews");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/pulls/3000000000/reviews");
    }

    @Test
    void createReviewWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/pulls/3000000000/reviews", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestsReviewsApi, Object> request =
                api -> api.createReview("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls/3000000000/reviews");
    }

    @Test
    void getReview_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/pulls/3000000000/reviews/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPullRequestReview.class, "pull-request-review.json")));

        final Optional<GitHubPullRequestReview> result =
                call(api -> api.getReview("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(PullRequestsCatalogFixtures.pullRequestReview());
        HTTP.verifyRequested(GET, "/repos/owner/repo/pulls/3000000000/reviews/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/pulls/3000000000/reviews/3000000000");
    }

    @Test
    void getReview_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/pulls/3000000000/reviews/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubPullRequestReview> result =
                call(api -> api.getReview("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/pulls/3000000000/reviews/3000000000");
    }

    @Test
    void updateReview_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/pulls/3000000000/reviews/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPullRequestReview.class, "pull-request-review.json")));

        final GitHubPullRequestReview result = call(api -> api.updateReview(
                "owner", "repo", 3_000_000_000L, 3_000_000_000L, PullRequestsCatalogFixtures.updateReviewPayload()));

        assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestReview());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/pulls/3000000000/reviews/3000000000");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/pulls/3000000000/reviews/3000000000",
                GitHubApiStubSupport.json(PullRequestsCatalogFixtures.updateReviewPayload()));
        HTTP.verifyHeader(
                PUT, "/repos/owner/repo/pulls/3000000000/reviews/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateReview_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/pulls/3000000000/reviews/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestsReviewsApi, Object> request = api -> api.updateReview(
                "owner", "repo", 3_000_000_000L, 3_000_000_000L, PullRequestsCatalogFixtures.updateReviewPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/pulls/3000000000/reviews/3000000000");
    }

    @Test
    void deletePendingReview_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/pulls/3000000000/reviews/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPullRequestReview.class, "pull-request-review.json")));

        final GitHubPullRequestReview result =
                call(api -> api.deletePendingReview("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestReview());
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/pulls/3000000000/reviews/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/pulls/3000000000/reviews/3000000000");
    }

    @Test
    void deletePendingReview_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/pulls/3000000000/reviews/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestsReviewsApi, Object> request =
                api -> api.deletePendingReview("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/pulls/3000000000/reviews/3000000000");
    }

    @Test
    void listCommentsForReview_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/pulls/3000000000/reviews/3000000000/comments",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubReviewComment.class, "review-comment.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/repos/owner/repo/pulls/3000000000/reviews/3000000000/comments?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubReviewComment.class, "review-comment.json") + "]"));

        final List<GitHubReviewComment> items =
                call(api -> api.listCommentsForReview("owner", "repo", 3_000_000_000L, 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactly(
                        PullRequestsCatalogFixtures.reviewComment(), PullRequestsCatalogFixtures.reviewComment());
        HTTP.verifyRequested(GET, "/repos/owner/repo/pulls/3000000000/reviews/3000000000/comments", 2);
    }

    @Test
    void dismissReview_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/pulls/3000000000/reviews/3000000000/dismissals",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPullRequestReview.class, "pull-request-review.json")));

        final GitHubPullRequestReview result = call(api -> api.dismissReview(
                "owner", "repo", 3_000_000_000L, 3_000_000_000L, PullRequestsCatalogFixtures.dismissReviewPayload()));

        assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestReview());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/pulls/3000000000/reviews/3000000000/dismissals");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/pulls/3000000000/reviews/3000000000/dismissals",
                GitHubApiStubSupport.json(PullRequestsCatalogFixtures.dismissReviewPayload()));
        HTTP.verifyHeader(
                PUT,
                "/repos/owner/repo/pulls/3000000000/reviews/3000000000/dismissals",
                "Content-Type",
                "application/json");
    }

    @Test
    void dismissReview_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/pulls/3000000000/reviews/3000000000/dismissals",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestsReviewsApi, Object> request = api -> api.dismissReview(
                "owner", "repo", 3_000_000_000L, 3_000_000_000L, PullRequestsCatalogFixtures.dismissReviewPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/pulls/3000000000/reviews/3000000000/dismissals");
    }

    @Test
    void submitReview_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/pulls/3000000000/reviews/3000000000/events",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPullRequestReview.class, "pull-request-review.json")));

        final GitHubPullRequestReview result = call(api -> api.submitReview(
                "owner", "repo", 3_000_000_000L, 3_000_000_000L, PullRequestsCatalogFixtures.submitReviewPayload()));

        assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestReview());
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls/3000000000/reviews/3000000000/events");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/pulls/3000000000/reviews/3000000000/events",
                GitHubApiStubSupport.json(PullRequestsCatalogFixtures.submitReviewPayload()));
        HTTP.verifyHeader(
                POST,
                "/repos/owner/repo/pulls/3000000000/reviews/3000000000/events",
                "Content-Type",
                "application/json");
    }

    @Test
    void submitReview_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST, "/repos/owner/repo/pulls/3000000000/reviews/3000000000/events", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPullRequestsReviewsApi, Object> request = api -> api.submitReview(
                "owner", "repo", 3_000_000_000L, 3_000_000_000L, PullRequestsCatalogFixtures.submitReviewPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls/3000000000/reviews/3000000000/events");
    }
}
