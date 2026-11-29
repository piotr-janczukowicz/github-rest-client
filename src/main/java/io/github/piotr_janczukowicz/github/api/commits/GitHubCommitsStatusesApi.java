package io.github.piotr_janczukowicz.github.api.commits;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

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

public final class GitHubCommitsStatusesApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate GET_COMBINED_STATUS_FOR_REF =
            PathTemplate.of("/repos/{owner}/{repo}/commits/{+ref}/status");
    private static final PathTemplate LIST_COMMIT_STATUSES_FOR_REF =
            PathTemplate.of("/repos/{owner}/{repo}/commits/{+ref}/statuses");
    private static final PathTemplate CREATE_COMMIT_STATUS = PathTemplate.of("/repos/{owner}/{repo}/statuses/{+sha}");
    private static final JsonType<List<GitHubCommitStatus>> COMMIT_STATUS_LIST_TYPE =
            JsonTypes.listOf(GitHubCommitStatus.class);
    private static final GitHubListSpec<GitHubCommitStatus> COMMIT_STATUS_SPEC =
            GitHubListSpec.pages(COMMIT_STATUS_LIST_TYPE);

    public GitHubCommitsStatusesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get combined status for ref ({@code GET /repos/{owner}/{repo}/commits/{ref}/status}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ref the ref
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ref} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubCombinedCommitStatus> getCombinedStatusForRef(
            final String owner, final String repo, final String ref) throws IOException {
        return getCombinedStatusForRef(owner, repo, ref, GitHubPageRequest.none());
    }

    /**
     * Get combined status for ref ({@code GET /repos/{owner}/{repo}/commits/{ref}/status}).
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
    public Optional<GitHubCombinedCommitStatus> getCombinedStatusForRef(
            final String owner, final String repo, final String ref, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(ref, "ref");
        requireNonNull(request, "request");
        return caller.find(
                caller.pageParameters(
                        get(GET_COMBINED_STATUS_FOR_REF, owner, repo, ref),
                        request,
                        GitHubPageRequestKindValidators.PAGE),
                GitHubCombinedCommitStatus.class);
    }

    /**
     * List commit statuses for ref ({@code GET /repos/{owner}/{repo}/commits/{ref}/statuses}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ref the ref
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ref} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCommitStatus> listCommitStatusesForRef(
            final String owner, final String repo, final String ref) throws IOException {
        return listCommitStatusesForRef(owner, repo, ref, GitHubPageRequest.byPage());
    }

    /**
     * List commit statuses for ref ({@code GET /repos/{owner}/{repo}/commits/{ref}/statuses}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ref the ref
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ref} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCommitStatus> listCommitStatusesForRef(
            final String owner, final String repo, final String ref, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(ref, "ref");
        requireNonNull(request, "request");
        return pageList(LIST_COMMIT_STATUSES_FOR_REF, Map.of(), request, COMMIT_STATUS_SPEC, owner, repo, ref);
    }

    /**
     * Create commit status ({@code POST /repos/{owner}/{repo}/statuses/{sha}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param sha the sha
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code sha} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubCommitStatus createCommitStatus(
            final String owner, final String repo, final String sha, final GitHubCreateCommitStatusPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(sha, "sha");
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(CREATE_COMMIT_STATUS, owner, repo, sha), payload), GitHubCommitStatus.class);
    }
}
