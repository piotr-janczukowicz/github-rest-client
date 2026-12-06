package io.github.piotr_janczukowicz.github.api.agents;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubActionsVariable;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationActionsVariable;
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

public final class GitHubAgentsVariablesApi extends GitHubResourceApi {
    private static final String PARAM_NAME = "name";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate LIST_ORG_VARIABLES = PathTemplate.of("/orgs/{org}/agents/variables");
    private static final PathTemplate GET_ORG_VARIABLE = PathTemplate.of("/orgs/{org}/agents/variables/{name}");
    private static final PathTemplate LIST_SELECTED_REPOS_FOR_ORG_VARIABLE =
            PathTemplate.of("/orgs/{org}/agents/variables/{name}/repositories");
    private static final PathTemplate ADD_SELECTED_REPO_TO_ORG_VARIABLE =
            PathTemplate.of("/orgs/{org}/agents/variables/{name}/repositories/{repository_id}");
    private static final PathTemplate LIST_REPO_ORGANIZATION_VARIABLES =
            PathTemplate.of("/repos/{owner}/{repo}/agents/organization-variables");
    private static final PathTemplate LIST_REPO_VARIABLES = PathTemplate.of("/repos/{owner}/{repo}/agents/variables");
    private static final PathTemplate GET_REPO_VARIABLE =
            PathTemplate.of("/repos/{owner}/{repo}/agents/variables/{name}");
    private static final GitHubListSpec<GitHubOrganizationActionsVariable> ORG_ACTIONS_VARIABLES_PAGE_MAX_30_SPEC =
            GitHubListSpec.wrapped(
                            Set.of(GitHubPageRequestKind.PAGE),
                            GitHubOrgActionsVariablesPage.class,
                            GitHubOrgActionsVariablesPage::variables,
                            GitHubOrgActionsVariablesPage::totalCount)
                    .withMaxPerPage(30);
    private static final GitHubListSpec<GitHubMinimalRepository> ORG_VARIABLE_SELECTED_REPOSITORIES_PAGE_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubOrgVariableSelectedRepositoriesPage.class,
                    GitHubOrgVariableSelectedRepositoriesPage::repositories,
                    GitHubOrgVariableSelectedRepositoriesPage::totalCount);
    private static final GitHubListSpec<GitHubActionsVariable> REPO_ORGANIZATION_VARIABLES_PAGE_MAX_30_SPEC =
            GitHubListSpec.wrapped(
                            Set.of(GitHubPageRequestKind.PAGE),
                            GitHubRepoOrganizationVariablesPage.class,
                            GitHubRepoOrganizationVariablesPage::variables,
                            GitHubRepoOrganizationVariablesPage::totalCount)
                    .withMaxPerPage(30);
    private static final GitHubListSpec<GitHubActionsVariable> ACTIONS_VARIABLES_PAGE_MAX_30_SPEC =
            GitHubListSpec.wrapped(
                            Set.of(GitHubPageRequestKind.PAGE),
                            GitHubActionsVariablesPage.class,
                            GitHubActionsVariablesPage::variables,
                            GitHubActionsVariablesPage::totalCount)
                    .withMaxPerPage(30);

    public GitHubAgentsVariablesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List org variables ({@code GET /orgs/{org}/agents/variables}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubOrganizationActionsVariable> listOrgVariables(final String org) throws IOException {
        return listOrgVariables(org, GitHubPageRequest.byPage());
    }

    /**
     * List org variables ({@code GET /orgs/{org}/agents/variables}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubOrganizationActionsVariable> listOrgVariables(
            final String org, final GitHubPageRequest request) throws IOException {
        requireFlavor("agents/list-org-variables", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_ORG_VARIABLES, Map.of(), request, ORG_ACTIONS_VARIABLES_PAGE_MAX_30_SPEC, org);
    }

    /**
     * Create org variable ({@code POST /orgs/{org}/agents/variables}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void createOrgVariable(final String org, final GitHubCreateOrgVariablePayload payload) throws IOException {
        requireFlavor("agents/create-org-variable", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(post(LIST_ORG_VARIABLES, org), payload));
    }

    /**
     * Get org variable ({@code GET /orgs/{org}/agents/variables/{name}}).
     *
     * @param org the org
     * @param name the name
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubOrganizationActionsVariable> getOrgVariable(final String org, final String name)
            throws IOException {
        requireFlavor("agents/get-org-variable", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(name, PARAM_NAME);
        return caller.find(get(GET_ORG_VARIABLE, org, name), GitHubOrganizationActionsVariable.class);
    }

    /**
     * Update org variable ({@code PATCH /orgs/{org}/agents/variables/{name}}).
     *
     * @param org the org
     * @param name the name
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} or {@code name} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void updateOrgVariable(final String org, final String name, final GitHubUpdateOrgVariablePayload payload)
            throws IOException {
        requireFlavor("agents/update-org-variable", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(name, PARAM_NAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(patch(GET_ORG_VARIABLE, org, name), payload));
    }

    /**
     * Delete org variable ({@code DELETE /orgs/{org}/agents/variables/{name}}).
     *
     * @param org the org
     * @param name the name
     * @throws IllegalArgumentException if {@code org} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteOrgVariable(final String org, final String name) throws IOException {
        requireFlavor("agents/delete-org-variable", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(name, PARAM_NAME);
        caller.send(delete(GET_ORG_VARIABLE, org, name));
    }

    /**
     * List selected repos for org variable ({@code GET /orgs/{org}/agents/variables/{name}/repositories}).
     *
     * @param org the org
     * @param name the name
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubMinimalRepository> listSelectedReposForOrgVariable(final String org, final String name)
            throws IOException {
        return listSelectedReposForOrgVariable(org, name, GitHubPageRequest.byPage());
    }

    /**
     * List selected repos for org variable ({@code GET /orgs/{org}/agents/variables/{name}/repositories}).
     *
     * @param org the org
     * @param name the name
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code name} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubMinimalRepository> listSelectedReposForOrgVariable(
            final String org, final String name, final GitHubPageRequest request) throws IOException {
        requireFlavor("agents/list-selected-repos-for-org-variable", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(name, PARAM_NAME);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_SELECTED_REPOS_FOR_ORG_VARIABLE,
                Map.of(),
                request,
                ORG_VARIABLE_SELECTED_REPOSITORIES_PAGE_SPEC,
                org,
                name);
    }

    /**
     * Set selected repos for org variable ({@code PUT /orgs/{org}/agents/variables/{name}/repositories}).
     *
     * @param org the org
     * @param name the name
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} or {@code name} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void setSelectedReposForOrgVariable(
            final String org, final String name, final GitHubSetSelectedReposForOrgVariablePayload payload)
            throws IOException {
        requireFlavor("agents/set-selected-repos-for-org-variable", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(name, PARAM_NAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(LIST_SELECTED_REPOS_FOR_ORG_VARIABLE, org, name), payload));
    }

    /**
     * Add selected repo to org variable ({@code PUT /orgs/{org}/agents/variables/{name}/repositories/{repository_id}}).
     *
     * @param org the org
     * @param name the name
     * @param repositoryId the repository id
     * @throws IllegalArgumentException if {@code org} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void addSelectedRepoToOrgVariable(final String org, final String name, final long repositoryId)
            throws IOException {
        requireFlavor("agents/add-selected-repo-to-org-variable", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(name, PARAM_NAME);
        caller.send(put(ADD_SELECTED_REPO_TO_ORG_VARIABLE, org, name, repositoryId));
    }

    /**
     * Remove selected repo from org variable ({@code DELETE
     * /orgs/{org}/agents/variables/{name}/repositories/{repository_id}}).
     *
     * @param org the org
     * @param name the name
     * @param repositoryId the repository id
     * @throws IllegalArgumentException if {@code org} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void removeSelectedRepoFromOrgVariable(final String org, final String name, final long repositoryId)
            throws IOException {
        requireFlavor("agents/remove-selected-repo-from-org-variable", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(name, PARAM_NAME);
        caller.send(delete(ADD_SELECTED_REPO_TO_ORG_VARIABLE, org, name, repositoryId));
    }

    /**
     * List repo organization variables ({@code GET /repos/{owner}/{repo}/agents/organization-variables}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubActionsVariable> listRepoOrganizationVariables(final String owner, final String repo)
            throws IOException {
        return listRepoOrganizationVariables(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List repo organization variables ({@code GET /repos/{owner}/{repo}/agents/organization-variables}).
     *
     * @param owner the owner
     * @param repo the repo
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
    public GitHubPage<GitHubActionsVariable> listRepoOrganizationVariables(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireFlavor("agents/list-repo-organization-variables", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_REPO_ORGANIZATION_VARIABLES,
                Map.of(),
                request,
                REPO_ORGANIZATION_VARIABLES_PAGE_MAX_30_SPEC,
                owner,
                repo);
    }

    /**
     * List repo variables ({@code GET /repos/{owner}/{repo}/agents/variables}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubActionsVariable> listRepoVariables(final String owner, final String repo)
            throws IOException {
        return listRepoVariables(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List repo variables ({@code GET /repos/{owner}/{repo}/agents/variables}).
     *
     * @param owner the owner
     * @param repo the repo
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
    public GitHubPage<GitHubActionsVariable> listRepoVariables(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireFlavor("agents/list-repo-variables", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_REPO_VARIABLES, Map.of(), request, ACTIONS_VARIABLES_PAGE_MAX_30_SPEC, owner, repo);
    }

    /**
     * Create repo variable ({@code POST /repos/{owner}/{repo}/agents/variables}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void createRepoVariable(final String owner, final String repo, final GitHubCreateRepoVariablePayload payload)
            throws IOException {
        requireFlavor("agents/create-repo-variable", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(post(LIST_REPO_VARIABLES, owner, repo), payload));
    }

    /**
     * Get repo variable ({@code GET /repos/{owner}/{repo}/agents/variables/{name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param name the name
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubActionsVariable> getRepoVariable(final String owner, final String repo, final String name)
            throws IOException {
        requireFlavor("agents/get-repo-variable", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(name, PARAM_NAME);
        return caller.find(get(GET_REPO_VARIABLE, owner, repo, name), GitHubActionsVariable.class);
    }

    /**
     * Update repo variable ({@code PATCH /repos/{owner}/{repo}/agents/variables/{name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param name the name
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code name} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void updateRepoVariable(
            final String owner, final String repo, final String name, final GitHubUpdateRepoVariablePayload payload)
            throws IOException {
        requireFlavor("agents/update-repo-variable", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(name, PARAM_NAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(patch(GET_REPO_VARIABLE, owner, repo, name), payload));
    }

    /**
     * Delete repo variable ({@code DELETE /repos/{owner}/{repo}/agents/variables/{name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param name the name
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteRepoVariable(final String owner, final String repo, final String name) throws IOException {
        requireFlavor("agents/delete-repo-variable", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(name, PARAM_NAME);
        caller.send(delete(GET_REPO_VARIABLE, owner, repo, name));
    }
}
