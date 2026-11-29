package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubIssueComment;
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

public final class GitHubIssuesCommentsApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_COMMENTS_FOR_REPO = PathTemplate.of("/repos/{owner}/{repo}/issues/comments");
    private static final PathTemplate GET_COMMENT =
            PathTemplate.of("/repos/{owner}/{repo}/issues/comments/{comment_id}");
    private static final PathTemplate PIN_COMMENT =
            PathTemplate.of("/repos/{owner}/{repo}/issues/comments/{comment_id}/pin");
    private static final PathTemplate LIST_COMMENTS =
            PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}/comments");
    private static final JsonType<List<GitHubIssueComment>> ISSUE_COMMENT_LIST_TYPE =
            JsonTypes.listOf(GitHubIssueComment.class);
    private static final GitHubListSpec<GitHubIssueComment> ISSUE_COMMENT_SINCE_SPEC =
            GitHubListSpec.since(ISSUE_COMMENT_LIST_TYPE);

    public GitHubIssuesCommentsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List comments for repo ({@code GET /repos/{owner}/{repo}/issues/comments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssueComment> listCommentsForRepo(final String owner, final String repo)
            throws IOException {
        return listCommentsForRepo(owner, repo, GitHubListCommentsForRepoFilter.empty(), GitHubPageRequest.bySince());
    }

    /**
     * List comments for repo ({@code GET /repos/{owner}/{repo}/issues/comments}).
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
    public GitHubPage<GitHubIssueComment> listCommentsForRepo(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listCommentsForRepo(owner, repo, GitHubListCommentsForRepoFilter.empty(), request);
    }

    /**
     * List comments for repo ({@code GET /repos/{owner}/{repo}/issues/comments}).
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
    public GitHubPage<GitHubIssueComment> listCommentsForRepo(
            final String owner, final String repo, final GitHubListCommentsForRepoFilter filter) throws IOException {
        return listCommentsForRepo(owner, repo, filter, GitHubPageRequest.bySince());
    }

    /**
     * List comments for repo ({@code GET /repos/{owner}/{repo}/issues/comments}).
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
    public GitHubPage<GitHubIssueComment> listCommentsForRepo(
            final String owner,
            final String repo,
            final GitHubListCommentsForRepoFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return pageList(
                LIST_COMMENTS_FOR_REPO, filter.toQueryParameters(), request, ISSUE_COMMENT_SINCE_SPEC, owner, repo);
    }

    /**
     * Get comment ({@code GET /repos/{owner}/{repo}/issues/comments/{comment_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commentId the comment_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubIssueComment> getComment(final String owner, final String repo, final long commentId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_COMMENT, owner, repo, commentId), GitHubIssueComment.class);
    }

    /**
     * Update comment ({@code PATCH /repos/{owner}/{repo}/issues/comments/{comment_id}}).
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
    public GitHubIssueComment updateComment(
            final String owner, final String repo, final long commentId, final GitHubUpdateCommentPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(patch(GET_COMMENT, owner, repo, commentId), payload), GitHubIssueComment.class);
    }

    /**
     * Delete comment ({@code DELETE /repos/{owner}/{repo}/issues/comments/{comment_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commentId the comment_id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteComment(final String owner, final String repo, final long commentId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(GET_COMMENT, owner, repo, commentId));
    }

    /**
     * Pin comment ({@code PUT /repos/{owner}/{repo}/issues/comments/{comment_id}/pin}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commentId the comment_id
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubIssueComment pinComment(final String owner, final String repo, final long commentId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(put(PIN_COMMENT, owner, repo, commentId), GitHubIssueComment.class);
    }

    /**
     * Unpin comment ({@code DELETE /repos/{owner}/{repo}/issues/comments/{comment_id}/pin}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commentId the comment_id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void unpinComment(final String owner, final String repo, final long commentId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(PIN_COMMENT, owner, repo, commentId));
    }

    /**
     * List comments ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/comments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue_number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssueComment> listComments(final String owner, final String repo, final long issueNumber)
            throws IOException {
        return listComments(owner, repo, issueNumber, GitHubListCommentsFilter.empty(), GitHubPageRequest.bySince());
    }

    /**
     * List comments ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/comments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue_number
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssueComment> listComments(
            final String owner, final String repo, final long issueNumber, final GitHubPageRequest request)
            throws IOException {
        return listComments(owner, repo, issueNumber, GitHubListCommentsFilter.empty(), request);
    }

    /**
     * List comments ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/comments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue_number
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssueComment> listComments(
            final String owner, final String repo, final long issueNumber, final GitHubListCommentsFilter filter)
            throws IOException {
        return listComments(owner, repo, issueNumber, filter, GitHubPageRequest.bySince());
    }

    /**
     * List comments ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/comments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue_number
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssueComment> listComments(
            final String owner,
            final String repo,
            final long issueNumber,
            final GitHubListCommentsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return pageList(
                LIST_COMMENTS, filter.toQueryParameters(), request, ISSUE_COMMENT_SINCE_SPEC, owner, repo, issueNumber);
    }

    /**
     * Create comment ({@code POST /repos/{owner}/{repo}/issues/{issue_number}/comments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue_number
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubIssueComment createComment(
            final String owner, final String repo, final long issueNumber, final GitHubCreateCommentPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(LIST_COMMENTS, owner, repo, issueNumber), payload), GitHubIssueComment.class);
    }
}
