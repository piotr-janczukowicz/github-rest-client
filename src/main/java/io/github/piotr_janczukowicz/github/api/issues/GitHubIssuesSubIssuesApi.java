package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssue;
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

public final class GitHubIssuesSubIssuesApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate GET_PARENT =
            PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}/parent");
    private static final PathTemplate REMOVE_SUB_ISSUE =
            PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}/sub_issue");
    private static final PathTemplate LIST_SUB_ISSUES =
            PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}/sub_issues");
    private static final PathTemplate REPRIORITIZE_SUB_ISSUE =
            PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}/sub_issues/priority");
    private static final JsonType<List<GitHubIssue>> ISSUE_LIST_TYPE = JsonTypes.listOf(GitHubIssue.class);
    private static final GitHubListSpec<GitHubIssue> ISSUE_SPEC = GitHubListSpec.pages(ISSUE_LIST_TYPE);

    public GitHubIssuesSubIssuesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get parent ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/parent}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubIssue> getParent(final String owner, final String repo, final long issueNumber)
            throws IOException {
        requireFlavor("issues/get-parent", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_PARENT, owner, repo, issueNumber), GitHubIssue.class);
    }

    /**
     * Remove sub issue ({@code DELETE /repos/{owner}/{repo}/issues/{issue_number}/sub_issue}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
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
    public GitHubIssue removeSubIssue(
            final String owner, final String repo, final long issueNumber, final GitHubRemoveSubIssuePayload payload)
            throws IOException {
        requireFlavor("issues/remove-sub-issue", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(delete(REMOVE_SUB_ISSUE, owner, repo, issueNumber), payload), GitHubIssue.class);
    }

    /**
     * List sub issues ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/sub_issues}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubIssue> listSubIssues(final String owner, final String repo, final long issueNumber)
            throws IOException {
        return listSubIssues(owner, repo, issueNumber, GitHubPageRequest.byPage());
    }

    /**
     * List sub issues ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/sub_issues}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubIssue> listSubIssues(
            final String owner, final String repo, final long issueNumber, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("issues/list-sub-issues", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, "request");
        return list(LIST_SUB_ISSUES, Map.of(), request, ISSUE_SPEC, owner, repo, issueNumber);
    }

    /**
     * Add sub issue ({@code POST /repos/{owner}/{repo}/issues/{issue_number}/sub_issues}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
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
    public GitHubIssue addSubIssue(
            final String owner, final String repo, final long issueNumber, final GitHubAddSubIssuePayload payload)
            throws IOException {
        requireFlavor("issues/add-sub-issue", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(LIST_SUB_ISSUES, owner, repo, issueNumber), payload), GitHubIssue.class);
    }

    /**
     * Reprioritize sub issue ({@code PATCH /repos/{owner}/{repo}/issues/{issue_number}/sub_issues/priority}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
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
    public GitHubIssue reprioritizeSubIssue(
            final String owner,
            final String repo,
            final long issueNumber,
            final GitHubReprioritizeSubIssuePayload payload)
            throws IOException {
        requireFlavor("issues/reprioritize-sub-issue", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(REPRIORITIZE_SUB_ISSUE, owner, repo, issueNumber), payload), GitHubIssue.class);
    }
}
