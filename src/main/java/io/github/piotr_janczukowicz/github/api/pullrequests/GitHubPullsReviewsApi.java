package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.pagination.GitHubListSpec;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class GitHubPullsReviewsApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_REVIEWS =
            PathTemplate.of("/repos/{owner}/{repo}/pulls/{pull_number}/reviews");
    private static final PathTemplate GET_REVIEW =
            PathTemplate.of("/repos/{owner}/{repo}/pulls/{pull_number}/reviews/{review_id}");
    private static final PathTemplate LIST_COMMENTS_FOR_REVIEW =
            PathTemplate.of("/repos/{owner}/{repo}/pulls/{pull_number}/reviews/{review_id}/comments");
    private static final PathTemplate DISMISS_REVIEW =
            PathTemplate.of("/repos/{owner}/{repo}/pulls/{pull_number}/reviews/{review_id}/dismissals");
    private static final PathTemplate SUBMIT_REVIEW =
            PathTemplate.of("/repos/{owner}/{repo}/pulls/{pull_number}/reviews/{review_id}/events");
    private static final JsonType<List<GitHubPullRequestReview>> PULL_REQUEST_REVIEW_LIST_TYPE =
            JsonTypes.listOf(GitHubPullRequestReview.class);
    private static final JsonType<List<GitHubReviewComment>> REVIEW_COMMENT_LIST_TYPE =
            JsonTypes.listOf(GitHubReviewComment.class);
    private static final GitHubListSpec<GitHubPullRequestReview> PULL_REQUEST_REVIEW_SPEC =
            GitHubListSpec.pages(PULL_REQUEST_REVIEW_LIST_TYPE);
    private static final GitHubListSpec<GitHubReviewComment> REVIEW_COMMENT_SPEC =
            GitHubListSpec.pages(REVIEW_COMMENT_LIST_TYPE);

    public GitHubPullsReviewsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List reviews ({@code GET /repos/{owner}/{repo}/pulls/{pull_number}/reviews}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull_number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPullRequestReview> listReviews(final String owner, final String repo, final long pullNumber)
            throws IOException {
        return listReviews(owner, repo, pullNumber, GitHubPageRequest.byPage());
    }

    /**
     * List reviews ({@code GET /repos/{owner}/{repo}/pulls/{pull_number}/reviews}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull_number
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPullRequestReview> listReviews(
            final String owner, final String repo, final long pullNumber, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, "request");
        return pageList(LIST_REVIEWS, Map.of(), request, PULL_REQUEST_REVIEW_SPEC, owner, repo, pullNumber);
    }

    /**
     * Create review ({@code POST /repos/{owner}/{repo}/pulls/{pull_number}/reviews}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull_number
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPullRequestReview createReview(
            final String owner, final String repo, final long pullNumber, final GitHubCreateReviewPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_REVIEWS, owner, repo, pullNumber), payload), GitHubPullRequestReview.class);
    }

    /**
     * Create review ({@code POST /repos/{owner}/{repo}/pulls/{pull_number}/reviews}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull_number
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPullRequestReview createReview(final String owner, final String repo, final long pullNumber)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(post(LIST_REVIEWS, owner, repo, pullNumber), GitHubPullRequestReview.class);
    }

    /**
     * Get review ({@code GET /repos/{owner}/{repo}/pulls/{pull_number}/reviews/{review_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull_number
     * @param reviewId the review_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubPullRequestReview> getReview(
            final String owner, final String repo, final long pullNumber, final long reviewId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_REVIEW, owner, repo, pullNumber, reviewId), GitHubPullRequestReview.class);
    }

    /**
     * Update review ({@code PUT /repos/{owner}/{repo}/pulls/{pull_number}/reviews/{review_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull_number
     * @param reviewId the review_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPullRequestReview updateReview(
            final String owner,
            final String repo,
            final long pullNumber,
            final long reviewId,
            final GitHubUpdateReviewPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_REVIEW, owner, repo, pullNumber, reviewId), payload),
                GitHubPullRequestReview.class);
    }

    /**
     * Delete pending review ({@code DELETE /repos/{owner}/{repo}/pulls/{pull_number}/reviews/{review_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull_number
     * @param reviewId the review_id
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPullRequestReview deletePendingReview(
            final String owner, final String repo, final long pullNumber, final long reviewId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(delete(GET_REVIEW, owner, repo, pullNumber, reviewId), GitHubPullRequestReview.class);
    }

    /**
     * List comments for review ({@code GET /repos/{owner}/{repo}/pulls/{pull_number}/reviews/{review_id}/comments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull_number
     * @param reviewId the review_id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubReviewComment> listCommentsForReview(
            final String owner, final String repo, final long pullNumber, final long reviewId) throws IOException {
        return listCommentsForReview(owner, repo, pullNumber, reviewId, GitHubPageRequest.byPage());
    }

    /**
     * List comments for review ({@code GET /repos/{owner}/{repo}/pulls/{pull_number}/reviews/{review_id}/comments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull_number
     * @param reviewId the review_id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubReviewComment> listCommentsForReview(
            final String owner,
            final String repo,
            final long pullNumber,
            final long reviewId,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, "request");
        return pageList(
                LIST_COMMENTS_FOR_REVIEW, Map.of(), request, REVIEW_COMMENT_SPEC, owner, repo, pullNumber, reviewId);
    }

    /**
     * Dismiss review ({@code PUT /repos/{owner}/{repo}/pulls/{pull_number}/reviews/{review_id}/dismissals}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull_number
     * @param reviewId the review_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPullRequestReview dismissReview(
            final String owner,
            final String repo,
            final long pullNumber,
            final long reviewId,
            final GitHubDismissReviewPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(DISMISS_REVIEW, owner, repo, pullNumber, reviewId), payload),
                GitHubPullRequestReview.class);
    }

    /**
     * Submit review ({@code POST /repos/{owner}/{repo}/pulls/{pull_number}/reviews/{review_id}/events}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull_number
     * @param reviewId the review_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPullRequestReview submitReview(
            final String owner,
            final String repo,
            final long pullNumber,
            final long reviewId,
            final GitHubSubmitReviewPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(SUBMIT_REVIEW, owner, repo, pullNumber, reviewId), payload),
                GitHubPullRequestReview.class);
    }
}
