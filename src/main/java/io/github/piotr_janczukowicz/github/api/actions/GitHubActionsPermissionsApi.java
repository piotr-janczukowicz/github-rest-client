package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationSimple;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepository;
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
import java.util.Set;

public final class GitHubActionsPermissionsApi extends GitHubResourceApi {
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate GET_GITHUB_ACTIONS_PERMISSIONS_ORGANIZAT =
            PathTemplate.of("/orgs/{org}/actions/permissions");
    private static final PathTemplate GET_ARTIFACT_AND_LOG_RETENTION_SETTINGS =
            PathTemplate.of("/orgs/{org}/actions/permissions/artifact-and-log-retention");
    private static final PathTemplate GET_FORK_PR_CONTRIBUTOR_APPROVAL_PERMISS =
            PathTemplate.of("/orgs/{org}/actions/permissions/fork-pr-contributor-approval");
    private static final PathTemplate GET_PRIVATE_REPO_FORK_PR_WORKFLOWS_SETTI =
            PathTemplate.of("/orgs/{org}/actions/permissions/fork-pr-workflows-private-repos");
    private static final PathTemplate LIST_SELECTED_REPOSITORIES_ENABLED_GITHU =
            PathTemplate.of("/orgs/{org}/actions/permissions/repositories");
    private static final PathTemplate ENABLE_SELECTED_REPOSITORY_GITHUB_ACTION =
            PathTemplate.of("/orgs/{org}/actions/permissions/repositories/{repository_id}");
    private static final PathTemplate GET_ALLOWED_ACTIONS_ORGANIZATION =
            PathTemplate.of("/orgs/{org}/actions/permissions/selected-actions");
    private static final PathTemplate GET_SELF_HOSTED_RUNNERS_PERMISSIONS_ORGA =
            PathTemplate.of("/orgs/{org}/actions/permissions/self-hosted-runners");
    private static final PathTemplate LIST_SELECTED_REPOSITORIES_SELF_HOSTED_R =
            PathTemplate.of("/orgs/{org}/actions/permissions/self-hosted-runners/repositories");
    private static final PathTemplate ENABLE_SELECTED_REPOSITORY_SELF_HOSTED_R =
            PathTemplate.of("/orgs/{org}/actions/permissions/self-hosted-runners/repositories/{repository_id}");
    private static final PathTemplate GET_GITHUB_ACTIONS_DEFAULT_WORKFLOW_PERM =
            PathTemplate.of("/orgs/{org}/actions/permissions/workflow");
    private static final PathTemplate GET_GITHUB_ACTIONS_PERMISSIONS_REPOSITOR =
            PathTemplate.of("/repos/{owner}/{repo}/actions/permissions");
    private static final PathTemplate GET_WORKFLOW_ACCESS_TO_REPOSITORY =
            PathTemplate.of("/repos/{owner}/{repo}/actions/permissions/access");
    private static final PathTemplate GET_ARTIFACT_AND_LOG_RETENTION_SETTING_2 =
            PathTemplate.of("/repos/{owner}/{repo}/actions/permissions/artifact-and-log-retention");
    private static final PathTemplate GET_FORK_PR_CONTRIBUTOR_APPROVAL_PERMI_2 =
            PathTemplate.of("/repos/{owner}/{repo}/actions/permissions/fork-pr-contributor-approval");
    private static final PathTemplate GET_PRIVATE_REPO_FORK_PR_WORKFLOWS_SET_2 =
            PathTemplate.of("/repos/{owner}/{repo}/actions/permissions/fork-pr-workflows-private-repos");
    private static final PathTemplate GET_ALLOWED_ACTIONS_REPOSITORY =
            PathTemplate.of("/repos/{owner}/{repo}/actions/permissions/selected-actions");
    private static final PathTemplate GET_GITHUB_ACTIONS_DEFAULT_WORKFLOW_PE_2 =
            PathTemplate.of("/repos/{owner}/{repo}/actions/permissions/workflow");
    private static final PathTemplate GET_GITHUB_ACTIONS_PERMISSIONS_ENTERPRIS =
            PathTemplate.of("/enterprises/{enterprise}/actions/permissions");
    private static final PathTemplate GET_ARTIFACT_AND_LOG_RETENTION_SETTING_3 =
            PathTemplate.of("/enterprises/{enterprise}/actions/permissions/artifact-and-log-retention");
    private static final PathTemplate GET_FORK_PR_CONTRIBUTOR_APPROVAL_PERMI_3 =
            PathTemplate.of("/enterprises/{enterprise}/actions/permissions/fork-pr-contributor-approval");
    private static final PathTemplate GET_PRIVATE_REPO_FORK_PR_WORKFLOWS_SET_3 =
            PathTemplate.of("/enterprises/{enterprise}/actions/permissions/fork-pr-workflows-private-repos");
    private static final PathTemplate LIST_SELECTED_ORGANIZATIONS_ENABLED_GITH =
            PathTemplate.of("/enterprises/{enterprise}/actions/permissions/organizations");
    private static final PathTemplate ENABLE_SELECTED_ORGANIZATION_GITHUB_ACTI =
            PathTemplate.of("/enterprises/{enterprise}/actions/permissions/organizations/{org_id}");
    private static final PathTemplate GET_ALLOWED_ACTIONS_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/actions/permissions/selected-actions");
    private static final PathTemplate GET_SELF_HOSTED_RUNNERS_PERMISSIONS =
            PathTemplate.of("/enterprises/{enterprise}/actions/permissions/self-hosted-runners");
    private static final PathTemplate GET_GITHUB_ACTIONS_DEFAULT_WORKFLOW_PE_3 =
            PathTemplate.of("/enterprises/{enterprise}/actions/permissions/workflow");
    private static final GitHubListSpec<GitHubRepository> SELECTED_REPOSITORIES_ENABLED_ACTIONS_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubSelectedRepositoriesEnabledActions.class,
                    GitHubSelectedRepositoriesEnabledActions::repositories,
                    GitHubSelectedRepositoriesEnabledActions::totalCount);
    private static final GitHubListSpec<GitHubRepository> SELECTED_REPOSITORIES_SELF_HOSTED_RUNNERS_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubSelectedRepositoriesSelfHostedRunners.class,
                    GitHubSelectedRepositoriesSelfHostedRunners::repositories,
                    GitHubSelectedRepositoriesSelfHostedRunners::totalCount);
    private static final GitHubListSpec<GitHubOrganizationSimple> SELECTED_ORGANIZATIONS_ENABLED_ACTIONS_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubSelectedOrganizationsEnabledActions.class,
                    GitHubSelectedOrganizationsEnabledActions::organizations,
                    GitHubSelectedOrganizationsEnabledActions::totalCount);

    public GitHubActionsPermissionsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get github actions permissions organization ({@code GET /orgs/{org}/actions/permissions}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubActionsOrganizationPermissions getGithubActionsPermissionsOrganization(final String org)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(
                get(GET_GITHUB_ACTIONS_PERMISSIONS_ORGANIZAT, org), GitHubActionsOrganizationPermissions.class);
    }

    /**
     * Set github actions permissions organization ({@code PUT /orgs/{org}/actions/permissions}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setGithubActionsPermissionsOrganization(
            final String org, final GitHubSetGithubActionsPermissionsOrganizationPayload payload) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_GITHUB_ACTIONS_PERMISSIONS_ORGANIZAT, org), payload));
    }

    /**
     * Get artifact and log retention settings organization ({@code GET
     * /orgs/{org}/actions/permissions/artifact-and-log-retention}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubActionsArtifactAndLogRetentionResponse getArtifactAndLogRetentionSettingsOrganization(final String org)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(
                get(GET_ARTIFACT_AND_LOG_RETENTION_SETTINGS, org), GitHubActionsArtifactAndLogRetentionResponse.class);
    }

    /**
     * Set artifact and log retention settings organization ({@code PUT
     * /orgs/{org}/actions/permissions/artifact-and-log-retention}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setArtifactAndLogRetentionSettingsOrganization(
            final String org, final GitHubActionsArtifactAndLogRetention payload) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_ARTIFACT_AND_LOG_RETENTION_SETTINGS, org), payload));
    }

    /**
     * Get fork pr contributor approval permissions organization ({@code GET
     * /orgs/{org}/actions/permissions/fork-pr-contributor-approval}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubActionsForkPrContributorApproval getForkPrContributorApprovalPermissionsOrganization(final String org)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(
                get(GET_FORK_PR_CONTRIBUTOR_APPROVAL_PERMISS, org), GitHubActionsForkPrContributorApproval.class);
    }

    /**
     * Set fork pr contributor approval permissions organization ({@code PUT
     * /orgs/{org}/actions/permissions/fork-pr-contributor-approval}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setForkPrContributorApprovalPermissionsOrganization(
            final String org, final GitHubActionsForkPrContributorApproval payload) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_FORK_PR_CONTRIBUTOR_APPROVAL_PERMISS, org), payload));
    }

    /**
     * Get private repo fork pr workflows settings organization ({@code GET
     * /orgs/{org}/actions/permissions/fork-pr-workflows-private-repos}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubActionsForkPrWorkflowsPrivateRepos getPrivateRepoForkPrWorkflowsSettingsOrganization(final String org)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(
                get(GET_PRIVATE_REPO_FORK_PR_WORKFLOWS_SETTI, org), GitHubActionsForkPrWorkflowsPrivateRepos.class);
    }

    /**
     * Set private repo fork pr workflows settings organization ({@code PUT
     * /orgs/{org}/actions/permissions/fork-pr-workflows-private-repos}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setPrivateRepoForkPrWorkflowsSettingsOrganization(
            final String org, final GitHubActionsForkPrWorkflowsPrivateReposRequest payload) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_PRIVATE_REPO_FORK_PR_WORKFLOWS_SETTI, org), payload));
    }

    /**
     * List selected repositories enabled github actions organization ({@code GET
     * /orgs/{org}/actions/permissions/repositories}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepository> listSelectedRepositoriesEnabledGithubActionsOrganization(final String org)
            throws IOException {
        return listSelectedRepositoriesEnabledGithubActionsOrganization(org, GitHubPageRequest.byPage());
    }

    /**
     * List selected repositories enabled github actions organization ({@code GET
     * /orgs/{org}/actions/permissions/repositories}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepository> listSelectedRepositoriesEnabledGithubActionsOrganization(
            final String org, final GitHubPageRequest request) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_SELECTED_REPOSITORIES_ENABLED_GITHU,
                Map.of(),
                request,
                SELECTED_REPOSITORIES_ENABLED_ACTIONS_SPEC,
                org);
    }

    /**
     * Set selected repositories enabled github actions organization ({@code PUT
     * /orgs/{org}/actions/permissions/repositories}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setSelectedRepositoriesEnabledGithubActionsOrganization(
            final String org, final GitHubSetSelectedRepositoriesEnabledGithubActionsOrganizationPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(LIST_SELECTED_REPOSITORIES_ENABLED_GITHU, org), payload));
    }

    /**
     * Enable selected repository github actions organization ({@code PUT
     * /orgs/{org}/actions/permissions/repositories/{repository_id}}).
     *
     * @param org the org
     * @param repositoryId the repository id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void enableSelectedRepositoryGithubActionsOrganization(final String org, final long repositoryId)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        caller.send(put(ENABLE_SELECTED_REPOSITORY_GITHUB_ACTION, org, repositoryId));
    }

    /**
     * Disable selected repository github actions organization ({@code DELETE
     * /orgs/{org}/actions/permissions/repositories/{repository_id}}).
     *
     * @param org the org
     * @param repositoryId the repository id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void disableSelectedRepositoryGithubActionsOrganization(final String org, final long repositoryId)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(ENABLE_SELECTED_REPOSITORY_GITHUB_ACTION, org, repositoryId));
    }

    /**
     * Get allowed actions organization ({@code GET /orgs/{org}/actions/permissions/selected-actions}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubSelectedActions getAllowedActionsOrganization(final String org) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(GET_ALLOWED_ACTIONS_ORGANIZATION, org), GitHubSelectedActions.class);
    }

    /**
     * Set allowed actions organization ({@code PUT /orgs/{org}/actions/permissions/selected-actions}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setAllowedActionsOrganization(final String org, final GitHubSelectedActions payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_ALLOWED_ACTIONS_ORGANIZATION, org), payload));
    }

    /**
     * Set allowed actions organization ({@code PUT /orgs/{org}/actions/permissions/selected-actions}).
     *
     * @param org the org
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setAllowedActionsOrganization(final String org) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        caller.send(put(GET_ALLOWED_ACTIONS_ORGANIZATION, org));
    }

    /**
     * Get self hosted runners permissions organization ({@code GET
     * /orgs/{org}/actions/permissions/self-hosted-runners}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubSelfHostedRunnersSettings getSelfHostedRunnersPermissionsOrganization(final String org)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(GET_SELF_HOSTED_RUNNERS_PERMISSIONS_ORGA, org), GitHubSelfHostedRunnersSettings.class);
    }

    /**
     * Set self hosted runners permissions organization ({@code PUT
     * /orgs/{org}/actions/permissions/self-hosted-runners}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setSelfHostedRunnersPermissionsOrganization(
            final String org, final GitHubSetSelfHostedRunnersPermissionsOrganizationPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_SELF_HOSTED_RUNNERS_PERMISSIONS_ORGA, org), payload));
    }

    /**
     * List selected repositories self hosted runners organization ({@code GET
     * /orgs/{org}/actions/permissions/self-hosted-runners/repositories}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepository> listSelectedRepositoriesSelfHostedRunnersOrganization(final String org)
            throws IOException {
        return listSelectedRepositoriesSelfHostedRunnersOrganization(org, GitHubPageRequest.byPage());
    }

    /**
     * List selected repositories self hosted runners organization ({@code GET
     * /orgs/{org}/actions/permissions/self-hosted-runners/repositories}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepository> listSelectedRepositoriesSelfHostedRunnersOrganization(
            final String org, final GitHubPageRequest request) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_SELECTED_REPOSITORIES_SELF_HOSTED_R,
                Map.of(),
                request,
                SELECTED_REPOSITORIES_SELF_HOSTED_RUNNERS_SPEC,
                org);
    }

    /**
     * Set selected repositories self hosted runners organization ({@code PUT
     * /orgs/{org}/actions/permissions/self-hosted-runners/repositories}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setSelectedRepositoriesSelfHostedRunnersOrganization(
            final String org, final GitHubSetSelectedRepositoriesSelfHostedRunnersOrganizationPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(LIST_SELECTED_REPOSITORIES_SELF_HOSTED_R, org), payload));
    }

    /**
     * Enable selected repository self hosted runners organization ({@code PUT
     * /orgs/{org}/actions/permissions/self-hosted-runners/repositories/{repository_id}}).
     *
     * @param org the org
     * @param repositoryId the repository id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void enableSelectedRepositorySelfHostedRunnersOrganization(final String org, final long repositoryId)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        caller.send(put(ENABLE_SELECTED_REPOSITORY_SELF_HOSTED_R, org, repositoryId));
    }

    /**
     * Disable selected repository self hosted runners organization ({@code DELETE
     * /orgs/{org}/actions/permissions/self-hosted-runners/repositories/{repository_id}}).
     *
     * @param org the org
     * @param repositoryId the repository id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void disableSelectedRepositorySelfHostedRunnersOrganization(final String org, final long repositoryId)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(ENABLE_SELECTED_REPOSITORY_SELF_HOSTED_R, org, repositoryId));
    }

    /**
     * Get github actions default workflow permissions organization ({@code GET
     * /orgs/{org}/actions/permissions/workflow}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubActionsGetDefaultWorkflowPermissions getGithubActionsDefaultWorkflowPermissionsOrganization(
            final String org) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(
                get(GET_GITHUB_ACTIONS_DEFAULT_WORKFLOW_PERM, org), GitHubActionsGetDefaultWorkflowPermissions.class);
    }

    /**
     * Set github actions default workflow permissions organization ({@code PUT
     * /orgs/{org}/actions/permissions/workflow}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setGithubActionsDefaultWorkflowPermissionsOrganization(
            final String org, final GitHubActionsSetDefaultWorkflowPermissions payload) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_GITHUB_ACTIONS_DEFAULT_WORKFLOW_PERM, org), payload));
    }

    /**
     * Set github actions default workflow permissions organization ({@code PUT
     * /orgs/{org}/actions/permissions/workflow}).
     *
     * @param org the org
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setGithubActionsDefaultWorkflowPermissionsOrganization(final String org) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        caller.send(put(GET_GITHUB_ACTIONS_DEFAULT_WORKFLOW_PERM, org));
    }

    /**
     * Get github actions permissions repository ({@code GET /repos/{owner}/{repo}/actions/permissions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubActionsRepositoryPermissions getGithubActionsPermissionsRepository(
            final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(
                get(GET_GITHUB_ACTIONS_PERMISSIONS_REPOSITOR, owner, repo), GitHubActionsRepositoryPermissions.class);
    }

    /**
     * Set github actions permissions repository ({@code PUT /repos/{owner}/{repo}/actions/permissions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setGithubActionsPermissionsRepository(
            final String owner, final String repo, final GitHubSetGithubActionsPermissionsRepositoryPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_GITHUB_ACTIONS_PERMISSIONS_REPOSITOR, owner, repo), payload));
    }

    /**
     * Get workflow access to repository ({@code GET /repos/{owner}/{repo}/actions/permissions/access}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubActionsWorkflowAccessToRepository getWorkflowAccessToRepository(final String owner, final String repo)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(
                get(GET_WORKFLOW_ACCESS_TO_REPOSITORY, owner, repo), GitHubActionsWorkflowAccessToRepository.class);
    }

    /**
     * Set workflow access to repository ({@code PUT /repos/{owner}/{repo}/actions/permissions/access}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setWorkflowAccessToRepository(
            final String owner, final String repo, final GitHubActionsWorkflowAccessToRepository payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_WORKFLOW_ACCESS_TO_REPOSITORY, owner, repo), payload));
    }

    /**
     * Get artifact and log retention settings repository ({@code GET
     * /repos/{owner}/{repo}/actions/permissions/artifact-and-log-retention}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubActionsArtifactAndLogRetentionResponse getArtifactAndLogRetentionSettingsRepository(
            final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(
                get(GET_ARTIFACT_AND_LOG_RETENTION_SETTING_2, owner, repo),
                GitHubActionsArtifactAndLogRetentionResponse.class);
    }

    /**
     * Set artifact and log retention settings repository ({@code PUT
     * /repos/{owner}/{repo}/actions/permissions/artifact-and-log-retention}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setArtifactAndLogRetentionSettingsRepository(
            final String owner, final String repo, final GitHubActionsArtifactAndLogRetention payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_ARTIFACT_AND_LOG_RETENTION_SETTING_2, owner, repo), payload));
    }

    /**
     * Get fork pr contributor approval permissions repository ({@code GET
     * /repos/{owner}/{repo}/actions/permissions/fork-pr-contributor-approval}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubActionsForkPrContributorApproval getForkPrContributorApprovalPermissionsRepository(
            final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(
                get(GET_FORK_PR_CONTRIBUTOR_APPROVAL_PERMI_2, owner, repo),
                GitHubActionsForkPrContributorApproval.class);
    }

    /**
     * Set fork pr contributor approval permissions repository ({@code PUT
     * /repos/{owner}/{repo}/actions/permissions/fork-pr-contributor-approval}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setForkPrContributorApprovalPermissionsRepository(
            final String owner, final String repo, final GitHubActionsForkPrContributorApproval payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_FORK_PR_CONTRIBUTOR_APPROVAL_PERMI_2, owner, repo), payload));
    }

    /**
     * Get private repo fork pr workflows settings repository ({@code GET
     * /repos/{owner}/{repo}/actions/permissions/fork-pr-workflows-private-repos}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubActionsForkPrWorkflowsPrivateRepos getPrivateRepoForkPrWorkflowsSettingsRepository(
            final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(
                get(GET_PRIVATE_REPO_FORK_PR_WORKFLOWS_SET_2, owner, repo),
                GitHubActionsForkPrWorkflowsPrivateRepos.class);
    }

    /**
     * Set private repo fork pr workflows settings repository ({@code PUT
     * /repos/{owner}/{repo}/actions/permissions/fork-pr-workflows-private-repos}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setPrivateRepoForkPrWorkflowsSettingsRepository(
            final String owner, final String repo, final GitHubActionsForkPrWorkflowsPrivateReposRequest payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_PRIVATE_REPO_FORK_PR_WORKFLOWS_SET_2, owner, repo), payload));
    }

    /**
     * Get allowed actions repository ({@code GET /repos/{owner}/{repo}/actions/permissions/selected-actions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubSelectedActions getAllowedActionsRepository(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(get(GET_ALLOWED_ACTIONS_REPOSITORY, owner, repo), GitHubSelectedActions.class);
    }

    /**
     * Set allowed actions repository ({@code PUT /repos/{owner}/{repo}/actions/permissions/selected-actions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setAllowedActionsRepository(final String owner, final String repo, final GitHubSelectedActions payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_ALLOWED_ACTIONS_REPOSITORY, owner, repo), payload));
    }

    /**
     * Set allowed actions repository ({@code PUT /repos/{owner}/{repo}/actions/permissions/selected-actions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setAllowedActionsRepository(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(put(GET_ALLOWED_ACTIONS_REPOSITORY, owner, repo));
    }

    /**
     * Get github actions default workflow permissions repository ({@code GET
     * /repos/{owner}/{repo}/actions/permissions/workflow}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubActionsGetDefaultWorkflowPermissions getGithubActionsDefaultWorkflowPermissionsRepository(
            final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(
                get(GET_GITHUB_ACTIONS_DEFAULT_WORKFLOW_PE_2, owner, repo),
                GitHubActionsGetDefaultWorkflowPermissions.class);
    }

    /**
     * Set github actions default workflow permissions repository ({@code PUT
     * /repos/{owner}/{repo}/actions/permissions/workflow}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setGithubActionsDefaultWorkflowPermissionsRepository(
            final String owner, final String repo, final GitHubActionsSetDefaultWorkflowPermissions payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_GITHUB_ACTIONS_DEFAULT_WORKFLOW_PE_2, owner, repo), payload));
    }

    /**
     * Get github actions permissions enterprise ({@code GET /enterprises/{enterprise}/actions/permissions}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubActionsEnterprisePermissions getGithubActionsPermissionsEnterprise(final String enterprise)
            throws IOException {
        requireFlavor(
                "enterprise-admin/get-github-actions-permissions-enterprise", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(GET_GITHUB_ACTIONS_PERMISSIONS_ENTERPRIS, enterprise), GitHubActionsEnterprisePermissions.class);
    }

    /**
     * Set github actions permissions enterprise ({@code PUT /enterprises/{enterprise}/actions/permissions}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void setGithubActionsPermissionsEnterprise(
            final String enterprise, final GitHubSetGithubActionsPermissionsEnterprisePayload payload)
            throws IOException {
        requireFlavor(
                "enterprise-admin/set-github-actions-permissions-enterprise", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_GITHUB_ACTIONS_PERMISSIONS_ENTERPRIS, enterprise), payload));
    }

    /**
     * Get artifact and log retention settings ({@code GET
     * /enterprises/{enterprise}/actions/permissions/artifact-and-log-retention}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubActionsArtifactAndLogRetentionResponse getArtifactAndLogRetentionSettings(final String enterprise)
            throws IOException {
        requireFlavor("enterprise-admin/get-artifact-and-log-retention-settings", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(GET_ARTIFACT_AND_LOG_RETENTION_SETTING_3, enterprise),
                GitHubActionsArtifactAndLogRetentionResponse.class);
    }

    /**
     * Set artifact and log retention settings ({@code PUT
     * /enterprises/{enterprise}/actions/permissions/artifact-and-log-retention}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void setArtifactAndLogRetentionSettings(
            final String enterprise, final GitHubActionsArtifactAndLogRetention payload) throws IOException {
        requireFlavor("enterprise-admin/set-artifact-and-log-retention-settings", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_ARTIFACT_AND_LOG_RETENTION_SETTING_3, enterprise), payload));
    }

    /**
     * Get fork pr contributor approval permissions ({@code GET
     * /enterprises/{enterprise}/actions/permissions/fork-pr-contributor-approval}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubActionsForkPrContributorApproval getForkPrContributorApprovalPermissions(final String enterprise)
            throws IOException {
        requireFlavor(
                "enterprise-admin/get-fork-pr-contributor-approval-permissions", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(GET_FORK_PR_CONTRIBUTOR_APPROVAL_PERMI_3, enterprise),
                GitHubActionsForkPrContributorApproval.class);
    }

    /**
     * Set fork pr contributor approval permissions ({@code PUT
     * /enterprises/{enterprise}/actions/permissions/fork-pr-contributor-approval}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void setForkPrContributorApprovalPermissions(
            final String enterprise, final GitHubActionsForkPrContributorApproval payload) throws IOException {
        requireFlavor(
                "enterprise-admin/set-fork-pr-contributor-approval-permissions", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_FORK_PR_CONTRIBUTOR_APPROVAL_PERMI_3, enterprise), payload));
    }

    /**
     * Get private repo fork pr workflows settings ({@code GET
     * /enterprises/{enterprise}/actions/permissions/fork-pr-workflows-private-repos}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubActionsForkPrWorkflowsPrivateRepos getPrivateRepoForkPrWorkflowsSettings(final String enterprise)
            throws IOException {
        requireFlavor(
                "enterprise-admin/get-private-repo-fork-pr-workflows-settings", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(GET_PRIVATE_REPO_FORK_PR_WORKFLOWS_SET_3, enterprise),
                GitHubActionsForkPrWorkflowsPrivateRepos.class);
    }

    /**
     * Set private repo fork pr workflows settings ({@code PUT
     * /enterprises/{enterprise}/actions/permissions/fork-pr-workflows-private-repos}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void setPrivateRepoForkPrWorkflowsSettings(
            final String enterprise, final GitHubActionsForkPrWorkflowsPrivateReposRequest payload) throws IOException {
        requireFlavor(
                "enterprise-admin/set-private-repo-fork-pr-workflows-settings", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_PRIVATE_REPO_FORK_PR_WORKFLOWS_SET_3, enterprise), payload));
    }

    /**
     * List selected organizations enabled github actions enterprise ({@code GET
     * /enterprises/{enterprise}/actions/permissions/organizations}).
     *
     * @param enterprise the enterprise
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubOrganizationSimple> listSelectedOrganizationsEnabledGithubActionsEnterprise(
            final String enterprise) throws IOException {
        return listSelectedOrganizationsEnabledGithubActionsEnterprise(enterprise, GitHubPageRequest.byPage());
    }

    /**
     * List selected organizations enabled github actions enterprise ({@code GET
     * /enterprises/{enterprise}/actions/permissions/organizations}).
     *
     * @param enterprise the enterprise
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubOrganizationSimple> listSelectedOrganizationsEnabledGithubActionsEnterprise(
            final String enterprise, final GitHubPageRequest request) throws IOException {
        requireFlavor(
                "enterprise-admin/list-selected-organizations-enabled-github-actions-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_SELECTED_ORGANIZATIONS_ENABLED_GITH,
                Map.of(),
                request,
                SELECTED_ORGANIZATIONS_ENABLED_ACTIONS_SPEC,
                enterprise);
    }

    /**
     * Set selected organizations enabled github actions enterprise ({@code PUT
     * /enterprises/{enterprise}/actions/permissions/organizations}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void setSelectedOrganizationsEnabledGithubActionsEnterprise(
            final String enterprise, final GitHubSetSelectedOrganizationsEnabledGithubActionsEnterprisePayload payload)
            throws IOException {
        requireFlavor(
                "enterprise-admin/set-selected-organizations-enabled-github-actions-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(LIST_SELECTED_ORGANIZATIONS_ENABLED_GITH, enterprise), payload));
    }

    /**
     * Enable selected organization github actions enterprise ({@code PUT
     * /enterprises/{enterprise}/actions/permissions/organizations/{org_id}}).
     *
     * @param enterprise the enterprise
     * @param orgId the org id
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void enableSelectedOrganizationGithubActionsEnterprise(final String enterprise, final long orgId)
            throws IOException {
        requireFlavor(
                "enterprise-admin/enable-selected-organization-github-actions-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        caller.send(put(ENABLE_SELECTED_ORGANIZATION_GITHUB_ACTI, enterprise, orgId));
    }

    /**
     * Disable selected organization github actions enterprise ({@code DELETE
     * /enterprises/{enterprise}/actions/permissions/organizations/{org_id}}).
     *
     * @param enterprise the enterprise
     * @param orgId the org id
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void disableSelectedOrganizationGithubActionsEnterprise(final String enterprise, final long orgId)
            throws IOException {
        requireFlavor(
                "enterprise-admin/disable-selected-organization-github-actions-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        caller.send(delete(ENABLE_SELECTED_ORGANIZATION_GITHUB_ACTI, enterprise, orgId));
    }

    /**
     * Get allowed actions enterprise ({@code GET /enterprises/{enterprise}/actions/permissions/selected-actions}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubSelectedActions getAllowedActionsEnterprise(final String enterprise) throws IOException {
        requireFlavor("enterprise-admin/get-allowed-actions-enterprise", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(get(GET_ALLOWED_ACTIONS_ENTERPRISE, enterprise), GitHubSelectedActions.class);
    }

    /**
     * Set allowed actions enterprise ({@code PUT /enterprises/{enterprise}/actions/permissions/selected-actions}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void setAllowedActionsEnterprise(final String enterprise, final GitHubSelectedActions payload)
            throws IOException {
        requireFlavor("enterprise-admin/set-allowed-actions-enterprise", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_ALLOWED_ACTIONS_ENTERPRISE, enterprise), payload));
    }

    /**
     * Get self hosted runners permissions ({@code GET
     * /enterprises/{enterprise}/actions/permissions/self-hosted-runners}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubSelfHostedRunnersPermissionsForEnterprise getSelfHostedRunnersPermissions(final String enterprise)
            throws IOException {
        requireFlavor("enterprise-admin/get-self-hosted-runners-permissions", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(GET_SELF_HOSTED_RUNNERS_PERMISSIONS, enterprise),
                GitHubSelfHostedRunnersPermissionsForEnterprise.class);
    }

    /**
     * Set self hosted runners permissions ({@code PUT
     * /enterprises/{enterprise}/actions/permissions/self-hosted-runners}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void setSelfHostedRunnersPermissions(
            final String enterprise, final GitHubSetSelfHostedRunnersPermissionsEnterprisePayload payload)
            throws IOException {
        requireFlavor("enterprise-admin/set-self-hosted-runners-permissions", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_SELF_HOSTED_RUNNERS_PERMISSIONS, enterprise), payload));
    }

    /**
     * Get github actions default workflow permissions enterprise ({@code GET
     * /enterprises/{enterprise}/actions/permissions/workflow}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubActionsGetDefaultWorkflowPermissions getGithubActionsDefaultWorkflowPermissionsEnterprise(
            final String enterprise) throws IOException {
        requireFlavor(
                "actions/get-github-actions-default-workflow-permissions-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(GET_GITHUB_ACTIONS_DEFAULT_WORKFLOW_PE_3, enterprise),
                GitHubActionsGetDefaultWorkflowPermissions.class);
    }

    /**
     * Set github actions default workflow permissions enterprise ({@code PUT
     * /enterprises/{enterprise}/actions/permissions/workflow}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void setGithubActionsDefaultWorkflowPermissionsEnterprise(
            final String enterprise, final GitHubActionsSetDefaultWorkflowPermissions payload) throws IOException {
        requireFlavor(
                "actions/set-github-actions-default-workflow-permissions-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_GITHUB_ACTIONS_DEFAULT_WORKFLOW_PE_3, enterprise), payload));
    }
}
