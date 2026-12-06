package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubCommit;
import io.github.piotr_janczukowicz.github.api.common.GitHubDiffEntry;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestSimple;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class GitHubPullRequestApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate LIST = PathTemplate.of("/repos/{owner}/{repo}/pulls");
    private static final PathTemplate GET = PathTemplate.of("/repos/{owner}/{repo}/pulls/{pull_number}");
    private static final PathTemplate LIST_COMMITS =
            PathTemplate.of("/repos/{owner}/{repo}/pulls/{pull_number}/commits");
    private static final PathTemplate LIST_FILES = PathTemplate.of("/repos/{owner}/{repo}/pulls/{pull_number}/files");
    private static final PathTemplate CHECK_IF_MERGED =
            PathTemplate.of("/repos/{owner}/{repo}/pulls/{pull_number}/merge");
    private static final PathTemplate MERGE_ASYNC =
            PathTemplate.of("/repos/{owner}/{repo}/pulls/{pull_number}/merge-async");
    private static final PathTemplate GET_MERGE_ASYNC_RESULT =
            PathTemplate.of("/repos/{owner}/{repo}/pulls/{pull_number}/merge-async/{uuid}");
    private static final PathTemplate UPDATE_BRANCH =
            PathTemplate.of("/repos/{owner}/{repo}/pulls/{pull_number}/update-branch");
    private static final JsonType<List<GitHubPullRequestSimple>> PULL_REQUEST_SIMPLE_LIST_TYPE =
            JsonTypes.listOf(GitHubPullRequestSimple.class);
    private static final JsonType<List<GitHubCommit>> COMMIT_LIST_TYPE = JsonTypes.listOf(GitHubCommit.class);
    private static final JsonType<List<GitHubDiffEntry>> DIFF_ENTRY_LIST_TYPE = JsonTypes.listOf(GitHubDiffEntry.class);
    private static final GitHubListSpec<GitHubPullRequestSimple> PULL_REQUEST_SIMPLE_SPEC =
            GitHubListSpec.pages(PULL_REQUEST_SIMPLE_LIST_TYPE);
    private static final GitHubListSpec<GitHubCommit> COMMIT_SPEC = GitHubListSpec.pages(COMMIT_LIST_TYPE);
    private static final GitHubListSpec<GitHubDiffEntry> DIFF_ENTRY_SPEC = GitHubListSpec.pages(DIFF_ENTRY_LIST_TYPE);

    public GitHubPullRequestApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List ({@code GET /repos/{owner}/{repo}/pulls}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPullRequestSimple> list(final String owner, final String repo) throws IOException {
        return list(owner, repo, GitHubListPullRequestsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List ({@code GET /repos/{owner}/{repo}/pulls}).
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
    public GitHubPage<GitHubPullRequestSimple> list(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return list(owner, repo, GitHubListPullRequestsFilter.empty(), request);
    }

    /**
     * List ({@code GET /repos/{owner}/{repo}/pulls}).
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
    public GitHubPage<GitHubPullRequestSimple> list(
            final String owner, final String repo, final GitHubListPullRequestsFilter filter) throws IOException {
        return list(owner, repo, filter, GitHubPageRequest.byPage());
    }

    /**
     * List ({@code GET /repos/{owner}/{repo}/pulls}).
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
    public GitHubPage<GitHubPullRequestSimple> list(
            final String owner,
            final String repo,
            final GitHubListPullRequestsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST, filter.toQueryParameters(), request, PULL_REQUEST_SIMPLE_SPEC, owner, repo);
    }

    /**
     * Create ({@code POST /repos/{owner}/{repo}/pulls}).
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
    public GitHubPullRequest create(final String owner, final String repo, final GitHubCreatePullRequestPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(LIST, owner, repo), payload), GitHubPullRequest.class);
    }

    /**
     * Get ({@code GET /repos/{owner}/{repo}/pulls/{pull_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubPullRequest> get(final String owner, final String repo, final long pullNumber)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET, owner, repo, pullNumber), GitHubPullRequest.class);
    }

    /**
     * Get diff ({@code GET /repos/{owner}/{repo}/pulls/{pull_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @return the text of the body, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<String> getDiff(final String owner, final String repo, final long pullNumber) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return findText(get(GET, owner, repo, pullNumber).withHeader("Accept", "application/vnd.github.diff"));
    }

    /**
     * Get patch ({@code GET /repos/{owner}/{repo}/pulls/{pull_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @return the text of the body, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<String> getPatch(final String owner, final String repo, final long pullNumber) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return findText(get(GET, owner, repo, pullNumber).withHeader("Accept", "application/vnd.github.patch"));
    }

    /**
     * Update ({@code PATCH /repos/{owner}/{repo}/pulls/{pull_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPullRequest update(
            final String owner, final String repo, final long pullNumber, final GitHubUpdatePullRequestPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(patch(GET, owner, repo, pullNumber), payload), GitHubPullRequest.class);
    }

    /**
     * Update ({@code PATCH /repos/{owner}/{repo}/pulls/{pull_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPullRequest update(final String owner, final String repo, final long pullNumber) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(patch(GET, owner, repo, pullNumber), GitHubPullRequest.class);
    }

    /**
     * List commits ({@code GET /repos/{owner}/{repo}/pulls/{pull_number}/commits}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCommit> listCommits(final String owner, final String repo, final long pullNumber)
            throws IOException {
        return listCommits(owner, repo, pullNumber, GitHubPageRequest.byPage());
    }

    /**
     * List commits ({@code GET /repos/{owner}/{repo}/pulls/{pull_number}/commits}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCommit> listCommits(
            final String owner, final String repo, final long pullNumber, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_COMMITS, Map.of(), request, COMMIT_SPEC, owner, repo, pullNumber);
    }

    /**
     * List files ({@code GET /repos/{owner}/{repo}/pulls/{pull_number}/files}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubDiffEntry> listFiles(final String owner, final String repo, final long pullNumber)
            throws IOException {
        return listFiles(owner, repo, pullNumber, GitHubPageRequest.byPage());
    }

    /**
     * List files ({@code GET /repos/{owner}/{repo}/pulls/{pull_number}/files}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubDiffEntry> listFiles(
            final String owner, final String repo, final long pullNumber, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_FILES, Map.of(), request, DIFF_ENTRY_SPEC, owner, repo, pullNumber);
    }

    /**
     * Check if merged ({@code GET /repos/{owner}/{repo}/pulls/{pull_number}/merge}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @return whether the resource exists
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public boolean checkIfMerged(final String owner, final String repo, final long pullNumber) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.exists(get(CHECK_IF_MERGED, owner, repo, pullNumber));
    }

    /**
     * Merge ({@code PUT /repos/{owner}/{repo}/pulls/{pull_number}/merge}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPullRequestMergeResult merge(
            final String owner, final String repo, final long pullNumber, final GitHubMergePullRequestPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(CHECK_IF_MERGED, owner, repo, pullNumber), payload),
                GitHubPullRequestMergeResult.class);
    }

    /**
     * Merge ({@code PUT /repos/{owner}/{repo}/pulls/{pull_number}/merge}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPullRequestMergeResult merge(final String owner, final String repo, final long pullNumber)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(put(CHECK_IF_MERGED, owner, repo, pullNumber), GitHubPullRequestMergeResult.class);
    }

    /**
     * Merge async ({@code PUT /repos/{owner}/{repo}/pulls/{pull_number}/merge-async}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPullRequestMergeAsyncResult mergeAsync(
            final String owner,
            final String repo,
            final long pullNumber,
            final GitHubMergePullRequestAsyncPayload payload)
            throws IOException {
        requireFlavor("pulls/merge-async", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(MERGE_ASYNC, owner, repo, pullNumber), payload),
                GitHubPullRequestMergeAsyncResult.class);
    }

    /**
     * Merge async ({@code PUT /repos/{owner}/{repo}/pulls/{pull_number}/merge-async}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPullRequestMergeAsyncResult mergeAsync(final String owner, final String repo, final long pullNumber)
            throws IOException {
        requireFlavor("pulls/merge-async", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(put(MERGE_ASYNC, owner, repo, pullNumber), GitHubPullRequestMergeAsyncResult.class);
    }

    /**
     * Get merge async result ({@code GET /repos/{owner}/{repo}/pulls/{pull_number}/merge-async/{uuid}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @param uuid the uuid
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code uuid} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubPullRequestMergeAsyncResult> getMergeAsyncResult(
            final String owner, final String repo, final long pullNumber, final String uuid) throws IOException {
        requireFlavor("pulls/get-merge-async-result", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(uuid, "uuid");
        return caller.find(
                get(GET_MERGE_ASYNC_RESULT, owner, repo, pullNumber, uuid), GitHubPullRequestMergeAsyncResult.class);
    }

    /**
     * Update branch ({@code PUT /repos/{owner}/{repo}/pulls/{pull_number}/update-branch}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPullRequestBranchUpdateResult updateBranch(
            final String owner,
            final String repo,
            final long pullNumber,
            final GitHubUpdatePullRequestBranchPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(UPDATE_BRANCH, owner, repo, pullNumber), payload),
                GitHubPullRequestBranchUpdateResult.class);
    }

    /**
     * Update branch ({@code PUT /repos/{owner}/{repo}/pulls/{pull_number}/update-branch}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPullRequestBranchUpdateResult updateBranch(
            final String owner, final String repo, final long pullNumber) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(put(UPDATE_BRANCH, owner, repo, pullNumber), GitHubPullRequestBranchUpdateResult.class);
    }
}
