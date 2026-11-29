package io.github.piotr_janczukowicz.github.api.deployments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubDeployment;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.pagination.GitHubListSpec;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.http.HttpStatus;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class GitHubDeploymentApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_DEPLOYMENTS = PathTemplate.of("/repos/{owner}/{repo}/deployments");
    private static final PathTemplate GET_DEPLOYMENT =
            PathTemplate.of("/repos/{owner}/{repo}/deployments/{deployment_id}");
    private static final JsonType<List<GitHubDeployment>> DEPLOYMENT_LIST_TYPE =
            JsonTypes.listOf(GitHubDeployment.class);
    private static final GitHubListSpec<GitHubDeployment> DEPLOYMENT_SPEC = GitHubListSpec.pages(DEPLOYMENT_LIST_TYPE);

    public GitHubDeploymentApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List deployments ({@code GET /repos/{owner}/{repo}/deployments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubDeployment> listDeployments(final String owner, final String repo) throws IOException {
        return listDeployments(owner, repo, GitHubListDeploymentsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List deployments ({@code GET /repos/{owner}/{repo}/deployments}).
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
    public GitHubPage<GitHubDeployment> listDeployments(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listDeployments(owner, repo, GitHubListDeploymentsFilter.empty(), request);
    }

    /**
     * List deployments ({@code GET /repos/{owner}/{repo}/deployments}).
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
    public GitHubPage<GitHubDeployment> listDeployments(
            final String owner, final String repo, final GitHubListDeploymentsFilter filter) throws IOException {
        return listDeployments(owner, repo, filter, GitHubPageRequest.byPage());
    }

    /**
     * List deployments ({@code GET /repos/{owner}/{repo}/deployments}).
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
    public GitHubPage<GitHubDeployment> listDeployments(
            final String owner,
            final String repo,
            final GitHubListDeploymentsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return pageList(LIST_DEPLOYMENTS, filter.toQueryParameters(), request, DEPLOYMENT_SPEC, owner, repo);
    }

    /**
     * Create deployment ({@code POST /repos/{owner}/{repo}/deployments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @return the answer, one record per success status
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubCreateDeploymentResult createDeployment(
            final String owner, final String repo, final GitHubCreateDeploymentPayload payload) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.<GitHubCreateDeploymentResult>fetchByStatus(
                caller.json(post(LIST_DEPLOYMENTS, owner, repo), payload),
                answer -> new GitHubCreateDeploymentResult.Created(answer.as(GitHubDeployment.class)),
                Map.of(
                        HttpStatus.ACCEPTED,
                        answer -> new GitHubCreateDeploymentResult.Accepted(
                                answer.as(GitHubDeploymentMergedBranch.class))));
    }

    /**
     * Get deployment ({@code GET /repos/{owner}/{repo}/deployments/{deployment_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param deploymentId the deployment_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubDeployment> getDeployment(final String owner, final String repo, final long deploymentId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_DEPLOYMENT, owner, repo, deploymentId), GitHubDeployment.class);
    }

    /**
     * Delete deployment ({@code DELETE /repos/{owner}/{repo}/deployments/{deployment_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param deploymentId the deployment_id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteDeployment(final String owner, final String repo, final long deploymentId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(GET_DEPLOYMENT, owner, repo, deploymentId));
    }
}
