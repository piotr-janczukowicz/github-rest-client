package io.github.piotr_janczukowicz.github.api.deployments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.pagination.GitHubListSpec;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKindValidators;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;

public final class GitHubDeploymentsEnvironmentsApi extends GitHubResourceApi {
    private static final String PARAM_ENVIRONMENTNAME = "environmentName";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate GET_ALL_ENVIRONMENTS = PathTemplate.of("/repos/{owner}/{repo}/environments");
    private static final PathTemplate GET_ENVIRONMENT =
            PathTemplate.of("/repos/{owner}/{repo}/environments/{environment_name}");
    private static final GitHubListSpec<GitHubEnvironment> ENVIRONMENTS_PAGE_SPEC = GitHubListSpec.wrapped(
            GitHubPageRequestKindValidators.PAGE,
            GitHubEnvironmentsPage.class,
            GitHubEnvironmentsPage::environments,
            GitHubEnvironmentsPage::totalCount);

    public GitHubDeploymentsEnvironmentsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get all environments ({@code GET /repos/{owner}/{repo}/environments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubEnvironment> getAllEnvironments(final String owner, final String repo) throws IOException {
        return getAllEnvironments(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * Get all environments ({@code GET /repos/{owner}/{repo}/environments}).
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
    public GitHubPage<GitHubEnvironment> getAllEnvironments(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, "request");
        return pageList(GET_ALL_ENVIRONMENTS, Map.of(), request, ENVIRONMENTS_PAGE_SPEC, owner, repo);
    }

    /**
     * Get environment ({@code GET /repos/{owner}/{repo}/environments/{environment_name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param environmentName the environment_name
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code environmentName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubEnvironment> getEnvironment(
            final String owner, final String repo, final String environmentName) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(environmentName, PARAM_ENVIRONMENTNAME);
        return caller.find(get(GET_ENVIRONMENT, owner, repo, environmentName), GitHubEnvironment.class);
    }

    /**
     * Create or update environment ({@code PUT /repos/{owner}/{repo}/environments/{environment_name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param environmentName the environment_name
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code environmentName} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubEnvironment createOrUpdateEnvironment(
            final String owner,
            final String repo,
            final String environmentName,
            final GitHubCreateOrUpdateEnvironmentPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(environmentName, PARAM_ENVIRONMENTNAME);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(GET_ENVIRONMENT, owner, repo, environmentName), payload), GitHubEnvironment.class);
    }

    /**
     * Create or update environment ({@code PUT /repos/{owner}/{repo}/environments/{environment_name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param environmentName the environment_name
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code environmentName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubEnvironment createOrUpdateEnvironment(
            final String owner, final String repo, final String environmentName) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(environmentName, PARAM_ENVIRONMENTNAME);
        return caller.fetch(put(GET_ENVIRONMENT, owner, repo, environmentName), GitHubEnvironment.class);
    }

    /**
     * Delete an environment ({@code DELETE /repos/{owner}/{repo}/environments/{environment_name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param environmentName the environment_name
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code environmentName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteAnEnvironment(final String owner, final String repo, final String environmentName)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(environmentName, PARAM_ENVIRONMENTNAME);
        caller.send(delete(GET_ENVIRONMENT, owner, repo, environmentName));
    }
}
