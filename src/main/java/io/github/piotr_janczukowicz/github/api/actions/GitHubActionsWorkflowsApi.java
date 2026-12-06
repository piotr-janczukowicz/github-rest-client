package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKind;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public final class GitHubActionsWorkflowsApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_WORKFLOWID = "workflowId";
    private static final PathTemplate LIST_REPO_WORKFLOWS = PathTemplate.of("/repos/{owner}/{repo}/actions/workflows");
    private static final PathTemplate GET_WORKFLOW =
            PathTemplate.of("/repos/{owner}/{repo}/actions/workflows/{workflow_id}");
    private static final PathTemplate DISABLE_WORKFLOW =
            PathTemplate.of("/repos/{owner}/{repo}/actions/workflows/{workflow_id}/disable");
    private static final PathTemplate CREATE_WORKFLOW_DISPATCH =
            PathTemplate.of("/repos/{owner}/{repo}/actions/workflows/{workflow_id}/dispatches");
    private static final PathTemplate ENABLE_WORKFLOW =
            PathTemplate.of("/repos/{owner}/{repo}/actions/workflows/{workflow_id}/enable");
    private static final PathTemplate GET_WORKFLOW_USAGE =
            PathTemplate.of("/repos/{owner}/{repo}/actions/workflows/{workflow_id}/timing");
    private static final GitHubListSpec<GitHubWorkflow> WORKFLOWS_SPEC = GitHubListSpec.wrapped(
            Set.of(GitHubPageRequestKind.PAGE),
            GitHubWorkflows.class,
            GitHubWorkflows::workflows,
            GitHubWorkflows::totalCount);

    public GitHubActionsWorkflowsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List repo workflows ({@code GET /repos/{owner}/{repo}/actions/workflows}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubWorkflow> listRepoWorkflows(final String owner, final String repo) throws IOException {
        return listRepoWorkflows(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List repo workflows ({@code GET /repos/{owner}/{repo}/actions/workflows}).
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
    public GitHubPage<GitHubWorkflow> listRepoWorkflows(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, "request");
        return list(LIST_REPO_WORKFLOWS, Map.of(), request, WORKFLOWS_SPEC, owner, repo);
    }

    /**
     * Get workflow ({@code GET /repos/{owner}/{repo}/actions/workflows/{workflow_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param workflowId the workflow id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code workflowId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubWorkflow> getWorkflow(final String owner, final String repo, final String workflowId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(workflowId, PARAM_WORKFLOWID);
        return caller.find(get(GET_WORKFLOW, owner, repo, workflowId), GitHubWorkflow.class);
    }

    /**
     * Disable workflow ({@code PUT /repos/{owner}/{repo}/actions/workflows/{workflow_id}/disable}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param workflowId the workflow id
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code workflowId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void disableWorkflow(final String owner, final String repo, final String workflowId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(workflowId, PARAM_WORKFLOWID);
        caller.send(put(DISABLE_WORKFLOW, owner, repo, workflowId));
    }

    /**
     * Create workflow dispatch ({@code POST /repos/{owner}/{repo}/actions/workflows/{workflow_id}/dispatches}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param workflowId the workflow id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code workflowId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubWorkflowDispatchResponse createWorkflowDispatch(
            final String owner,
            final String repo,
            final String workflowId,
            final GitHubCreateWorkflowDispatchPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(workflowId, PARAM_WORKFLOWID);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(CREATE_WORKFLOW_DISPATCH, owner, repo, workflowId), payload),
                GitHubWorkflowDispatchResponse.class);
    }

    /**
     * Enable workflow ({@code PUT /repos/{owner}/{repo}/actions/workflows/{workflow_id}/enable}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param workflowId the workflow id
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code workflowId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void enableWorkflow(final String owner, final String repo, final String workflowId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(workflowId, PARAM_WORKFLOWID);
        caller.send(put(ENABLE_WORKFLOW, owner, repo, workflowId));
    }

    /**
     * Get workflow usage ({@code GET /repos/{owner}/{repo}/actions/workflows/{workflow_id}/timing}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param workflowId the workflow id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code workflowId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubWorkflowUsage> getWorkflowUsage(
            final String owner, final String repo, final String workflowId) throws IOException {
        requireFlavor("actions/get-workflow-usage", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(workflowId, PARAM_WORKFLOWID);
        return caller.find(get(GET_WORKFLOW_USAGE, owner, repo, workflowId), GitHubWorkflowUsage.class);
    }
}
