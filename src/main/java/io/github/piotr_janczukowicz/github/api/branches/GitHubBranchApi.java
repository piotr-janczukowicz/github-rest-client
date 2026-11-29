package io.github.piotr_janczukowicz.github.api.branches;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubCommit;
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

public final class GitHubBranchApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_BRANCHES = PathTemplate.of("/repos/{owner}/{repo}/branches");
    private static final PathTemplate GET_BRANCH = PathTemplate.of("/repos/{owner}/{repo}/branches/{+branch}");
    private static final PathTemplate RENAME_BRANCH =
            PathTemplate.of("/repos/{owner}/{repo}/branches/{+branch}/rename");
    private static final PathTemplate MERGE_UPSTREAM = PathTemplate.of("/repos/{owner}/{repo}/merge-upstream");
    private static final PathTemplate MERGE = PathTemplate.of("/repos/{owner}/{repo}/merges");
    private static final JsonType<List<GitHubShortBranch>> SHORT_BRANCH_LIST_TYPE =
            JsonTypes.listOf(GitHubShortBranch.class);
    private static final GitHubListSpec<GitHubShortBranch> SHORT_BRANCH_SPEC =
            GitHubListSpec.pages(SHORT_BRANCH_LIST_TYPE);

    public GitHubBranchApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List branches ({@code GET /repos/{owner}/{repo}/branches}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubShortBranch> listBranches(final String owner, final String repo) throws IOException {
        return listBranches(owner, repo, GitHubListBranchesFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List branches ({@code GET /repos/{owner}/{repo}/branches}).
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
    public GitHubPage<GitHubShortBranch> listBranches(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listBranches(owner, repo, GitHubListBranchesFilter.empty(), request);
    }

    /**
     * List branches ({@code GET /repos/{owner}/{repo}/branches}).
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
    public GitHubPage<GitHubShortBranch> listBranches(
            final String owner, final String repo, final GitHubListBranchesFilter filter) throws IOException {
        return listBranches(owner, repo, filter, GitHubPageRequest.byPage());
    }

    /**
     * List branches ({@code GET /repos/{owner}/{repo}/branches}).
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
    public GitHubPage<GitHubShortBranch> listBranches(
            final String owner,
            final String repo,
            final GitHubListBranchesFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return pageList(LIST_BRANCHES, filter.toQueryParameters(), request, SHORT_BRANCH_SPEC, owner, repo);
    }

    /**
     * Get branch ({@code GET /repos/{owner}/{repo}/branches/{branch}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubBranchWithProtection> getBranch(final String owner, final String repo, final String branch)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, "branch");
        return caller.find(get(GET_BRANCH, owner, repo, branch), GitHubBranchWithProtection.class);
    }

    /**
     * Rename branch ({@code POST /repos/{owner}/{repo}/branches/{branch}/rename}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubBranchWithProtection renameBranch(
            final String owner, final String repo, final String branch, final GitHubRenameBranchPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, "branch");
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(RENAME_BRANCH, owner, repo, branch), payload), GitHubBranchWithProtection.class);
    }

    /**
     * Merge upstream ({@code POST /repos/{owner}/{repo}/merge-upstream}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubMergedUpstream mergeUpstream(
            final String owner, final String repo, final GitHubMergeUpstreamPayload payload) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(MERGE_UPSTREAM, owner, repo), payload), GitHubMergedUpstream.class);
    }

    /**
     * Merge ({@code POST /repos/{owner}/{repo}/merges}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @return the resource, or empty when GitHub answers with no body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubCommit> merge(final String owner, final String repo, final GitHubMergeBranchPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetchOptional(caller.json(post(MERGE, owner, repo), payload), GitHubCommit.class);
    }
}
