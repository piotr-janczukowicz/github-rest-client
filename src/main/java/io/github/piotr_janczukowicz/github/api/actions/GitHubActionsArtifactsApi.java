package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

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
import java.util.Optional;
import java.util.Set;

public final class GitHubActionsArtifactsApi extends GitHubResourceApi {
    private static final String PARAM_ARCHIVEFORMAT = "archiveFormat";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_ARTIFACTS_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/actions/artifacts");
    private static final PathTemplate GET_ARTIFACT =
            PathTemplate.of("/repos/{owner}/{repo}/actions/artifacts/{artifact_id}");
    private static final PathTemplate DOWNLOAD_ARTIFACT =
            PathTemplate.of("/repos/{owner}/{repo}/actions/artifacts/{artifact_id}/{archive_format}");
    private static final PathTemplate LIST_WORKFLOW_RUN_ARTIFACTS =
            PathTemplate.of("/repos/{owner}/{repo}/actions/runs/{run_id}/artifacts");
    private static final GitHubListSpec<GitHubArtifact> ARTIFACTS_SPEC = GitHubListSpec.wrapped(
            Set.of(GitHubPageRequestKind.PAGE),
            GitHubArtifacts.class,
            GitHubArtifacts::artifacts,
            GitHubArtifacts::totalCount);

    public GitHubActionsArtifactsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List artifacts for repo ({@code GET /repos/{owner}/{repo}/actions/artifacts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubArtifact> listArtifactsForRepo(final String owner, final String repo) throws IOException {
        return listArtifactsForRepo(owner, repo, GitHubListArtifactsForRepoFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List artifacts for repo ({@code GET /repos/{owner}/{repo}/actions/artifacts}).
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
    public GitHubPage<GitHubArtifact> listArtifactsForRepo(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listArtifactsForRepo(owner, repo, GitHubListArtifactsForRepoFilter.empty(), request);
    }

    /**
     * List artifacts for repo ({@code GET /repos/{owner}/{repo}/actions/artifacts}).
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
    public GitHubPage<GitHubArtifact> listArtifactsForRepo(
            final String owner, final String repo, final GitHubListArtifactsForRepoFilter filter) throws IOException {
        return listArtifactsForRepo(owner, repo, filter, GitHubPageRequest.byPage());
    }

    /**
     * List artifacts for repo ({@code GET /repos/{owner}/{repo}/actions/artifacts}).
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
    public GitHubPage<GitHubArtifact> listArtifactsForRepo(
            final String owner,
            final String repo,
            final GitHubListArtifactsForRepoFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(LIST_ARTIFACTS_FOR_REPO, filter.toQueryParameters(), request, ARTIFACTS_SPEC, owner, repo);
    }

    /**
     * Get artifact ({@code GET /repos/{owner}/{repo}/actions/artifacts/{artifact_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param artifactId the artifact id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubArtifact> getArtifact(final String owner, final String repo, final long artifactId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_ARTIFACT, owner, repo, artifactId), GitHubArtifact.class);
    }

    /**
     * Delete artifact ({@code DELETE /repos/{owner}/{repo}/actions/artifacts/{artifact_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param artifactId the artifact id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteArtifact(final String owner, final String repo, final long artifactId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(GET_ARTIFACT, owner, repo, artifactId));
    }

    /**
     * Download artifact ({@code GET /repos/{owner}/{repo}/actions/artifacts/{artifact_id}/{archive_format}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param artifactId the artifact id
     * @param archiveFormat the archive format
     * @return the location GitHub redirects to
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code archiveFormat} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public URI downloadArtifact(
            final String owner,
            final String repo,
            final long artifactId,
            final GitHubDownloadArtifactArchiveFormat archiveFormat)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(archiveFormat, PARAM_ARCHIVEFORMAT);
        return caller.location(get(DOWNLOAD_ARTIFACT, owner, repo, artifactId, archiveFormat.value()));
    }

    /**
     * Download artifact ({@code GET /repos/{owner}/{repo}/actions/artifacts/{artifact_id}/{archive_format}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param artifactId the artifact id
     * @param archiveFormat the archive format
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code archiveFormat} or {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public long downloadArtifact(
            final String owner,
            final String repo,
            final long artifactId,
            final GitHubDownloadArtifactArchiveFormat archiveFormat,
            final OutputStream out)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(archiveFormat, PARAM_ARCHIVEFORMAT);
        requireNonNull(out, "out");
        return caller.download(
                get(DOWNLOAD_ARTIFACT, owner, repo, artifactId, archiveFormat.value())
                        .withHeader("Accept", "*/*"),
                out);
    }

    /**
     * Download artifact ({@code GET /repos/{owner}/{repo}/actions/artifacts/{artifact_id}/{archive_format}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param artifactId the artifact id
     * @param archiveFormat the archive format
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code archiveFormat} or {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Path downloadArtifact(
            final String owner,
            final String repo,
            final long artifactId,
            final GitHubDownloadArtifactArchiveFormat archiveFormat,
            final Path target)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(archiveFormat, PARAM_ARCHIVEFORMAT);
        requireNonNull(target, "target");
        return caller.download(
                get(DOWNLOAD_ARTIFACT, owner, repo, artifactId, archiveFormat.value())
                        .withHeader("Accept", "*/*"),
                target);
    }

    /**
     * List workflow run artifacts ({@code GET /repos/{owner}/{repo}/actions/runs/{run_id}/artifacts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubArtifact> listWorkflowRunArtifacts(final String owner, final String repo, final long runId)
            throws IOException {
        return listWorkflowRunArtifacts(
                owner, repo, runId, GitHubListWorkflowRunArtifactsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List workflow run artifacts ({@code GET /repos/{owner}/{repo}/actions/runs/{run_id}/artifacts}).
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
    public GitHubPage<GitHubArtifact> listWorkflowRunArtifacts(
            final String owner, final String repo, final long runId, final GitHubPageRequest request)
            throws IOException {
        return listWorkflowRunArtifacts(owner, repo, runId, GitHubListWorkflowRunArtifactsFilter.empty(), request);
    }

    /**
     * List workflow run artifacts ({@code GET /repos/{owner}/{repo}/actions/runs/{run_id}/artifacts}).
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
    public GitHubPage<GitHubArtifact> listWorkflowRunArtifacts(
            final String owner, final String repo, final long runId, final GitHubListWorkflowRunArtifactsFilter filter)
            throws IOException {
        return listWorkflowRunArtifacts(owner, repo, runId, filter, GitHubPageRequest.byPage());
    }

    /**
     * List workflow run artifacts ({@code GET /repos/{owner}/{repo}/actions/runs/{run_id}/artifacts}).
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
    public GitHubPage<GitHubArtifact> listWorkflowRunArtifacts(
            final String owner,
            final String repo,
            final long runId,
            final GitHubListWorkflowRunArtifactsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(
                LIST_WORKFLOW_RUN_ARTIFACTS, filter.toQueryParameters(), request, ARTIFACTS_SPEC, owner, repo, runId);
    }
}
