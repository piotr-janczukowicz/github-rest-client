package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubActionsVariable;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationActionsVariable;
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

public final class GitHubActionsVariablesApi extends GitHubResourceApi {
    private static final String PARAM_ENVIRONMENTNAME = "environmentName";
    private static final String PARAM_NAME = "name";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate LIST_ORG_VARIABLES = PathTemplate.of("/orgs/{org}/actions/variables");
    private static final PathTemplate GET_ORG_VARIABLE = PathTemplate.of("/orgs/{org}/actions/variables/{name}");
    private static final PathTemplate LIST_SELECTED_REPOS_FOR_ORG_VARIABLE =
            PathTemplate.of("/orgs/{org}/actions/variables/{name}/repositories");
    private static final PathTemplate ADD_SELECTED_REPO_TO_ORG_VARIABLE =
            PathTemplate.of("/orgs/{org}/actions/variables/{name}/repositories/{repository_id}");
    private static final PathTemplate LIST_REPO_ORGANIZATION_VARIABLES =
            PathTemplate.of("/repos/{owner}/{repo}/actions/organization-variables");
    private static final PathTemplate LIST_REPO_VARIABLES = PathTemplate.of("/repos/{owner}/{repo}/actions/variables");
    private static final PathTemplate GET_REPO_VARIABLE =
            PathTemplate.of("/repos/{owner}/{repo}/actions/variables/{name}");
    private static final PathTemplate LIST_ENVIRONMENT_VARIABLES =
            PathTemplate.of("/repos/{owner}/{repo}/environments/{environment_name}/variables");
    private static final PathTemplate GET_ENVIRONMENT_VARIABLE =
            PathTemplate.of("/repos/{owner}/{repo}/environments/{environment_name}/variables/{name}");
    private static final GitHubListSpec<GitHubOrganizationActionsVariable> ORGANIZATION_ACTIONS_VARIABLES_MAX_30_SPEC =
            GitHubListSpec.wrapped(
                            GitHubPageRequestKindValidators.PAGE,
                            GitHubOrganizationActionsVariables.class,
                            GitHubOrganizationActionsVariables::variables,
                            GitHubOrganizationActionsVariables::totalCount)
                    .withMaxPerPage(30);
    private static final GitHubListSpec<GitHubMinimalRepository> SELECTED_REPOSITORIES_SPEC = GitHubListSpec.wrapped(
            GitHubPageRequestKindValidators.PAGE,
            GitHubSelectedRepositories.class,
            GitHubSelectedRepositories::repositories,
            GitHubSelectedRepositories::totalCount);
    private static final GitHubListSpec<GitHubActionsVariable> ACTIONS_VARIABLES_MAX_30_SPEC = GitHubListSpec.wrapped(
                    GitHubPageRequestKindValidators.PAGE,
                    GitHubActionsVariables.class,
                    GitHubActionsVariables::variables,
                    GitHubActionsVariables::totalCount)
            .withMaxPerPage(30);

    public GitHubActionsVariablesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List org variables ({@code GET /orgs/{org}/actions/variables}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrganizationActionsVariable> listOrgVariables(final String org) throws IOException {
        return listOrgVariables(org, GitHubPageRequest.byPage());
    }

    /**
     * List org variables ({@code GET /orgs/{org}/actions/variables}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrganizationActionsVariable> listOrgVariables(
            final String org, final GitHubPageRequest request) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_ORG_VARIABLES, Map.of(), request, ORGANIZATION_ACTIONS_VARIABLES_MAX_30_SPEC, org);
    }

    /**
     * Create org variable ({@code POST /orgs/{org}/actions/variables}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void createOrgVariable(final String org, final GitHubCreateOrgVariablePayload payload) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(post(LIST_ORG_VARIABLES, org), payload));
    }

    /**
     * Get org variable ({@code GET /orgs/{org}/actions/variables/{name}}).
     *
     * @param org the org
     * @param name the name
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubOrganizationActionsVariable> getOrgVariable(final String org, final String name)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(name, PARAM_NAME);
        return caller.find(get(GET_ORG_VARIABLE, org, name), GitHubOrganizationActionsVariable.class);
    }

    /**
     * Update org variable ({@code PATCH /orgs/{org}/actions/variables/{name}}).
     *
     * @param org the org
     * @param name the name
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} or {@code name} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void updateOrgVariable(final String org, final String name, final GitHubUpdateOrgVariablePayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(name, PARAM_NAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(patch(GET_ORG_VARIABLE, org, name), payload));
    }

    /**
     * Delete org variable ({@code DELETE /orgs/{org}/actions/variables/{name}}).
     *
     * @param org the org
     * @param name the name
     * @throws IllegalArgumentException if {@code org} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteOrgVariable(final String org, final String name) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(name, PARAM_NAME);
        caller.send(delete(GET_ORG_VARIABLE, org, name));
    }

    /**
     * List selected repos for org variable ({@code GET /orgs/{org}/actions/variables/{name}/repositories}).
     *
     * @param org the org
     * @param name the name
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listSelectedReposForOrgVariable(final String org, final String name)
            throws IOException {
        return listSelectedReposForOrgVariable(org, name, GitHubPageRequest.byPage());
    }

    /**
     * List selected repos for org variable ({@code GET /orgs/{org}/actions/variables/{name}/repositories}).
     *
     * @param org the org
     * @param name the name
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code name} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listSelectedReposForOrgVariable(
            final String org, final String name, final GitHubPageRequest request) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(name, PARAM_NAME);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_SELECTED_REPOS_FOR_ORG_VARIABLE, Map.of(), request, SELECTED_REPOSITORIES_SPEC, org, name);
    }

    /**
     * Set selected repos for org variable ({@code PUT /orgs/{org}/actions/variables/{name}/repositories}).
     *
     * @param org the org
     * @param name the name
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} or {@code name} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setSelectedReposForOrgVariable(
            final String org, final String name, final GitHubSetSelectedReposForOrgVariablePayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(name, PARAM_NAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(LIST_SELECTED_REPOS_FOR_ORG_VARIABLE, org, name), payload));
    }

    /**
     * Add selected repo to org variable ({@code PUT
     * /orgs/{org}/actions/variables/{name}/repositories/{repository_id}}).
     *
     * @param org the org
     * @param name the name
     * @param repositoryId the repository_id
     * @throws IllegalArgumentException if {@code org} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void addSelectedRepoToOrgVariable(final String org, final String name, final long repositoryId)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(name, PARAM_NAME);
        caller.send(put(ADD_SELECTED_REPO_TO_ORG_VARIABLE, org, name, repositoryId));
    }

    /**
     * Remove selected repo from org variable ({@code DELETE
     * /orgs/{org}/actions/variables/{name}/repositories/{repository_id}}).
     *
     * @param org the org
     * @param name the name
     * @param repositoryId the repository_id
     * @throws IllegalArgumentException if {@code org} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void removeSelectedRepoFromOrgVariable(final String org, final String name, final long repositoryId)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(name, PARAM_NAME);
        caller.send(delete(ADD_SELECTED_REPO_TO_ORG_VARIABLE, org, name, repositoryId));
    }

    /**
     * List repo organization variables ({@code GET /repos/{owner}/{repo}/actions/organization-variables}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubActionsVariable> listRepoOrganizationVariables(final String owner, final String repo)
            throws IOException {
        return listRepoOrganizationVariables(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List repo organization variables ({@code GET /repos/{owner}/{repo}/actions/organization-variables}).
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
    public GitHubPage<GitHubActionsVariable> listRepoOrganizationVariables(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(
                LIST_REPO_ORGANIZATION_VARIABLES, Map.of(), request, ACTIONS_VARIABLES_MAX_30_SPEC, owner, repo);
    }

    /**
     * List repo variables ({@code GET /repos/{owner}/{repo}/actions/variables}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubActionsVariable> listRepoVariables(final String owner, final String repo)
            throws IOException {
        return listRepoVariables(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List repo variables ({@code GET /repos/{owner}/{repo}/actions/variables}).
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
    public GitHubPage<GitHubActionsVariable> listRepoVariables(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_REPO_VARIABLES, Map.of(), request, ACTIONS_VARIABLES_MAX_30_SPEC, owner, repo);
    }

    /**
     * Create repo variable ({@code POST /repos/{owner}/{repo}/actions/variables}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void createRepoVariable(final String owner, final String repo, final GitHubCreateRepoVariablePayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(post(LIST_REPO_VARIABLES, owner, repo), payload));
    }

    /**
     * Get repo variable ({@code GET /repos/{owner}/{repo}/actions/variables/{name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param name the name
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubActionsVariable> getRepoVariable(final String owner, final String repo, final String name)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(name, PARAM_NAME);
        return caller.find(get(GET_REPO_VARIABLE, owner, repo, name), GitHubActionsVariable.class);
    }

    /**
     * Update repo variable ({@code PATCH /repos/{owner}/{repo}/actions/variables/{name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param name the name
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code name} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void updateRepoVariable(
            final String owner, final String repo, final String name, final GitHubUpdateRepoVariablePayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(name, PARAM_NAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(patch(GET_REPO_VARIABLE, owner, repo, name), payload));
    }

    /**
     * Delete repo variable ({@code DELETE /repos/{owner}/{repo}/actions/variables/{name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param name the name
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteRepoVariable(final String owner, final String repo, final String name) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(name, PARAM_NAME);
        caller.send(delete(GET_REPO_VARIABLE, owner, repo, name));
    }

    /**
     * List environment variables ({@code GET /repos/{owner}/{repo}/environments/{environment_name}/variables}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param environmentName the environment_name
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code environmentName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubActionsVariable> listEnvironmentVariables(
            final String owner, final String repo, final String environmentName) throws IOException {
        return listEnvironmentVariables(owner, repo, environmentName, GitHubPageRequest.byPage());
    }

    /**
     * List environment variables ({@code GET /repos/{owner}/{repo}/environments/{environment_name}/variables}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param environmentName the environment_name
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code environmentName} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubActionsVariable> listEnvironmentVariables(
            final String owner, final String repo, final String environmentName, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(environmentName, PARAM_ENVIRONMENTNAME);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(
                LIST_ENVIRONMENT_VARIABLES,
                Map.of(),
                request,
                ACTIONS_VARIABLES_MAX_30_SPEC,
                owner,
                repo,
                environmentName);
    }

    /**
     * Create environment variable ({@code POST /repos/{owner}/{repo}/environments/{environment_name}/variables}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param environmentName the environment_name
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code environmentName} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void createEnvironmentVariable(
            final String owner,
            final String repo,
            final String environmentName,
            final GitHubCreateEnvironmentVariablePayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(environmentName, PARAM_ENVIRONMENTNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(post(LIST_ENVIRONMENT_VARIABLES, owner, repo, environmentName), payload));
    }

    /**
     * Get environment variable ({@code GET /repos/{owner}/{repo}/environments/{environment_name}/variables/{name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param environmentName the environment_name
     * @param name the name
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo}, {@code environmentName} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubActionsVariable> getEnvironmentVariable(
            final String owner, final String repo, final String environmentName, final String name) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(environmentName, PARAM_ENVIRONMENTNAME);
        requireNotBlank(name, PARAM_NAME);
        return caller.find(
                get(GET_ENVIRONMENT_VARIABLE, owner, repo, environmentName, name), GitHubActionsVariable.class);
    }

    /**
     * Update environment variable ({@code PATCH
     * /repos/{owner}/{repo}/environments/{environment_name}/variables/{name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param environmentName the environment_name
     * @param name the name
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner}, {@code repo}, {@code environmentName} or {@code name} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void updateEnvironmentVariable(
            final String owner,
            final String repo,
            final String environmentName,
            final String name,
            final GitHubUpdateEnvironmentVariablePayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(environmentName, PARAM_ENVIRONMENTNAME);
        requireNotBlank(name, PARAM_NAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(patch(GET_ENVIRONMENT_VARIABLE, owner, repo, environmentName, name), payload));
    }

    /**
     * Delete environment variable ({@code DELETE
     * /repos/{owner}/{repo}/environments/{environment_name}/variables/{name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param environmentName the environment_name
     * @param name the name
     * @throws IllegalArgumentException if {@code owner}, {@code repo}, {@code environmentName} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteEnvironmentVariable(
            final String owner, final String repo, final String environmentName, final String name) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(environmentName, PARAM_ENVIRONMENTNAME);
        requireNotBlank(name, PARAM_NAME);
        caller.send(delete(GET_ENVIRONMENT_VARIABLE, owner, repo, environmentName, name));
    }
}
