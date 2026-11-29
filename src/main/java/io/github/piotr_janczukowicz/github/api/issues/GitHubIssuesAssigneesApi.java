package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubIssue;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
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

public final class GitHubIssuesAssigneesApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_ASSIGNEES = PathTemplate.of("/repos/{owner}/{repo}/assignees");
    private static final PathTemplate CHECK_USER_CAN_BE_ASSIGNED =
            PathTemplate.of("/repos/{owner}/{repo}/assignees/{assignee}");
    private static final PathTemplate ADD_ASSIGNEES =
            PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}/assignees");
    private static final PathTemplate CHECK_USER_CAN_BE_ASSIGNED_TO_ISSUE =
            PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}/assignees/{assignee}");
    private static final JsonType<List<GitHubSimpleUser>> SIMPLE_USER_LIST_TYPE =
            JsonTypes.listOf(GitHubSimpleUser.class);
    private static final GitHubListSpec<GitHubSimpleUser> SIMPLE_USER_SPEC =
            GitHubListSpec.pages(SIMPLE_USER_LIST_TYPE);

    public GitHubIssuesAssigneesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List assignees ({@code GET /repos/{owner}/{repo}/assignees}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleUser> listAssignees(final String owner, final String repo) throws IOException {
        return listAssignees(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List assignees ({@code GET /repos/{owner}/{repo}/assignees}).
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
    public GitHubPage<GitHubSimpleUser> listAssignees(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, "request");
        return pageList(LIST_ASSIGNEES, Map.of(), request, SIMPLE_USER_SPEC, owner, repo);
    }

    /**
     * Check user can be assigned ({@code GET /repos/{owner}/{repo}/assignees/{assignee}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param assignee the assignee
     * @return whether the resource exists
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code assignee} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public boolean checkUserCanBeAssigned(final String owner, final String repo, final String assignee)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(assignee, "assignee");
        return caller.exists(get(CHECK_USER_CAN_BE_ASSIGNED, owner, repo, assignee));
    }

    /**
     * Add assignees ({@code POST /repos/{owner}/{repo}/issues/{issue_number}/assignees}).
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
    public GitHubIssue addAssignees(
            final String owner, final String repo, final long issueNumber, final GitHubAddAssigneesPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(ADD_ASSIGNEES, owner, repo, issueNumber), payload), GitHubIssue.class);
    }

    /**
     * Add assignees ({@code POST /repos/{owner}/{repo}/issues/{issue_number}/assignees}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue_number
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubIssue addAssignees(final String owner, final String repo, final long issueNumber) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(post(ADD_ASSIGNEES, owner, repo, issueNumber), GitHubIssue.class);
    }

    /**
     * Remove assignees ({@code DELETE /repos/{owner}/{repo}/issues/{issue_number}/assignees}).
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
    public GitHubIssue removeAssignees(
            final String owner, final String repo, final long issueNumber, final GitHubRemoveAssigneesPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(delete(ADD_ASSIGNEES, owner, repo, issueNumber), payload), GitHubIssue.class);
    }

    /**
     * Remove assignees ({@code DELETE /repos/{owner}/{repo}/issues/{issue_number}/assignees}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue_number
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubIssue removeAssignees(final String owner, final String repo, final long issueNumber)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(delete(ADD_ASSIGNEES, owner, repo, issueNumber), GitHubIssue.class);
    }

    /**
     * Check user can be assigned to issue ({@code GET
     * /repos/{owner}/{repo}/issues/{issue_number}/assignees/{assignee}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue_number
     * @param assignee the assignee
     * @return whether the resource exists
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code assignee} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public boolean checkUserCanBeAssignedToIssue(
            final String owner, final String repo, final long issueNumber, final String assignee) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(assignee, "assignee");
        return caller.exists(get(CHECK_USER_CAN_BE_ASSIGNED_TO_ISSUE, owner, repo, issueNumber, assignee));
    }
}
