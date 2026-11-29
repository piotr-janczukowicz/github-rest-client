package io.github.piotr_janczukowicz.github.api.deployments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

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
import java.util.Optional;

public final class GitHubDeploymentsStatusesApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_DEPLOYMENT_STATUSES =
            PathTemplate.of("/repos/{owner}/{repo}/deployments/{deployment_id}/statuses");
    private static final PathTemplate GET_DEPLOYMENT_STATUS =
            PathTemplate.of("/repos/{owner}/{repo}/deployments/{deployment_id}/statuses/{status_id}");
    private static final JsonType<List<GitHubDeploymentStatus>> DEPLOYMENT_STATUS_LIST_TYPE =
            JsonTypes.listOf(GitHubDeploymentStatus.class);
    private static final GitHubListSpec<GitHubDeploymentStatus> DEPLOYMENT_STATUS_SPEC =
            GitHubListSpec.pages(DEPLOYMENT_STATUS_LIST_TYPE);

    public GitHubDeploymentsStatusesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List deployment statuses ({@code GET /repos/{owner}/{repo}/deployments/{deployment_id}/statuses}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param deploymentId the deployment_id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubDeploymentStatus> listDeploymentStatuses(
            final String owner, final String repo, final long deploymentId) throws IOException {
        return listDeploymentStatuses(owner, repo, deploymentId, GitHubPageRequest.byPage());
    }

    /**
     * List deployment statuses ({@code GET /repos/{owner}/{repo}/deployments/{deployment_id}/statuses}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param deploymentId the deployment_id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubDeploymentStatus> listDeploymentStatuses(
            final String owner, final String repo, final long deploymentId, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, "request");
        return pageList(LIST_DEPLOYMENT_STATUSES, Map.of(), request, DEPLOYMENT_STATUS_SPEC, owner, repo, deploymentId);
    }

    /**
     * Create deployment status ({@code POST /repos/{owner}/{repo}/deployments/{deployment_id}/statuses}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param deploymentId the deployment_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubDeploymentStatus createDeploymentStatus(
            final String owner,
            final String repo,
            final long deploymentId,
            final GitHubCreateDeploymentStatusPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(LIST_DEPLOYMENT_STATUSES, owner, repo, deploymentId), payload),
                GitHubDeploymentStatus.class);
    }

    /**
     * Get deployment status ({@code GET /repos/{owner}/{repo}/deployments/{deployment_id}/statuses/{status_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param deploymentId the deployment_id
     * @param statusId the status_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubDeploymentStatus> getDeploymentStatus(
            final String owner, final String repo, final long deploymentId, final long statusId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(
                get(GET_DEPLOYMENT_STATUS, owner, repo, deploymentId, statusId), GitHubDeploymentStatus.class);
    }
}
