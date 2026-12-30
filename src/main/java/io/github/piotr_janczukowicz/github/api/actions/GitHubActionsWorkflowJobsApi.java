package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKind;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URI;
import java.nio.file.Path;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public final class GitHubActionsWorkflowJobsApi extends GitHubResourceApi {
    private static final String GHES_VERSIONS_SINCE_3_23 = "3.23";
    private static final String ACCEPT_ANY = "*/*";
    private static final String PARAM_ACCEPT = "Accept";
    private static final String OPERATION_ACTIONS_DOWNLOAD_STEP_LOGS_FOR_WORKFLOW_RUN_JOB =
            "actions/download-step-logs-for-workflow-run-job";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate GET_JOB_FOR_WORKFLOW_RUN =
            PathTemplate.of("/repos/{owner}/{repo}/actions/jobs/{job_id}");
    private static final PathTemplate DOWNLOAD_JOB_LOGS_FOR_WORKFLOW_RUN =
            PathTemplate.of("/repos/{owner}/{repo}/actions/jobs/{job_id}/logs");
    private static final PathTemplate DOWNLOAD_STEP_LOGS_FOR_WORKFLOW_RUN_JOB =
            PathTemplate.of("/repos/{owner}/{repo}/actions/jobs/{job_id}/steps/{step_number}/logs");
    private static final PathTemplate LIST_JOBS_FOR_WORKFLOW_RUN_ATTEMPT =
            PathTemplate.of("/repos/{owner}/{repo}/actions/runs/{run_id}/attempts/{attempt_number}/jobs");
    private static final PathTemplate LIST_JOBS_FOR_WORKFLOW_RUN =
            PathTemplate.of("/repos/{owner}/{repo}/actions/runs/{run_id}/jobs");
    private static final GitHubListSpec<GitHubJob> JOBS_SPEC = GitHubListSpec.wrapped(
            Set.of(GitHubPageRequestKind.PAGE), GitHubJobs.class, GitHubJobs::jobs, GitHubJobs::totalCount);

    public GitHubActionsWorkflowJobsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get job for workflow run ({@code GET /repos/{owner}/{repo}/actions/jobs/{job_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param jobId the job id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubJob> getJobForWorkflowRun(final String owner, final String repo, final long jobId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_JOB_FOR_WORKFLOW_RUN, owner, repo, jobId), GitHubJob.class);
    }

    /**
     * Download job logs for workflow run ({@code GET /repos/{owner}/{repo}/actions/jobs/{job_id}/logs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param jobId the job id
     * @return the location GitHub redirects to
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public URI downloadJobLogsForWorkflowRun(final String owner, final String repo, final long jobId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.location(get(DOWNLOAD_JOB_LOGS_FOR_WORKFLOW_RUN, owner, repo, jobId));
    }

    /**
     * Download job logs for workflow run ({@code GET /repos/{owner}/{repo}/actions/jobs/{job_id}/logs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param jobId the job id
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public long downloadJobLogsForWorkflowRun(
            final String owner, final String repo, final long jobId, final OutputStream out) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(out, "out");
        return caller.download(
                get(DOWNLOAD_JOB_LOGS_FOR_WORKFLOW_RUN, owner, repo, jobId).withHeader(PARAM_ACCEPT, ACCEPT_ANY), out);
    }

    /**
     * Download job logs for workflow run ({@code GET /repos/{owner}/{repo}/actions/jobs/{job_id}/logs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param jobId the job id
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Path downloadJobLogsForWorkflowRun(
            final String owner, final String repo, final long jobId, final Path target) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(target, "target");
        return caller.download(
                get(DOWNLOAD_JOB_LOGS_FOR_WORKFLOW_RUN, owner, repo, jobId).withHeader(PARAM_ACCEPT, ACCEPT_ANY),
                target);
    }

    /**
     * Download step logs for workflow run job ({@code GET
     * /repos/{owner}/{repo}/actions/jobs/{job_id}/steps/{step_number}/logs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param jobId the job id
     * @param stepNumber the step number
     * @return the location GitHub redirects to
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public URI downloadStepLogsForWorkflowRunJob(
            final String owner, final String repo, final long jobId, final long stepNumber) throws IOException {
        requireGhesVersion(OPERATION_ACTIONS_DOWNLOAD_STEP_LOGS_FOR_WORKFLOW_RUN_JOB, GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.location(get(DOWNLOAD_STEP_LOGS_FOR_WORKFLOW_RUN_JOB, owner, repo, jobId, stepNumber));
    }

    /**
     * Download step logs for workflow run job ({@code GET
     * /repos/{owner}/{repo}/actions/jobs/{job_id}/steps/{step_number}/logs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param jobId the job id
     * @param stepNumber the step number
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public long downloadStepLogsForWorkflowRunJob(
            final String owner, final String repo, final long jobId, final long stepNumber, final OutputStream out)
            throws IOException {
        requireGhesVersion(OPERATION_ACTIONS_DOWNLOAD_STEP_LOGS_FOR_WORKFLOW_RUN_JOB, GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(out, "out");
        return caller.download(
                get(DOWNLOAD_STEP_LOGS_FOR_WORKFLOW_RUN_JOB, owner, repo, jobId, stepNumber)
                        .withHeader(PARAM_ACCEPT, ACCEPT_ANY),
                out);
    }

    /**
     * Download step logs for workflow run job ({@code GET
     * /repos/{owner}/{repo}/actions/jobs/{job_id}/steps/{step_number}/logs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param jobId the job id
     * @param stepNumber the step number
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public Path downloadStepLogsForWorkflowRunJob(
            final String owner, final String repo, final long jobId, final long stepNumber, final Path target)
            throws IOException {
        requireGhesVersion(OPERATION_ACTIONS_DOWNLOAD_STEP_LOGS_FOR_WORKFLOW_RUN_JOB, GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(target, "target");
        return caller.download(
                get(DOWNLOAD_STEP_LOGS_FOR_WORKFLOW_RUN_JOB, owner, repo, jobId, stepNumber)
                        .withHeader(PARAM_ACCEPT, ACCEPT_ANY),
                target);
    }

    /**
     * List jobs for workflow run attempt ({@code GET
     * /repos/{owner}/{repo}/actions/runs/{run_id}/attempts/{attempt_number}/jobs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @param attemptNumber the attempt number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubJob> listJobsForWorkflowRunAttempt(
            final String owner, final String repo, final long runId, final long attemptNumber) throws IOException {
        return listJobsForWorkflowRunAttempt(owner, repo, runId, attemptNumber, GitHubPageRequest.byPage());
    }

    /**
     * List jobs for workflow run attempt ({@code GET
     * /repos/{owner}/{repo}/actions/runs/{run_id}/attempts/{attempt_number}/jobs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @param attemptNumber the attempt number
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubJob> listJobsForWorkflowRunAttempt(
            final String owner,
            final String repo,
            final long runId,
            final long attemptNumber,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, "request");
        return list(
                LIST_JOBS_FOR_WORKFLOW_RUN_ATTEMPT, Map.of(), request, JOBS_SPEC, owner, repo, runId, attemptNumber);
    }

    /**
     * List jobs for workflow run ({@code GET /repos/{owner}/{repo}/actions/runs/{run_id}/jobs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubJob> listJobsForWorkflowRun(final String owner, final String repo, final long runId)
            throws IOException {
        return listJobsForWorkflowRun(
                owner, repo, runId, GitHubListJobsForWorkflowRunFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List jobs for workflow run ({@code GET /repos/{owner}/{repo}/actions/runs/{run_id}/jobs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubJob> listJobsForWorkflowRun(
            final String owner, final String repo, final long runId, final GitHubPageRequest request)
            throws IOException {
        return listJobsForWorkflowRun(owner, repo, runId, GitHubListJobsForWorkflowRunFilter.empty(), request);
    }

    /**
     * List jobs for workflow run ({@code GET /repos/{owner}/{repo}/actions/runs/{run_id}/jobs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubJob> listJobsForWorkflowRun(
            final String owner, final String repo, final long runId, final GitHubListJobsForWorkflowRunFilter filter)
            throws IOException {
        return listJobsForWorkflowRun(owner, repo, runId, filter, GitHubPageRequest.byPage());
    }

    /**
     * List jobs for workflow run ({@code GET /repos/{owner}/{repo}/actions/runs/{run_id}/jobs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubJob> listJobsForWorkflowRun(
            final String owner,
            final String repo,
            final long runId,
            final GitHubListJobsForWorkflowRunFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(LIST_JOBS_FOR_WORKFLOW_RUN, filter.toQueryParameters(), request, JOBS_SPEC, owner, repo, runId);
    }
}
