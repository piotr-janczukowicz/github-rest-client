package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubIssue;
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

public final class GitHubIssuesIssueDependenciesApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_DEPENDENCIES_BLOCKED_BY =
            PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}/dependencies/blocked_by");
    private static final PathTemplate REMOVE_DEPENDENCY_BLOCKED_BY =
            PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}/dependencies/blocked_by/{issue_id}");
    private static final PathTemplate LIST_DEPENDENCIES_BLOCKING =
            PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}/dependencies/blocking");
    private static final JsonType<List<GitHubIssue>> ISSUE_LIST_TYPE = JsonTypes.listOf(GitHubIssue.class);
    private static final GitHubListSpec<GitHubIssue> ISSUE_SPEC = GitHubListSpec.pages(ISSUE_LIST_TYPE);

    public GitHubIssuesIssueDependenciesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List dependencies blocked by ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/dependencies/blocked_by}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue_number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssue> listDependenciesBlockedBy(
            final String owner, final String repo, final long issueNumber) throws IOException {
        return listDependenciesBlockedBy(owner, repo, issueNumber, GitHubPageRequest.byPage());
    }

    /**
     * List dependencies blocked by ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/dependencies/blocked_by}).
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
    public GitHubPage<GitHubIssue> listDependenciesBlockedBy(
            final String owner, final String repo, final long issueNumber, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, "request");
        return pageList(LIST_DEPENDENCIES_BLOCKED_BY, Map.of(), request, ISSUE_SPEC, owner, repo, issueNumber);
    }

    /**
     * Add blocked by dependency ({@code POST /repos/{owner}/{repo}/issues/{issue_number}/dependencies/blocked_by}).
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
    public GitHubIssue addBlockedByDependency(
            final String owner,
            final String repo,
            final long issueNumber,
            final GitHubAddBlockedByDependencyPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(LIST_DEPENDENCIES_BLOCKED_BY, owner, repo, issueNumber), payload), GitHubIssue.class);
    }

    /**
     * Remove dependency blocked by ({@code DELETE
     * /repos/{owner}/{repo}/issues/{issue_number}/dependencies/blocked_by/{issue_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue_number
     * @param issueId the issue_id
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubIssue removeDependencyBlockedBy(
            final String owner, final String repo, final long issueNumber, final long issueId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(delete(REMOVE_DEPENDENCY_BLOCKED_BY, owner, repo, issueNumber, issueId), GitHubIssue.class);
    }

    /**
     * List dependencies blocking ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/dependencies/blocking}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue_number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssue> listDependenciesBlocking(
            final String owner, final String repo, final long issueNumber) throws IOException {
        return listDependenciesBlocking(owner, repo, issueNumber, GitHubPageRequest.byPage());
    }

    /**
     * List dependencies blocking ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/dependencies/blocking}).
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
    public GitHubPage<GitHubIssue> listDependenciesBlocking(
            final String owner, final String repo, final long issueNumber, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, "request");
        return pageList(LIST_DEPENDENCIES_BLOCKING, Map.of(), request, ISSUE_SPEC, owner, repo, issueNumber);
    }
}
