package io.github.piotr_janczukowicz.github.api.commits;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubCommit;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestSimple;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.pagination.GitHubListSpec;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKindValidators;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class GitHubCommitApi extends GitHubResourceApi {
    private static final String PARAM_ACCEPT = "Accept";
    private static final String PARAM_BASEHEAD = "basehead";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REF = "ref";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate LIST_COMMITS = PathTemplate.of("/repos/{owner}/{repo}/commits");
    private static final PathTemplate LIST_BRANCHES_FOR_HEAD_COMMIT =
            PathTemplate.of("/repos/{owner}/{repo}/commits/{+commit_sha}/branches-where-head");
    private static final PathTemplate LIST_PULL_REQUESTS_ASSOCIATED_WITH_COMMI =
            PathTemplate.of("/repos/{owner}/{repo}/commits/{+commit_sha}/pulls");
    private static final PathTemplate GET_COMMIT = PathTemplate.of("/repos/{owner}/{repo}/commits/{+ref}");
    private static final PathTemplate COMPARE_COMMITS = PathTemplate.of("/repos/{owner}/{repo}/compare/{+basehead}");
    private static final JsonType<List<GitHubCommit>> COMMIT_LIST_TYPE = JsonTypes.listOf(GitHubCommit.class);
    private static final JsonType<List<GitHubBranchShort>> BRANCH_SHORT_LIST_TYPE =
            JsonTypes.listOf(GitHubBranchShort.class);
    private static final JsonType<List<GitHubPullRequestSimple>> PULL_REQUEST_SIMPLE_LIST_TYPE =
            JsonTypes.listOf(GitHubPullRequestSimple.class);
    private static final GitHubListSpec<GitHubCommit> COMMIT_SINCE_SPEC = GitHubListSpec.since(COMMIT_LIST_TYPE);
    private static final GitHubListSpec<GitHubPullRequestSimple> PULL_REQUEST_SIMPLE_SPEC =
            GitHubListSpec.pages(PULL_REQUEST_SIMPLE_LIST_TYPE);

    public GitHubCommitApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List commits ({@code GET /repos/{owner}/{repo}/commits}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCommit> listCommits(final String owner, final String repo) throws IOException {
        return listCommits(owner, repo, GitHubListCommitsFilter.empty(), GitHubPageRequest.bySince());
    }

    /**
     * List commits ({@code GET /repos/{owner}/{repo}/commits}).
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
    public GitHubPage<GitHubCommit> listCommits(final String owner, final String repo, final GitHubPageRequest request)
            throws IOException {
        return listCommits(owner, repo, GitHubListCommitsFilter.empty(), request);
    }

    /**
     * List commits ({@code GET /repos/{owner}/{repo}/commits}).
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
    public GitHubPage<GitHubCommit> listCommits(
            final String owner, final String repo, final GitHubListCommitsFilter filter) throws IOException {
        return listCommits(owner, repo, filter, GitHubPageRequest.bySince());
    }

    /**
     * List commits ({@code GET /repos/{owner}/{repo}/commits}).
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
    public GitHubPage<GitHubCommit> listCommits(
            final String owner,
            final String repo,
            final GitHubListCommitsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_COMMITS, filter.toQueryParameters(), request, COMMIT_SINCE_SPEC, owner, repo);
    }

    /**
     * List branches for head commit ({@code GET /repos/{owner}/{repo}/commits/{commit_sha}/branches-where-head}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commitSha the commit_sha
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code commitSha} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubBranchShort> listBranchesForHeadCommit(
            final String owner, final String repo, final String commitSha) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(commitSha, "commitSha");
        return caller.fetch(get(LIST_BRANCHES_FOR_HEAD_COMMIT, owner, repo, commitSha), BRANCH_SHORT_LIST_TYPE);
    }

    /**
     * List pull requests associated with commit ({@code GET /repos/{owner}/{repo}/commits/{commit_sha}/pulls}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commitSha the commit_sha
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code commitSha} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPullRequestSimple> listPullRequestsAssociatedWithCommit(
            final String owner, final String repo, final String commitSha) throws IOException {
        return listPullRequestsAssociatedWithCommit(owner, repo, commitSha, GitHubPageRequest.byPage());
    }

    /**
     * List pull requests associated with commit ({@code GET /repos/{owner}/{repo}/commits/{commit_sha}/pulls}).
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
    public GitHubPage<GitHubPullRequestSimple> listPullRequestsAssociatedWithCommit(
            final String owner, final String repo, final String commitSha, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(commitSha, "commitSha");
        requireNonNull(request, PARAM_REQUEST);
        return pageList(
                LIST_PULL_REQUESTS_ASSOCIATED_WITH_COMMI,
                Map.of(),
                request,
                PULL_REQUEST_SIMPLE_SPEC,
                owner,
                repo,
                commitSha);
    }

    /**
     * Get commit ({@code GET /repos/{owner}/{repo}/commits/{ref}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ref the ref
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ref} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubCommit> getCommit(final String owner, final String repo, final String ref)
            throws IOException {
        return getCommit(owner, repo, ref, GitHubPageRequest.none());
    }

    /**
     * Get commit ({@code GET /repos/{owner}/{repo}/commits/{ref}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ref the ref
     * @param request the page to start at
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ref} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubCommit> getCommit(
            final String owner, final String repo, final String ref, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(ref, PARAM_REF);
        requireNonNull(request, PARAM_REQUEST);
        return caller.find(
                caller.pageParameters(get(GET_COMMIT, owner, repo, ref), request, GitHubPageRequestKindValidators.PAGE),
                GitHubCommit.class);
    }

    /**
     * Get commit diff ({@code GET /repos/{owner}/{repo}/commits/{ref}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ref the ref
     * @return the text of the body, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ref} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<String> getCommitDiff(final String owner, final String repo, final String ref) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(ref, PARAM_REF);
        return findText(get(GET_COMMIT, owner, repo, ref).withHeader(PARAM_ACCEPT, "application/vnd.github.diff"));
    }

    /**
     * Get commit patch ({@code GET /repos/{owner}/{repo}/commits/{ref}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ref the ref
     * @return the text of the body, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ref} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<String> getCommitPatch(final String owner, final String repo, final String ref) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(ref, PARAM_REF);
        return findText(get(GET_COMMIT, owner, repo, ref).withHeader(PARAM_ACCEPT, "application/vnd.github.patch"));
    }

    /**
     * Get commit sha ({@code GET /repos/{owner}/{repo}/commits/{ref}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ref the ref
     * @return the text of the body, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ref} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<String> getCommitSha(final String owner, final String repo, final String ref) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(ref, PARAM_REF);
        return findText(get(GET_COMMIT, owner, repo, ref).withHeader(PARAM_ACCEPT, "application/vnd.github.sha"));
    }

    /**
     * Compare commits ({@code GET /repos/{owner}/{repo}/compare/{basehead}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param basehead the basehead
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code basehead} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubCommitComparison> compareCommits(final String owner, final String repo, final String basehead)
            throws IOException {
        return compareCommits(owner, repo, basehead, GitHubPageRequest.none());
    }

    /**
     * Compare commits ({@code GET /repos/{owner}/{repo}/compare/{basehead}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param basehead the basehead
     * @param request the page to start at
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code basehead} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubCommitComparison> compareCommits(
            final String owner, final String repo, final String basehead, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(basehead, PARAM_BASEHEAD);
        requireNonNull(request, PARAM_REQUEST);
        return caller.find(
                caller.pageParameters(
                        get(COMPARE_COMMITS, owner, repo, basehead), request, GitHubPageRequestKindValidators.PAGE),
                GitHubCommitComparison.class);
    }

    /**
     * Compare commits diff ({@code GET /repos/{owner}/{repo}/compare/{basehead}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param basehead the basehead
     * @return the text of the body, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code basehead} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<String> compareCommitsDiff(final String owner, final String repo, final String basehead)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(basehead, PARAM_BASEHEAD);
        return findText(
                get(COMPARE_COMMITS, owner, repo, basehead).withHeader(PARAM_ACCEPT, "application/vnd.github.diff"));
    }

    /**
     * Compare commits patch ({@code GET /repos/{owner}/{repo}/compare/{basehead}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param basehead the basehead
     * @return the text of the body, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code basehead} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<String> compareCommitsPatch(final String owner, final String repo, final String basehead)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(basehead, PARAM_BASEHEAD);
        return findText(
                get(COMPARE_COMMITS, owner, repo, basehead).withHeader(PARAM_ACCEPT, "application/vnd.github.patch"));
    }
}
