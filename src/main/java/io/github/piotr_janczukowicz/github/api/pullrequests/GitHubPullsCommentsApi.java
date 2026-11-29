package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestReviewComment;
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
import java.util.Optional;

public final class GitHubPullsCommentsApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_REVIEW_COMMENTS_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/pulls/comments");
    private static final PathTemplate GET_REVIEW_COMMENT =
            PathTemplate.of("/repos/{owner}/{repo}/pulls/comments/{comment_id}");
    private static final PathTemplate LIST_REVIEW_COMMENTS =
            PathTemplate.of("/repos/{owner}/{repo}/pulls/{pull_number}/comments");
    private static final PathTemplate CREATE_REPLY_FOR_REVIEW_COMMENT =
            PathTemplate.of("/repos/{owner}/{repo}/pulls/{pull_number}/comments/{comment_id}/replies");
    private static final JsonType<List<GitHubPullRequestReviewComment>> PULL_REQUEST_REVIEW_COMMENT_LIST_TYPE =
            JsonTypes.listOf(GitHubPullRequestReviewComment.class);
    private static final GitHubListSpec<GitHubPullRequestReviewComment> PULL_REQUEST_REVIEW_COMMENT_SINCE_SPEC =
            GitHubListSpec.since(PULL_REQUEST_REVIEW_COMMENT_LIST_TYPE);

    public GitHubPullsCommentsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List review comments for repo ({@code GET /repos/{owner}/{repo}/pulls/comments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPullRequestReviewComment> listReviewCommentsForRepo(final String owner, final String repo)
            throws IOException {
        return listReviewCommentsForRepo(
                owner, repo, GitHubListRepoReviewCommentsFilter.empty(), GitHubPageRequest.bySince());
    }

    /**
     * List review comments for repo ({@code GET /repos/{owner}/{repo}/pulls/comments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPullRequestReviewComment> listReviewCommentsForRepo(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listReviewCommentsForRepo(owner, repo, GitHubListRepoReviewCommentsFilter.empty(), request);
    }

    /**
     * List review comments for repo ({@code GET /repos/{owner}/{repo}/pulls/comments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPullRequestReviewComment> listReviewCommentsForRepo(
            final String owner, final String repo, final GitHubListRepoReviewCommentsFilter filter) throws IOException {
        return listReviewCommentsForRepo(owner, repo, filter, GitHubPageRequest.bySince());
    }

    /**
     * List review comments for repo ({@code GET /repos/{owner}/{repo}/pulls/comments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPullRequestReviewComment> listReviewCommentsForRepo(
            final String owner,
            final String repo,
            final GitHubListRepoReviewCommentsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return pageList(
                LIST_REVIEW_COMMENTS_FOR_REPO,
                filter.toQueryParameters(),
                request,
                PULL_REQUEST_REVIEW_COMMENT_SINCE_SPEC,
                owner,
                repo);
    }

    /**
     * Get review comment ({@code GET /repos/{owner}/{repo}/pulls/comments/{comment_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commentId the comment_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubPullRequestReviewComment> getReviewComment(
            final String owner, final String repo, final long commentId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_REVIEW_COMMENT, owner, repo, commentId), GitHubPullRequestReviewComment.class);
    }

    /**
     * Update review comment ({@code PATCH /repos/{owner}/{repo}/pulls/comments/{comment_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commentId the comment_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPullRequestReviewComment updateReviewComment(
            final String owner, final String repo, final long commentId, final GitHubUpdateReviewCommentPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_REVIEW_COMMENT, owner, repo, commentId), payload),
                GitHubPullRequestReviewComment.class);
    }

    /**
     * Delete review comment ({@code DELETE /repos/{owner}/{repo}/pulls/comments/{comment_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commentId the comment_id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteReviewComment(final String owner, final String repo, final long commentId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(GET_REVIEW_COMMENT, owner, repo, commentId));
    }

    /**
     * List review comments ({@code GET /repos/{owner}/{repo}/pulls/{pull_number}/comments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull_number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPullRequestReviewComment> listReviewComments(
            final String owner, final String repo, final long pullNumber) throws IOException {
        return listReviewComments(
                owner, repo, pullNumber, GitHubListPullReviewCommentsFilter.empty(), GitHubPageRequest.bySince());
    }

    /**
     * List review comments ({@code GET /repos/{owner}/{repo}/pulls/{pull_number}/comments}).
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
    public GitHubPage<GitHubPullRequestReviewComment> listReviewComments(
            final String owner, final String repo, final long pullNumber, final GitHubPageRequest request)
            throws IOException {
        return listReviewComments(owner, repo, pullNumber, GitHubListPullReviewCommentsFilter.empty(), request);
    }

    /**
     * List review comments ({@code GET /repos/{owner}/{repo}/pulls/{pull_number}/comments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull_number
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPullRequestReviewComment> listReviewComments(
            final String owner,
            final String repo,
            final long pullNumber,
            final GitHubListPullReviewCommentsFilter filter)
            throws IOException {
        return listReviewComments(owner, repo, pullNumber, filter, GitHubPageRequest.bySince());
    }

    /**
     * List review comments ({@code GET /repos/{owner}/{repo}/pulls/{pull_number}/comments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull_number
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPullRequestReviewComment> listReviewComments(
            final String owner,
            final String repo,
            final long pullNumber,
            final GitHubListPullReviewCommentsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return pageList(
                LIST_REVIEW_COMMENTS,
                filter.toQueryParameters(),
                request,
                PULL_REQUEST_REVIEW_COMMENT_SINCE_SPEC,
                owner,
                repo,
                pullNumber);
    }

    /**
     * Create review comment ({@code POST /repos/{owner}/{repo}/pulls/{pull_number}/comments}).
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
    public GitHubPullRequestReviewComment createReviewComment(
            final String owner,
            final String repo,
            final long pullNumber,
            final GitHubCreateReviewCommentPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_REVIEW_COMMENTS, owner, repo, pullNumber), payload),
                GitHubPullRequestReviewComment.class);
    }

    /**
     * Create reply for review comment ({@code POST
     * /repos/{owner}/{repo}/pulls/{pull_number}/comments/{comment_id}/replies}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull_number
     * @param commentId the comment_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPullRequestReviewComment createReplyForReviewComment(
            final String owner,
            final String repo,
            final long pullNumber,
            final long commentId,
            final GitHubCreateReviewCommentReplyPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(CREATE_REPLY_FOR_REVIEW_COMMENT, owner, repo, pullNumber, commentId), payload),
                GitHubPullRequestReviewComment.class);
    }
}
