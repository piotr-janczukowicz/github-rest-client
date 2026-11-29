package io.github.piotr_janczukowicz.github.api.commits;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubCommitComment;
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

public final class GitHubCommitsCommentsApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_COMMIT_COMMENTS_FOR_REPO = PathTemplate.of("/repos/{owner}/{repo}/comments");
    private static final PathTemplate GET_COMMIT_COMMENT =
            PathTemplate.of("/repos/{owner}/{repo}/comments/{comment_id}");
    private static final PathTemplate LIST_COMMENTS_FOR_COMMIT =
            PathTemplate.of("/repos/{owner}/{repo}/commits/{+commit_sha}/comments");
    private static final JsonType<List<GitHubCommitComment>> COMMIT_COMMENT_LIST_TYPE =
            JsonTypes.listOf(GitHubCommitComment.class);
    private static final GitHubListSpec<GitHubCommitComment> COMMIT_COMMENT_SPEC =
            GitHubListSpec.pages(COMMIT_COMMENT_LIST_TYPE);

    public GitHubCommitsCommentsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List commit comments for repo ({@code GET /repos/{owner}/{repo}/comments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCommitComment> listCommitCommentsForRepo(final String owner, final String repo)
            throws IOException {
        return listCommitCommentsForRepo(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List commit comments for repo ({@code GET /repos/{owner}/{repo}/comments}).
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
    public GitHubPage<GitHubCommitComment> listCommitCommentsForRepo(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, "request");
        return pageList(LIST_COMMIT_COMMENTS_FOR_REPO, Map.of(), request, COMMIT_COMMENT_SPEC, owner, repo);
    }

    /**
     * Get commit comment ({@code GET /repos/{owner}/{repo}/comments/{comment_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commentId the comment_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubCommitComment> getCommitComment(final String owner, final String repo, final long commentId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_COMMIT_COMMENT, owner, repo, commentId), GitHubCommitComment.class);
    }

    /**
     * Update commit comment ({@code PATCH /repos/{owner}/{repo}/comments/{comment_id}}).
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
    public GitHubCommitComment updateCommitComment(
            final String owner, final String repo, final long commentId, final GitHubUpdateCommitCommentPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(GET_COMMIT_COMMENT, owner, repo, commentId), payload), GitHubCommitComment.class);
    }

    /**
     * Delete commit comment ({@code DELETE /repos/{owner}/{repo}/comments/{comment_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commentId the comment_id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteCommitComment(final String owner, final String repo, final long commentId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(GET_COMMIT_COMMENT, owner, repo, commentId));
    }

    /**
     * List comments for commit ({@code GET /repos/{owner}/{repo}/commits/{commit_sha}/comments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commitSha the commit_sha
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code commitSha} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCommitComment> listCommentsForCommit(
            final String owner, final String repo, final String commitSha) throws IOException {
        return listCommentsForCommit(owner, repo, commitSha, GitHubPageRequest.byPage());
    }

    /**
     * List comments for commit ({@code GET /repos/{owner}/{repo}/commits/{commit_sha}/comments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commitSha the commit_sha
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code commitSha} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCommitComment> listCommentsForCommit(
            final String owner, final String repo, final String commitSha, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(commitSha, "commitSha");
        requireNonNull(request, "request");
        return pageList(LIST_COMMENTS_FOR_COMMIT, Map.of(), request, COMMIT_COMMENT_SPEC, owner, repo, commitSha);
    }

    /**
     * Create commit comment ({@code POST /repos/{owner}/{repo}/commits/{commit_sha}/comments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commitSha the commit_sha
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code commitSha} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubCommitComment createCommitComment(
            final String owner,
            final String repo,
            final String commitSha,
            final GitHubCreateCommitCommentPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(commitSha, "commitSha");
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(LIST_COMMENTS_FOR_COMMIT, owner, repo, commitSha), payload),
                GitHubCommitComment.class);
    }
}
