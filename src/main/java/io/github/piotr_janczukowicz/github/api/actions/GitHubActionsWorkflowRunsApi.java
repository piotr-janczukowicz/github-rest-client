package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubDeployment;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKind;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URI;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public final class GitHubActionsWorkflowRunsApi extends GitHubResourceApi {
    private static final String ACCEPT_ANY = "*/*";
    private static final String PARAM_ACCEPT = "Accept";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate RE_RUN_JOB_FOR_WORKFLOW_RUN =
            PathTemplate.of("/repos/{owner}/{repo}/actions/jobs/{job_id}/rerun");
    private static final PathTemplate LIST_WORKFLOW_RUNS_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/actions/runs");
    private static final PathTemplate GET_WORKFLOW_RUN = PathTemplate.of("/repos/{owner}/{repo}/actions/runs/{run_id}");
    private static final PathTemplate GET_REVIEWS_FOR_RUN =
            PathTemplate.of("/repos/{owner}/{repo}/actions/runs/{run_id}/approvals");
    private static final PathTemplate APPROVE_WORKFLOW_RUN =
            PathTemplate.of("/repos/{owner}/{repo}/actions/runs/{run_id}/approve");
    private static final PathTemplate GET_WORKFLOW_RUN_ATTEMPT =
            PathTemplate.of("/repos/{owner}/{repo}/actions/runs/{run_id}/attempts/{attempt_number}");
    private static final PathTemplate DOWNLOAD_WORKFLOW_RUN_ATTEMPT_LOGS =
            PathTemplate.of("/repos/{owner}/{repo}/actions/runs/{run_id}/attempts/{attempt_number}/logs");
    private static final PathTemplate CANCEL_WORKFLOW_RUN =
            PathTemplate.of("/repos/{owner}/{repo}/actions/runs/{run_id}/cancel");
    private static final PathTemplate REVIEW_CUSTOM_GATES_FOR_RUN =
            PathTemplate.of("/repos/{owner}/{repo}/actions/runs/{run_id}/deployment_protection_rule");
    private static final PathTemplate FORCE_CANCEL_WORKFLOW_RUN =
            PathTemplate.of("/repos/{owner}/{repo}/actions/runs/{run_id}/force-cancel");
    private static final PathTemplate DOWNLOAD_WORKFLOW_RUN_LOGS =
            PathTemplate.of("/repos/{owner}/{repo}/actions/runs/{run_id}/logs");
    private static final PathTemplate GET_PENDING_DEPLOYMENTS_FOR_RUN =
            PathTemplate.of("/repos/{owner}/{repo}/actions/runs/{run_id}/pending_deployments");
    private static final PathTemplate RE_RUN_WORKFLOW =
            PathTemplate.of("/repos/{owner}/{repo}/actions/runs/{run_id}/rerun");
    private static final PathTemplate RE_RUN_WORKFLOW_FAILED_JOBS =
            PathTemplate.of("/repos/{owner}/{repo}/actions/runs/{run_id}/rerun-failed-jobs");
    private static final PathTemplate GET_WORKFLOW_RUN_USAGE =
            PathTemplate.of("/repos/{owner}/{repo}/actions/runs/{run_id}/timing");
    private static final PathTemplate LIST_WORKFLOW_RUNS =
            PathTemplate.of("/repos/{owner}/{repo}/actions/workflows/{workflow_id}/runs");
    private static final JsonType<List<GitHubEnvironmentApprovals>> ENVIRONMENT_APPROVALS_LIST_TYPE =
            JsonTypes.listOf(GitHubEnvironmentApprovals.class);
    private static final JsonType<List<GitHubPendingDeployment>> PENDING_DEPLOYMENT_LIST_TYPE =
            JsonTypes.listOf(GitHubPendingDeployment.class);
    private static final JsonType<List<GitHubDeployment>> DEPLOYMENT_LIST_TYPE =
            JsonTypes.listOf(GitHubDeployment.class);
    private static final GitHubListSpec<GitHubWorkflowRun> WORKFLOW_RUNS_SPEC = GitHubListSpec.wrapped(
            Set.of(GitHubPageRequestKind.PAGE),
            GitHubWorkflowRuns.class,
            GitHubWorkflowRuns::workflowRuns,
            GitHubWorkflowRuns::totalCount);

    public GitHubActionsWorkflowRunsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Re run job for workflow run ({@code POST /repos/{owner}/{repo}/actions/jobs/{job_id}/rerun}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param jobId the job id
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void reRunJobForWorkflowRun(
            final String owner, final String repo, final long jobId, final GitHubReRunJobForWorkflowRunPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(post(RE_RUN_JOB_FOR_WORKFLOW_RUN, owner, repo, jobId), payload));
    }

    /**
     * Re run job for workflow run ({@code POST /repos/{owner}/{repo}/actions/jobs/{job_id}/rerun}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param jobId the job id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void reRunJobForWorkflowRun(final String owner, final String repo, final long jobId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(post(RE_RUN_JOB_FOR_WORKFLOW_RUN, owner, repo, jobId));
    }

    /**
     * List workflow runs for repo ({@code GET /repos/{owner}/{repo}/actions/runs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubWorkflowRun> listWorkflowRunsForRepo(final String owner, final String repo)
            throws IOException {
        return listWorkflowRunsForRepo(
                owner, repo, GitHubListWorkflowRunsForRepoFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List workflow runs for repo ({@code GET /repos/{owner}/{repo}/actions/runs}).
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
    public GitHubPage<GitHubWorkflowRun> listWorkflowRunsForRepo(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listWorkflowRunsForRepo(owner, repo, GitHubListWorkflowRunsForRepoFilter.empty(), request);
    }

    /**
     * List workflow runs for repo ({@code GET /repos/{owner}/{repo}/actions/runs}).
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
    public GitHubPage<GitHubWorkflowRun> listWorkflowRunsForRepo(
            final String owner, final String repo, final GitHubListWorkflowRunsForRepoFilter filter)
            throws IOException {
        return listWorkflowRunsForRepo(owner, repo, filter, GitHubPageRequest.byPage());
    }

    /**
     * List workflow runs for repo ({@code GET /repos/{owner}/{repo}/actions/runs}).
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
    public GitHubPage<GitHubWorkflowRun> listWorkflowRunsForRepo(
            final String owner,
            final String repo,
            final GitHubListWorkflowRunsForRepoFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, "request");
        return list(LIST_WORKFLOW_RUNS_FOR_REPO, filter.toQueryParameters(), request, WORKFLOW_RUNS_SPEC, owner, repo);
    }

    /**
     * Get workflow run ({@code GET /repos/{owner}/{repo}/actions/runs/{run_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubWorkflowRun> getWorkflowRun(final String owner, final String repo, final long runId)
            throws IOException {
        return getWorkflowRun(owner, repo, runId, GitHubGetWorkflowRunFilter.empty());
    }

    /**
     * Get workflow run ({@code GET /repos/{owner}/{repo}/actions/runs/{run_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @param filter the optional query parameters
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubWorkflowRun> getWorkflowRun(
            final String owner, final String repo, final long runId, final GitHubGetWorkflowRunFilter filter)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        return caller.find(
                get(GET_WORKFLOW_RUN, owner, repo, runId).withQuery(filter.toQueryParameters()),
                GitHubWorkflowRun.class);
    }

    /**
     * Delete workflow run ({@code DELETE /repos/{owner}/{repo}/actions/runs/{run_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteWorkflowRun(final String owner, final String repo, final long runId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(GET_WORKFLOW_RUN, owner, repo, runId));
    }

    /**
     * Get reviews for run ({@code GET /repos/{owner}/{repo}/actions/runs/{run_id}/approvals}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @return the items
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubEnvironmentApprovals> getReviewsForRun(final String owner, final String repo, final long runId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(get(GET_REVIEWS_FOR_RUN, owner, repo, runId), ENVIRONMENT_APPROVALS_LIST_TYPE);
    }

    /**
     * Approve workflow run ({@code POST /repos/{owner}/{repo}/actions/runs/{run_id}/approve}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void approveWorkflowRun(final String owner, final String repo, final long runId) throws IOException {
        requireFlavor("actions/approve-workflow-run", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(post(APPROVE_WORKFLOW_RUN, owner, repo, runId));
    }

    /**
     * Get workflow run attempt ({@code GET /repos/{owner}/{repo}/actions/runs/{run_id}/attempts/{attempt_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @param attemptNumber the attempt number
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubWorkflowRun> getWorkflowRunAttempt(
            final String owner, final String repo, final long runId, final long attemptNumber) throws IOException {
        return getWorkflowRunAttempt(owner, repo, runId, attemptNumber, GitHubGetWorkflowRunAttemptFilter.empty());
    }

    /**
     * Get workflow run attempt ({@code GET /repos/{owner}/{repo}/actions/runs/{run_id}/attempts/{attempt_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @param attemptNumber the attempt number
     * @param filter the optional query parameters
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubWorkflowRun> getWorkflowRunAttempt(
            final String owner,
            final String repo,
            final long runId,
            final long attemptNumber,
            final GitHubGetWorkflowRunAttemptFilter filter)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        return caller.find(
                get(GET_WORKFLOW_RUN_ATTEMPT, owner, repo, runId, attemptNumber).withQuery(filter.toQueryParameters()),
                GitHubWorkflowRun.class);
    }

    /**
     * Download workflow run attempt logs ({@code GET
     * /repos/{owner}/{repo}/actions/runs/{run_id}/attempts/{attempt_number}/logs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @param attemptNumber the attempt number
     * @return the location GitHub redirects to
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public URI downloadWorkflowRunAttemptLogs(
            final String owner, final String repo, final long runId, final long attemptNumber) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.location(get(DOWNLOAD_WORKFLOW_RUN_ATTEMPT_LOGS, owner, repo, runId, attemptNumber));
    }

    /**
     * Download workflow run attempt logs ({@code GET
     * /repos/{owner}/{repo}/actions/runs/{run_id}/attempts/{attempt_number}/logs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @param attemptNumber the attempt number
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public long downloadWorkflowRunAttemptLogs(
            final String owner, final String repo, final long runId, final long attemptNumber, final OutputStream out)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(out, "out");
        return caller.download(
                get(DOWNLOAD_WORKFLOW_RUN_ATTEMPT_LOGS, owner, repo, runId, attemptNumber)
                        .withHeader(PARAM_ACCEPT, ACCEPT_ANY),
                out);
    }

    /**
     * Download workflow run attempt logs ({@code GET
     * /repos/{owner}/{repo}/actions/runs/{run_id}/attempts/{attempt_number}/logs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @param attemptNumber the attempt number
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Path downloadWorkflowRunAttemptLogs(
            final String owner, final String repo, final long runId, final long attemptNumber, final Path target)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(target, "target");
        return caller.download(
                get(DOWNLOAD_WORKFLOW_RUN_ATTEMPT_LOGS, owner, repo, runId, attemptNumber)
                        .withHeader(PARAM_ACCEPT, ACCEPT_ANY),
                target);
    }

    /**
     * Cancel workflow run ({@code POST /repos/{owner}/{repo}/actions/runs/{run_id}/cancel}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void cancelWorkflowRun(final String owner, final String repo, final long runId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(post(CANCEL_WORKFLOW_RUN, owner, repo, runId));
    }

    /**
     * Review custom gates for run ({@code POST
     * /repos/{owner}/{repo}/actions/runs/{run_id}/deployment_protection_rule}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void reviewCustomGatesForRun(
            final String owner, final String repo, final long runId, final GitHubReviewCustomGatesForRunPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(post(REVIEW_CUSTOM_GATES_FOR_RUN, owner, repo, runId), payload));
    }

    /**
     * Force cancel workflow run ({@code POST /repos/{owner}/{repo}/actions/runs/{run_id}/force-cancel}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void forceCancelWorkflowRun(final String owner, final String repo, final long runId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(post(FORCE_CANCEL_WORKFLOW_RUN, owner, repo, runId));
    }

    /**
     * Download workflow run logs ({@code GET /repos/{owner}/{repo}/actions/runs/{run_id}/logs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @return the location GitHub redirects to
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public URI downloadWorkflowRunLogs(final String owner, final String repo, final long runId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.location(get(DOWNLOAD_WORKFLOW_RUN_LOGS, owner, repo, runId));
    }

    /**
     * Download workflow run logs ({@code GET /repos/{owner}/{repo}/actions/runs/{run_id}/logs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public long downloadWorkflowRunLogs(final String owner, final String repo, final long runId, final OutputStream out)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(out, "out");
        return caller.download(
                get(DOWNLOAD_WORKFLOW_RUN_LOGS, owner, repo, runId).withHeader(PARAM_ACCEPT, ACCEPT_ANY), out);
    }

    /**
     * Download workflow run logs ({@code GET /repos/{owner}/{repo}/actions/runs/{run_id}/logs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Path downloadWorkflowRunLogs(final String owner, final String repo, final long runId, final Path target)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(target, "target");
        return caller.download(
                get(DOWNLOAD_WORKFLOW_RUN_LOGS, owner, repo, runId).withHeader(PARAM_ACCEPT, ACCEPT_ANY), target);
    }

    /**
     * Delete workflow run logs ({@code DELETE /repos/{owner}/{repo}/actions/runs/{run_id}/logs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteWorkflowRunLogs(final String owner, final String repo, final long runId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(DOWNLOAD_WORKFLOW_RUN_LOGS, owner, repo, runId));
    }

    /**
     * Get pending deployments for run ({@code GET /repos/{owner}/{repo}/actions/runs/{run_id}/pending_deployments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @return the items
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubPendingDeployment> getPendingDeploymentsForRun(
            final String owner, final String repo, final long runId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(get(GET_PENDING_DEPLOYMENTS_FOR_RUN, owner, repo, runId), PENDING_DEPLOYMENT_LIST_TYPE);
    }

    /**
     * Review pending deployments for run ({@code POST
     * /repos/{owner}/{repo}/actions/runs/{run_id}/pending_deployments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @param payload the request body
     * @return the items
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubDeployment> reviewPendingDeploymentsForRun(
            final String owner,
            final String repo,
            final long runId,
            final GitHubReviewPendingDeploymentsForRunPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(GET_PENDING_DEPLOYMENTS_FOR_RUN, owner, repo, runId), payload), DEPLOYMENT_LIST_TYPE);
    }

    /**
     * Re run workflow ({@code POST /repos/{owner}/{repo}/actions/runs/{run_id}/rerun}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void reRunWorkflow(
            final String owner, final String repo, final long runId, final GitHubReRunWorkflowPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(post(RE_RUN_WORKFLOW, owner, repo, runId), payload));
    }

    /**
     * Re run workflow ({@code POST /repos/{owner}/{repo}/actions/runs/{run_id}/rerun}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void reRunWorkflow(final String owner, final String repo, final long runId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(post(RE_RUN_WORKFLOW, owner, repo, runId));
    }

    /**
     * Re run workflow failed jobs ({@code POST /repos/{owner}/{repo}/actions/runs/{run_id}/rerun-failed-jobs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void reRunWorkflowFailedJobs(
            final String owner, final String repo, final long runId, final GitHubReRunWorkflowFailedJobsPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(post(RE_RUN_WORKFLOW_FAILED_JOBS, owner, repo, runId), payload));
    }

    /**
     * Re run workflow failed jobs ({@code POST /repos/{owner}/{repo}/actions/runs/{run_id}/rerun-failed-jobs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void reRunWorkflowFailedJobs(final String owner, final String repo, final long runId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(post(RE_RUN_WORKFLOW_FAILED_JOBS, owner, repo, runId));
    }

    /**
     * Get workflow run usage ({@code GET /repos/{owner}/{repo}/actions/runs/{run_id}/timing}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubWorkflowRunUsage> getWorkflowRunUsage(final String owner, final String repo, final long runId)
            throws IOException {
        requireFlavor("actions/get-workflow-run-usage", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_WORKFLOW_RUN_USAGE, owner, repo, runId), GitHubWorkflowRunUsage.class);
    }

    /**
     * List workflow runs ({@code GET /repos/{owner}/{repo}/actions/workflows/{workflow_id}/runs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param workflowId the workflow id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code workflowId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubWorkflowRun> listWorkflowRuns(
            final String owner, final String repo, final String workflowId) throws IOException {
        return listWorkflowRuns(
                owner, repo, workflowId, GitHubListWorkflowRunsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List workflow runs ({@code GET /repos/{owner}/{repo}/actions/workflows/{workflow_id}/runs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param workflowId the workflow id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code workflowId} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubWorkflowRun> listWorkflowRuns(
            final String owner, final String repo, final String workflowId, final GitHubPageRequest request)
            throws IOException {
        return listWorkflowRuns(owner, repo, workflowId, GitHubListWorkflowRunsFilter.empty(), request);
    }

    /**
     * List workflow runs ({@code GET /repos/{owner}/{repo}/actions/workflows/{workflow_id}/runs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param workflowId the workflow id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code workflowId} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubWorkflowRun> listWorkflowRuns(
            final String owner, final String repo, final String workflowId, final GitHubListWorkflowRunsFilter filter)
            throws IOException {
        return listWorkflowRuns(owner, repo, workflowId, filter, GitHubPageRequest.byPage());
    }

    /**
     * List workflow runs ({@code GET /repos/{owner}/{repo}/actions/workflows/{workflow_id}/runs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param workflowId the workflow id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code workflowId} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubWorkflowRun> listWorkflowRuns(
            final String owner,
            final String repo,
            final String workflowId,
            final GitHubListWorkflowRunsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(workflowId, "workflowId");
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, "request");
        return list(
                LIST_WORKFLOW_RUNS, filter.toQueryParameters(), request, WORKFLOW_RUNS_SPEC, owner, repo, workflowId);
    }
}
