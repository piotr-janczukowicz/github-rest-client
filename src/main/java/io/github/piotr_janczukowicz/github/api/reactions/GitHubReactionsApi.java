package io.github.piotr_janczukowicz.github.api.reactions;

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

public final class GitHubReactionsApi extends GitHubResourceApi {
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate LIST_FOR_COMMIT_COMMENT =
            PathTemplate.of("/repos/{owner}/{repo}/comments/{comment_id}/reactions");
    private static final PathTemplate DELETE_FOR_COMMIT_COMMENT =
            PathTemplate.of("/repos/{owner}/{repo}/comments/{comment_id}/reactions/{reaction_id}");
    private static final PathTemplate LIST_FOR_ISSUE_COMMENT =
            PathTemplate.of("/repos/{owner}/{repo}/issues/comments/{comment_id}/reactions");
    private static final PathTemplate DELETE_FOR_ISSUE_COMMENT =
            PathTemplate.of("/repos/{owner}/{repo}/issues/comments/{comment_id}/reactions/{reaction_id}");
    private static final PathTemplate LIST_FOR_ISSUE =
            PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}/reactions");
    private static final PathTemplate DELETE_FOR_ISSUE =
            PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}/reactions/{reaction_id}");
    private static final PathTemplate LIST_FOR_PULL_REQUEST_REVIEW_COMMENT =
            PathTemplate.of("/repos/{owner}/{repo}/pulls/comments/{comment_id}/reactions");
    private static final PathTemplate DELETE_FOR_PULL_REQUEST_COMMENT =
            PathTemplate.of("/repos/{owner}/{repo}/pulls/comments/{comment_id}/reactions/{reaction_id}");
    private static final PathTemplate LIST_FOR_RELEASE =
            PathTemplate.of("/repos/{owner}/{repo}/releases/{release_id}/reactions");
    private static final PathTemplate DELETE_FOR_RELEASE =
            PathTemplate.of("/repos/{owner}/{repo}/releases/{release_id}/reactions/{reaction_id}");
    private static final JsonType<List<GitHubReaction>> REACTION_LIST_TYPE = JsonTypes.listOf(GitHubReaction.class);
    private static final GitHubListSpec<GitHubReaction> REACTION_SPEC = GitHubListSpec.pages(REACTION_LIST_TYPE);

    public GitHubReactionsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List for commit comment ({@code GET /repos/{owner}/{repo}/comments/{comment_id}/reactions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commentId the comment_id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubReaction> listForCommitComment(final String owner, final String repo, final long commentId)
            throws IOException {
        return listForCommitComment(
                owner, repo, commentId, GitHubListForCommitCommentFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List for commit comment ({@code GET /repos/{owner}/{repo}/comments/{comment_id}/reactions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commentId the comment_id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubReaction> listForCommitComment(
            final String owner, final String repo, final long commentId, final GitHubPageRequest request)
            throws IOException {
        return listForCommitComment(owner, repo, commentId, GitHubListForCommitCommentFilter.empty(), request);
    }

    /**
     * List for commit comment ({@code GET /repos/{owner}/{repo}/comments/{comment_id}/reactions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commentId the comment_id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubReaction> listForCommitComment(
            final String owner, final String repo, final long commentId, final GitHubListForCommitCommentFilter filter)
            throws IOException {
        return listForCommitComment(owner, repo, commentId, filter, GitHubPageRequest.byPage());
    }

    /**
     * List for commit comment ({@code GET /repos/{owner}/{repo}/comments/{comment_id}/reactions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commentId the comment_id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubReaction> listForCommitComment(
            final String owner,
            final String repo,
            final long commentId,
            final GitHubListForCommitCommentFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(
                LIST_FOR_COMMIT_COMMENT, filter.toQueryParameters(), request, REACTION_SPEC, owner, repo, commentId);
    }

    /**
     * Create for commit comment ({@code POST /repos/{owner}/{repo}/comments/{comment_id}/reactions}).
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
    public GitHubReaction createForCommitComment(
            final String owner,
            final String repo,
            final long commentId,
            final GitHubCreateForCommitCommentPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_FOR_COMMIT_COMMENT, owner, repo, commentId), payload), GitHubReaction.class);
    }

    /**
     * Delete for commit comment ({@code DELETE /repos/{owner}/{repo}/comments/{comment_id}/reactions/{reaction_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commentId the comment_id
     * @param reactionId the reaction_id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteForCommitComment(
            final String owner, final String repo, final long commentId, final long reactionId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(DELETE_FOR_COMMIT_COMMENT, owner, repo, commentId, reactionId));
    }

    /**
     * List for issue comment ({@code GET /repos/{owner}/{repo}/issues/comments/{comment_id}/reactions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commentId the comment_id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubReaction> listForIssueComment(final String owner, final String repo, final long commentId)
            throws IOException {
        return listForIssueComment(
                owner, repo, commentId, GitHubListForCommitCommentFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List for issue comment ({@code GET /repos/{owner}/{repo}/issues/comments/{comment_id}/reactions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commentId the comment_id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubReaction> listForIssueComment(
            final String owner, final String repo, final long commentId, final GitHubPageRequest request)
            throws IOException {
        return listForIssueComment(owner, repo, commentId, GitHubListForCommitCommentFilter.empty(), request);
    }

    /**
     * List for issue comment ({@code GET /repos/{owner}/{repo}/issues/comments/{comment_id}/reactions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commentId the comment_id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubReaction> listForIssueComment(
            final String owner, final String repo, final long commentId, final GitHubListForCommitCommentFilter filter)
            throws IOException {
        return listForIssueComment(owner, repo, commentId, filter, GitHubPageRequest.byPage());
    }

    /**
     * List for issue comment ({@code GET /repos/{owner}/{repo}/issues/comments/{comment_id}/reactions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commentId the comment_id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubReaction> listForIssueComment(
            final String owner,
            final String repo,
            final long commentId,
            final GitHubListForCommitCommentFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(
                LIST_FOR_ISSUE_COMMENT, filter.toQueryParameters(), request, REACTION_SPEC, owner, repo, commentId);
    }

    /**
     * Create for issue comment ({@code POST /repos/{owner}/{repo}/issues/comments/{comment_id}/reactions}).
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
    public GitHubReaction createForIssueComment(
            final String owner,
            final String repo,
            final long commentId,
            final GitHubCreateForCommitCommentPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_FOR_ISSUE_COMMENT, owner, repo, commentId), payload), GitHubReaction.class);
    }

    /**
     * Delete for issue comment ({@code DELETE
     * /repos/{owner}/{repo}/issues/comments/{comment_id}/reactions/{reaction_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commentId the comment_id
     * @param reactionId the reaction_id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteForIssueComment(
            final String owner, final String repo, final long commentId, final long reactionId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(DELETE_FOR_ISSUE_COMMENT, owner, repo, commentId, reactionId));
    }

    /**
     * List for issue ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/reactions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue_number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubReaction> listForIssue(final String owner, final String repo, final long issueNumber)
            throws IOException {
        return listForIssue(
                owner, repo, issueNumber, GitHubListForCommitCommentFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List for issue ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/reactions}).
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
    public GitHubPage<GitHubReaction> listForIssue(
            final String owner, final String repo, final long issueNumber, final GitHubPageRequest request)
            throws IOException {
        return listForIssue(owner, repo, issueNumber, GitHubListForCommitCommentFilter.empty(), request);
    }

    /**
     * List for issue ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/reactions}).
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
    public GitHubPage<GitHubReaction> listForIssue(
            final String owner,
            final String repo,
            final long issueNumber,
            final GitHubListForCommitCommentFilter filter)
            throws IOException {
        return listForIssue(owner, repo, issueNumber, filter, GitHubPageRequest.byPage());
    }

    /**
     * List for issue ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/reactions}).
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
    public GitHubPage<GitHubReaction> listForIssue(
            final String owner,
            final String repo,
            final long issueNumber,
            final GitHubListForCommitCommentFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_FOR_ISSUE, filter.toQueryParameters(), request, REACTION_SPEC, owner, repo, issueNumber);
    }

    /**
     * Create for issue ({@code POST /repos/{owner}/{repo}/issues/{issue_number}/reactions}).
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
    public GitHubReaction createForIssue(
            final String owner,
            final String repo,
            final long issueNumber,
            final GitHubCreateForCommitCommentPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(LIST_FOR_ISSUE, owner, repo, issueNumber), payload), GitHubReaction.class);
    }

    /**
     * Delete for issue ({@code DELETE /repos/{owner}/{repo}/issues/{issue_number}/reactions/{reaction_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue_number
     * @param reactionId the reaction_id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteForIssue(final String owner, final String repo, final long issueNumber, final long reactionId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(DELETE_FOR_ISSUE, owner, repo, issueNumber, reactionId));
    }

    /**
     * List for pull request review comment ({@code GET /repos/{owner}/{repo}/pulls/comments/{comment_id}/reactions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commentId the comment_id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubReaction> listForPullRequestReviewComment(
            final String owner, final String repo, final long commentId) throws IOException {
        return listForPullRequestReviewComment(
                owner, repo, commentId, GitHubListForCommitCommentFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List for pull request review comment ({@code GET /repos/{owner}/{repo}/pulls/comments/{comment_id}/reactions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commentId the comment_id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubReaction> listForPullRequestReviewComment(
            final String owner, final String repo, final long commentId, final GitHubPageRequest request)
            throws IOException {
        return listForPullRequestReviewComment(
                owner, repo, commentId, GitHubListForCommitCommentFilter.empty(), request);
    }

    /**
     * List for pull request review comment ({@code GET /repos/{owner}/{repo}/pulls/comments/{comment_id}/reactions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commentId the comment_id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubReaction> listForPullRequestReviewComment(
            final String owner, final String repo, final long commentId, final GitHubListForCommitCommentFilter filter)
            throws IOException {
        return listForPullRequestReviewComment(owner, repo, commentId, filter, GitHubPageRequest.byPage());
    }

    /**
     * List for pull request review comment ({@code GET /repos/{owner}/{repo}/pulls/comments/{comment_id}/reactions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commentId the comment_id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubReaction> listForPullRequestReviewComment(
            final String owner,
            final String repo,
            final long commentId,
            final GitHubListForCommitCommentFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(
                LIST_FOR_PULL_REQUEST_REVIEW_COMMENT,
                filter.toQueryParameters(),
                request,
                REACTION_SPEC,
                owner,
                repo,
                commentId);
    }

    /**
     * Create for pull request review comment ({@code POST
     * /repos/{owner}/{repo}/pulls/comments/{comment_id}/reactions}).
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
    public GitHubReaction createForPullRequestReviewComment(
            final String owner,
            final String repo,
            final long commentId,
            final GitHubCreateForCommitCommentPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_FOR_PULL_REQUEST_REVIEW_COMMENT, owner, repo, commentId), payload),
                GitHubReaction.class);
    }

    /**
     * Delete for pull request comment ({@code DELETE
     * /repos/{owner}/{repo}/pulls/comments/{comment_id}/reactions/{reaction_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commentId the comment_id
     * @param reactionId the reaction_id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteForPullRequestComment(
            final String owner, final String repo, final long commentId, final long reactionId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(DELETE_FOR_PULL_REQUEST_COMMENT, owner, repo, commentId, reactionId));
    }

    /**
     * List for release ({@code GET /repos/{owner}/{repo}/releases/{release_id}/reactions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param releaseId the release_id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubReaction> listForRelease(final String owner, final String repo, final long releaseId)
            throws IOException {
        return listForRelease(owner, repo, releaseId, GitHubListForReleaseFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List for release ({@code GET /repos/{owner}/{repo}/releases/{release_id}/reactions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param releaseId the release_id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubReaction> listForRelease(
            final String owner, final String repo, final long releaseId, final GitHubPageRequest request)
            throws IOException {
        return listForRelease(owner, repo, releaseId, GitHubListForReleaseFilter.empty(), request);
    }

    /**
     * List for release ({@code GET /repos/{owner}/{repo}/releases/{release_id}/reactions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param releaseId the release_id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubReaction> listForRelease(
            final String owner, final String repo, final long releaseId, final GitHubListForReleaseFilter filter)
            throws IOException {
        return listForRelease(owner, repo, releaseId, filter, GitHubPageRequest.byPage());
    }

    /**
     * List for release ({@code GET /repos/{owner}/{repo}/releases/{release_id}/reactions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param releaseId the release_id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubReaction> listForRelease(
            final String owner,
            final String repo,
            final long releaseId,
            final GitHubListForReleaseFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_FOR_RELEASE, filter.toQueryParameters(), request, REACTION_SPEC, owner, repo, releaseId);
    }

    /**
     * Create for release ({@code POST /repos/{owner}/{repo}/releases/{release_id}/reactions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param releaseId the release_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubReaction createForRelease(
            final String owner, final String repo, final long releaseId, final GitHubCreateForReleasePayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(LIST_FOR_RELEASE, owner, repo, releaseId), payload), GitHubReaction.class);
    }

    /**
     * Delete for release ({@code DELETE /repos/{owner}/{repo}/releases/{release_id}/reactions/{reaction_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param releaseId the release_id
     * @param reactionId the reaction_id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteForRelease(final String owner, final String repo, final long releaseId, final long reactionId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(DELETE_FOR_RELEASE, owner, repo, releaseId, reactionId));
    }
}
