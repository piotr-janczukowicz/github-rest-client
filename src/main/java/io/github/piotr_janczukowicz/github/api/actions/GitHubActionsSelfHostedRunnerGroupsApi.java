package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationSimple;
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

public final class GitHubActionsSelfHostedRunnerGroupsApi extends GitHubResourceApi {
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate LIST_SELF_HOSTED_RUNNER_GROUPS_FOR_ORG =
            PathTemplate.of("/orgs/{org}/actions/runner-groups");
    private static final PathTemplate GET_SELF_HOSTED_RUNNER_GROUP_FOR_ORG =
            PathTemplate.of("/orgs/{org}/actions/runner-groups/{runner_group_id}");
    private static final PathTemplate LIST_GITHUB_HOSTED_RUNNERS_IN_GROUP_FOR =
            PathTemplate.of("/orgs/{org}/actions/runner-groups/{runner_group_id}/hosted-runners");
    private static final PathTemplate LIST_REPO_ACCESS_TO_SELF_HOSTED_RUNNER_G =
            PathTemplate.of("/orgs/{org}/actions/runner-groups/{runner_group_id}/repositories");
    private static final PathTemplate ADD_REPO_ACCESS_TO_SELF_HOSTED_RUNNER_GR =
            PathTemplate.of("/orgs/{org}/actions/runner-groups/{runner_group_id}/repositories/{repository_id}");
    private static final PathTemplate LIST_SELF_HOSTED_RUNNERS_IN_GROUP_FOR_OR =
            PathTemplate.of("/orgs/{org}/actions/runner-groups/{runner_group_id}/runners");
    private static final PathTemplate ADD_SELF_HOSTED_RUNNER_TO_GROUP_FOR_ORG =
            PathTemplate.of("/orgs/{org}/actions/runner-groups/{runner_group_id}/runners/{runner_id}");
    private static final PathTemplate LIST_SELF_HOSTED_RUNNER_GROUPS_FOR_ENTER =
            PathTemplate.of("/enterprises/{enterprise}/actions/runner-groups");
    private static final PathTemplate GET_SELF_HOSTED_RUNNER_GROUP_FOR_ENTERPR =
            PathTemplate.of("/enterprises/{enterprise}/actions/runner-groups/{runner_group_id}");
    private static final PathTemplate LIST_ORG_ACCESS_TO_SELF_HOSTED_RUNNER_GR =
            PathTemplate.of("/enterprises/{enterprise}/actions/runner-groups/{runner_group_id}/organizations");
    private static final PathTemplate ADD_ORG_ACCESS_TO_SELF_HOSTED_RUNNER_GRO =
            PathTemplate.of("/enterprises/{enterprise}/actions/runner-groups/{runner_group_id}/organizations/{org_id}");
    private static final PathTemplate LIST_SELF_HOSTED_RUNNERS_IN_GROUP_FOR_EN =
            PathTemplate.of("/enterprises/{enterprise}/actions/runner-groups/{runner_group_id}/runners");
    private static final PathTemplate ADD_SELF_HOSTED_RUNNER_TO_GROUP_FOR_ENTE =
            PathTemplate.of("/enterprises/{enterprise}/actions/runner-groups/{runner_group_id}/runners/{runner_id}");
    private static final GitHubListSpec<GitHubRunnerGroupsOrg> RUNNER_GROUPS_SPEC = GitHubListSpec.wrapped(
            Set.of(GitHubPageRequestKind.PAGE),
            GitHubRunnerGroups.class,
            GitHubRunnerGroups::runnerGroups,
            GitHubRunnerGroups::totalCount);
    private static final GitHubListSpec<GitHubActionsHostedRunner> RUNNER_GROUP_HOSTED_RUNNERS_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubRunnerGroupHostedRunners.class,
                    GitHubRunnerGroupHostedRunners::runners,
                    GitHubRunnerGroupHostedRunners::totalCount);
    private static final GitHubListSpec<GitHubMinimalRepository> RUNNER_GROUP_REPOSITORIES_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubRunnerGroupRepositories.class,
                    GitHubRunnerGroupRepositories::repositories,
                    GitHubRunnerGroupRepositories::totalCount);
    private static final GitHubListSpec<GitHubRunner> RUNNER_GROUP_RUNNERS_SPEC = GitHubListSpec.wrapped(
            Set.of(GitHubPageRequestKind.PAGE),
            GitHubRunnerGroupRunners.class,
            GitHubRunnerGroupRunners::runners,
            GitHubRunnerGroupRunners::totalCount);
    private static final GitHubListSpec<GitHubRunnerGroupsEnterprise> RUNNER_GROUPS_FOR_ENTERPRISE_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubRunnerGroupsForEnterprise.class,
                    GitHubRunnerGroupsForEnterprise::runnerGroups,
                    GitHubRunnerGroupsForEnterprise::totalCount);
    private static final GitHubListSpec<GitHubOrganizationSimple> RUNNER_GROUP_ORGANIZATIONS_FOR_ENTERPRISE_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubRunnerGroupOrganizationsForEnterprise.class,
                    GitHubRunnerGroupOrganizationsForEnterprise::organizations,
                    GitHubRunnerGroupOrganizationsForEnterprise::totalCount);
    private static final GitHubListSpec<GitHubRunner> RUNNER_GROUP_RUNNERS_FOR_ENTERPRISE_SPEC = GitHubListSpec.wrapped(
            Set.of(GitHubPageRequestKind.PAGE),
            GitHubRunnerGroupRunnersForEnterprise.class,
            GitHubRunnerGroupRunnersForEnterprise::runners,
            GitHubRunnerGroupRunnersForEnterprise::totalCount);

    public GitHubActionsSelfHostedRunnerGroupsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List self hosted runner groups for org ({@code GET /orgs/{org}/actions/runner-groups}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRunnerGroupsOrg> listSelfHostedRunnerGroupsForOrg(final String org) throws IOException {
        return listSelfHostedRunnerGroupsForOrg(
                org, GitHubListSelfHostedRunnerGroupsForOrgFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List self hosted runner groups for org ({@code GET /orgs/{org}/actions/runner-groups}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRunnerGroupsOrg> listSelfHostedRunnerGroupsForOrg(
            final String org, final GitHubPageRequest request) throws IOException {
        return listSelfHostedRunnerGroupsForOrg(org, GitHubListSelfHostedRunnerGroupsForOrgFilter.empty(), request);
    }

    /**
     * List self hosted runner groups for org ({@code GET /orgs/{org}/actions/runner-groups}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRunnerGroupsOrg> listSelfHostedRunnerGroupsForOrg(
            final String org, final GitHubListSelfHostedRunnerGroupsForOrgFilter filter) throws IOException {
        return listSelfHostedRunnerGroupsForOrg(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * List self hosted runner groups for org ({@code GET /orgs/{org}/actions/runner-groups}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRunnerGroupsOrg> listSelfHostedRunnerGroupsForOrg(
            final String org,
            final GitHubListSelfHostedRunnerGroupsForOrgFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, "filter");
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_SELF_HOSTED_RUNNER_GROUPS_FOR_ORG, filter.toQueryParameters(), request, RUNNER_GROUPS_SPEC, org);
    }

    /**
     * Create self hosted runner group for org ({@code POST /orgs/{org}/actions/runner-groups}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubRunnerGroupsOrg createSelfHostedRunnerGroupForOrg(
            final String org, final GitHubCreateSelfHostedRunnerGroupForOrgPayload payload) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_SELF_HOSTED_RUNNER_GROUPS_FOR_ORG, org), payload), GitHubRunnerGroupsOrg.class);
    }

    /**
     * Get self hosted runner group for org ({@code GET /orgs/{org}/actions/runner-groups/{runner_group_id}}).
     *
     * @param org the org
     * @param runnerGroupId the runner group id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubRunnerGroupsOrg> getSelfHostedRunnerGroupForOrg(final String org, final long runnerGroupId)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.find(get(GET_SELF_HOSTED_RUNNER_GROUP_FOR_ORG, org, runnerGroupId), GitHubRunnerGroupsOrg.class);
    }

    /**
     * Update self hosted runner group for org ({@code PATCH /orgs/{org}/actions/runner-groups/{runner_group_id}}).
     *
     * @param org the org
     * @param runnerGroupId the runner group id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubRunnerGroupsOrg updateSelfHostedRunnerGroupForOrg(
            final String org, final long runnerGroupId, final GitHubUpdateSelfHostedRunnerGroupForOrgPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_SELF_HOSTED_RUNNER_GROUP_FOR_ORG, org, runnerGroupId), payload),
                GitHubRunnerGroupsOrg.class);
    }

    /**
     * Delete self hosted runner group from org ({@code DELETE /orgs/{org}/actions/runner-groups/{runner_group_id}}).
     *
     * @param org the org
     * @param runnerGroupId the runner group id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteSelfHostedRunnerGroupFromOrg(final String org, final long runnerGroupId) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(GET_SELF_HOSTED_RUNNER_GROUP_FOR_ORG, org, runnerGroupId));
    }

    /**
     * List github hosted runners in group for org ({@code GET
     * /orgs/{org}/actions/runner-groups/{runner_group_id}/hosted-runners}).
     *
     * @param org the org
     * @param runnerGroupId the runner group id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubActionsHostedRunner> listGithubHostedRunnersInGroupForOrg(
            final String org, final long runnerGroupId) throws IOException {
        return listGithubHostedRunnersInGroupForOrg(org, runnerGroupId, GitHubPageRequest.byPage());
    }

    /**
     * List github hosted runners in group for org ({@code GET
     * /orgs/{org}/actions/runner-groups/{runner_group_id}/hosted-runners}).
     *
     * @param org the org
     * @param runnerGroupId the runner group id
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
    public GitHubPage<GitHubActionsHostedRunner> listGithubHostedRunnersInGroupForOrg(
            final String org, final long runnerGroupId, final GitHubPageRequest request) throws IOException {
        requireFlavor("actions/list-github-hosted-runners-in-group-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_GITHUB_HOSTED_RUNNERS_IN_GROUP_FOR,
                Map.of(),
                request,
                RUNNER_GROUP_HOSTED_RUNNERS_SPEC,
                org,
                runnerGroupId);
    }

    /**
     * List repo access to self hosted runner group in org ({@code GET
     * /orgs/{org}/actions/runner-groups/{runner_group_id}/repositories}).
     *
     * @param org the org
     * @param runnerGroupId the runner group id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listRepoAccessToSelfHostedRunnerGroupInOrg(
            final String org, final long runnerGroupId) throws IOException {
        return listRepoAccessToSelfHostedRunnerGroupInOrg(org, runnerGroupId, GitHubPageRequest.byPage());
    }

    /**
     * List repo access to self hosted runner group in org ({@code GET
     * /orgs/{org}/actions/runner-groups/{runner_group_id}/repositories}).
     *
     * @param org the org
     * @param runnerGroupId the runner group id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listRepoAccessToSelfHostedRunnerGroupInOrg(
            final String org, final long runnerGroupId, final GitHubPageRequest request) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_REPO_ACCESS_TO_SELF_HOSTED_RUNNER_G,
                Map.of(),
                request,
                RUNNER_GROUP_REPOSITORIES_SPEC,
                org,
                runnerGroupId);
    }

    /**
     * Set repo access to self hosted runner group in org ({@code PUT
     * /orgs/{org}/actions/runner-groups/{runner_group_id}/repositories}).
     *
     * @param org the org
     * @param runnerGroupId the runner group id
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setRepoAccessToSelfHostedRunnerGroupInOrg(
            final String org,
            final long runnerGroupId,
            final GitHubSetRepoAccessToSelfHostedRunnerGroupInOrgPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(LIST_REPO_ACCESS_TO_SELF_HOSTED_RUNNER_G, org, runnerGroupId), payload));
    }

    /**
     * Add repo access to self hosted runner group in org ({@code PUT
     * /orgs/{org}/actions/runner-groups/{runner_group_id}/repositories/{repository_id}}).
     *
     * @param org the org
     * @param runnerGroupId the runner group id
     * @param repositoryId the repository id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void addRepoAccessToSelfHostedRunnerGroupInOrg(
            final String org, final long runnerGroupId, final long repositoryId) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        caller.send(put(ADD_REPO_ACCESS_TO_SELF_HOSTED_RUNNER_GR, org, runnerGroupId, repositoryId));
    }

    /**
     * Remove repo access to self hosted runner group in org ({@code DELETE
     * /orgs/{org}/actions/runner-groups/{runner_group_id}/repositories/{repository_id}}).
     *
     * @param org the org
     * @param runnerGroupId the runner group id
     * @param repositoryId the repository id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void removeRepoAccessToSelfHostedRunnerGroupInOrg(
            final String org, final long runnerGroupId, final long repositoryId) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(ADD_REPO_ACCESS_TO_SELF_HOSTED_RUNNER_GR, org, runnerGroupId, repositoryId));
    }

    /**
     * List self hosted runners in group for org ({@code GET
     * /orgs/{org}/actions/runner-groups/{runner_group_id}/runners}).
     *
     * @param org the org
     * @param runnerGroupId the runner group id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRunner> listSelfHostedRunnersInGroupForOrg(final String org, final long runnerGroupId)
            throws IOException {
        return listSelfHostedRunnersInGroupForOrg(org, runnerGroupId, GitHubPageRequest.byPage());
    }

    /**
     * List self hosted runners in group for org ({@code GET
     * /orgs/{org}/actions/runner-groups/{runner_group_id}/runners}).
     *
     * @param org the org
     * @param runnerGroupId the runner group id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRunner> listSelfHostedRunnersInGroupForOrg(
            final String org, final long runnerGroupId, final GitHubPageRequest request) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_SELF_HOSTED_RUNNERS_IN_GROUP_FOR_OR,
                Map.of(),
                request,
                RUNNER_GROUP_RUNNERS_SPEC,
                org,
                runnerGroupId);
    }

    /**
     * Set self hosted runners in group for org ({@code PUT
     * /orgs/{org}/actions/runner-groups/{runner_group_id}/runners}).
     *
     * @param org the org
     * @param runnerGroupId the runner group id
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setSelfHostedRunnersInGroupForOrg(
            final String org, final long runnerGroupId, final GitHubSetSelfHostedRunnersInGroupForOrgPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(LIST_SELF_HOSTED_RUNNERS_IN_GROUP_FOR_OR, org, runnerGroupId), payload));
    }

    /**
     * Add self hosted runner to group for org ({@code PUT
     * /orgs/{org}/actions/runner-groups/{runner_group_id}/runners/{runner_id}}).
     *
     * @param org the org
     * @param runnerGroupId the runner group id
     * @param runnerId the runner id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void addSelfHostedRunnerToGroupForOrg(final String org, final long runnerGroupId, final long runnerId)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        caller.send(put(ADD_SELF_HOSTED_RUNNER_TO_GROUP_FOR_ORG, org, runnerGroupId, runnerId));
    }

    /**
     * Remove self hosted runner from group for org ({@code DELETE
     * /orgs/{org}/actions/runner-groups/{runner_group_id}/runners/{runner_id}}).
     *
     * @param org the org
     * @param runnerGroupId the runner group id
     * @param runnerId the runner id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void removeSelfHostedRunnerFromGroupForOrg(final String org, final long runnerGroupId, final long runnerId)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(ADD_SELF_HOSTED_RUNNER_TO_GROUP_FOR_ORG, org, runnerGroupId, runnerId));
    }

    /**
     * List self hosted runner groups for enterprise ({@code GET /enterprises/{enterprise}/actions/runner-groups}).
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
    public GitHubPage<GitHubRunnerGroupsEnterprise> listSelfHostedRunnerGroupsForEnterprise(final String enterprise)
            throws IOException {
        return listSelfHostedRunnerGroupsForEnterprise(
                enterprise, GitHubListSelfHostedRunnerGroupsForEnterpriseFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List self hosted runner groups for enterprise ({@code GET /enterprises/{enterprise}/actions/runner-groups}).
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
    public GitHubPage<GitHubRunnerGroupsEnterprise> listSelfHostedRunnerGroupsForEnterprise(
            final String enterprise, final GitHubPageRequest request) throws IOException {
        return listSelfHostedRunnerGroupsForEnterprise(
                enterprise, GitHubListSelfHostedRunnerGroupsForEnterpriseFilter.empty(), request);
    }

    /**
     * List self hosted runner groups for enterprise ({@code GET /enterprises/{enterprise}/actions/runner-groups}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubRunnerGroupsEnterprise> listSelfHostedRunnerGroupsForEnterprise(
            final String enterprise, final GitHubListSelfHostedRunnerGroupsForEnterpriseFilter filter)
            throws IOException {
        return listSelfHostedRunnerGroupsForEnterprise(enterprise, filter, GitHubPageRequest.byPage());
    }

    /**
     * List self hosted runner groups for enterprise ({@code GET /enterprises/{enterprise}/actions/runner-groups}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubRunnerGroupsEnterprise> listSelfHostedRunnerGroupsForEnterprise(
            final String enterprise,
            final GitHubListSelfHostedRunnerGroupsForEnterpriseFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor(
                "enterprise-admin/list-self-hosted-runner-groups-for-enterprise", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(filter, "filter");
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_SELF_HOSTED_RUNNER_GROUPS_FOR_ENTER,
                filter.toQueryParameters(),
                request,
                RUNNER_GROUPS_FOR_ENTERPRISE_SPEC,
                enterprise);
    }

    /**
     * Create self hosted runner group for enterprise ({@code POST /enterprises/{enterprise}/actions/runner-groups}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubRunnerGroupsEnterprise createSelfHostedRunnerGroupForEnterprise(
            final String enterprise, final GitHubCreateSelfHostedRunnerGroupForEnterprisePayload payload)
            throws IOException {
        requireFlavor(
                "enterprise-admin/create-self-hosted-runner-group-for-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_SELF_HOSTED_RUNNER_GROUPS_FOR_ENTER, enterprise), payload),
                GitHubRunnerGroupsEnterprise.class);
    }

    /**
     * Get self hosted runner group for enterprise ({@code GET
     * /enterprises/{enterprise}/actions/runner-groups/{runner_group_id}}).
     *
     * @param enterprise the enterprise
     * @param runnerGroupId the runner group id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public Optional<GitHubRunnerGroupsEnterprise> getSelfHostedRunnerGroupForEnterprise(
            final String enterprise, final long runnerGroupId) throws IOException {
        requireFlavor(
                "enterprise-admin/get-self-hosted-runner-group-for-enterprise", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.find(
                get(GET_SELF_HOSTED_RUNNER_GROUP_FOR_ENTERPR, enterprise, runnerGroupId),
                GitHubRunnerGroupsEnterprise.class);
    }

    /**
     * Update self hosted runner group for enterprise ({@code PATCH
     * /enterprises/{enterprise}/actions/runner-groups/{runner_group_id}}).
     *
     * @param enterprise the enterprise
     * @param runnerGroupId the runner group id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubRunnerGroupsEnterprise updateSelfHostedRunnerGroupForEnterprise(
            final String enterprise,
            final long runnerGroupId,
            final GitHubUpdateSelfHostedRunnerGroupForEnterprisePayload payload)
            throws IOException {
        requireFlavor(
                "enterprise-admin/update-self-hosted-runner-group-for-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_SELF_HOSTED_RUNNER_GROUP_FOR_ENTERPR, enterprise, runnerGroupId), payload),
                GitHubRunnerGroupsEnterprise.class);
    }

    /**
     * Update self hosted runner group for enterprise ({@code PATCH
     * /enterprises/{enterprise}/actions/runner-groups/{runner_group_id}}).
     *
     * @param enterprise the enterprise
     * @param runnerGroupId the runner group id
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubRunnerGroupsEnterprise updateSelfHostedRunnerGroupForEnterprise(
            final String enterprise, final long runnerGroupId) throws IOException {
        requireFlavor(
                "enterprise-admin/update-self-hosted-runner-group-for-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                patch(GET_SELF_HOSTED_RUNNER_GROUP_FOR_ENTERPR, enterprise, runnerGroupId),
                GitHubRunnerGroupsEnterprise.class);
    }

    /**
     * Delete self hosted runner group from enterprise ({@code DELETE
     * /enterprises/{enterprise}/actions/runner-groups/{runner_group_id}}).
     *
     * @param enterprise the enterprise
     * @param runnerGroupId the runner group id
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void deleteSelfHostedRunnerGroupFromEnterprise(final String enterprise, final long runnerGroupId)
            throws IOException {
        requireFlavor(
                "enterprise-admin/delete-self-hosted-runner-group-from-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        caller.send(delete(GET_SELF_HOSTED_RUNNER_GROUP_FOR_ENTERPR, enterprise, runnerGroupId));
    }

    /**
     * List org access to self hosted runner group in enterprise ({@code GET
     * /enterprises/{enterprise}/actions/runner-groups/{runner_group_id}/organizations}).
     *
     * @param enterprise the enterprise
     * @param runnerGroupId the runner group id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubOrganizationSimple> listOrgAccessToSelfHostedRunnerGroupInEnterprise(
            final String enterprise, final long runnerGroupId) throws IOException {
        return listOrgAccessToSelfHostedRunnerGroupInEnterprise(enterprise, runnerGroupId, GitHubPageRequest.byPage());
    }

    /**
     * List org access to self hosted runner group in enterprise ({@code GET
     * /enterprises/{enterprise}/actions/runner-groups/{runner_group_id}/organizations}).
     *
     * @param enterprise the enterprise
     * @param runnerGroupId the runner group id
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
    public GitHubPage<GitHubOrganizationSimple> listOrgAccessToSelfHostedRunnerGroupInEnterprise(
            final String enterprise, final long runnerGroupId, final GitHubPageRequest request) throws IOException {
        requireFlavor(
                "enterprise-admin/list-org-access-to-self-hosted-runner-group-in-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_ORG_ACCESS_TO_SELF_HOSTED_RUNNER_GR,
                Map.of(),
                request,
                RUNNER_GROUP_ORGANIZATIONS_FOR_ENTERPRISE_SPEC,
                enterprise,
                runnerGroupId);
    }

    /**
     * Set org access to self hosted runner group in enterprise ({@code PUT
     * /enterprises/{enterprise}/actions/runner-groups/{runner_group_id}/organizations}).
     *
     * @param enterprise the enterprise
     * @param runnerGroupId the runner group id
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void setOrgAccessToSelfHostedRunnerGroupInEnterprise(
            final String enterprise,
            final long runnerGroupId,
            final GitHubSetOrgAccessToSelfHostedRunnerGroupInEnterprisePayload payload)
            throws IOException {
        requireFlavor(
                "enterprise-admin/set-org-access-to-self-hosted-runner-group-in-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(LIST_ORG_ACCESS_TO_SELF_HOSTED_RUNNER_GR, enterprise, runnerGroupId), payload));
    }

    /**
     * Add org access to self hosted runner group in enterprise ({@code PUT
     * /enterprises/{enterprise}/actions/runner-groups/{runner_group_id}/organizations/{org_id}}).
     *
     * @param enterprise the enterprise
     * @param runnerGroupId the runner group id
     * @param orgId the org id
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void addOrgAccessToSelfHostedRunnerGroupInEnterprise(
            final String enterprise, final long runnerGroupId, final long orgId) throws IOException {
        requireFlavor(
                "enterprise-admin/add-org-access-to-self-hosted-runner-group-in-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        caller.send(put(ADD_ORG_ACCESS_TO_SELF_HOSTED_RUNNER_GRO, enterprise, runnerGroupId, orgId));
    }

    /**
     * Remove org access to self hosted runner group in enterprise ({@code DELETE
     * /enterprises/{enterprise}/actions/runner-groups/{runner_group_id}/organizations/{org_id}}).
     *
     * @param enterprise the enterprise
     * @param runnerGroupId the runner group id
     * @param orgId the org id
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void removeOrgAccessToSelfHostedRunnerGroupInEnterprise(
            final String enterprise, final long runnerGroupId, final long orgId) throws IOException {
        requireFlavor(
                "enterprise-admin/remove-org-access-to-self-hosted-runner-group-in-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        caller.send(delete(ADD_ORG_ACCESS_TO_SELF_HOSTED_RUNNER_GRO, enterprise, runnerGroupId, orgId));
    }

    /**
     * List self hosted runners in group for enterprise ({@code GET
     * /enterprises/{enterprise}/actions/runner-groups/{runner_group_id}/runners}).
     *
     * @param enterprise the enterprise
     * @param runnerGroupId the runner group id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubRunner> listSelfHostedRunnersInGroupForEnterprise(
            final String enterprise, final long runnerGroupId) throws IOException {
        return listSelfHostedRunnersInGroupForEnterprise(enterprise, runnerGroupId, GitHubPageRequest.byPage());
    }

    /**
     * List self hosted runners in group for enterprise ({@code GET
     * /enterprises/{enterprise}/actions/runner-groups/{runner_group_id}/runners}).
     *
     * @param enterprise the enterprise
     * @param runnerGroupId the runner group id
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
    public GitHubPage<GitHubRunner> listSelfHostedRunnersInGroupForEnterprise(
            final String enterprise, final long runnerGroupId, final GitHubPageRequest request) throws IOException {
        requireFlavor(
                "enterprise-admin/list-self-hosted-runners-in-group-for-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_SELF_HOSTED_RUNNERS_IN_GROUP_FOR_EN,
                Map.of(),
                request,
                RUNNER_GROUP_RUNNERS_FOR_ENTERPRISE_SPEC,
                enterprise,
                runnerGroupId);
    }

    /**
     * Set self hosted runners in group for enterprise ({@code PUT
     * /enterprises/{enterprise}/actions/runner-groups/{runner_group_id}/runners}).
     *
     * @param enterprise the enterprise
     * @param runnerGroupId the runner group id
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void setSelfHostedRunnersInGroupForEnterprise(
            final String enterprise,
            final long runnerGroupId,
            final GitHubSetSelfHostedRunnersInGroupForEnterprisePayload payload)
            throws IOException {
        requireFlavor(
                "enterprise-admin/set-self-hosted-runners-in-group-for-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(LIST_SELF_HOSTED_RUNNERS_IN_GROUP_FOR_EN, enterprise, runnerGroupId), payload));
    }

    /**
     * Add self hosted runner to group for enterprise ({@code PUT
     * /enterprises/{enterprise}/actions/runner-groups/{runner_group_id}/runners/{runner_id}}).
     *
     * @param enterprise the enterprise
     * @param runnerGroupId the runner group id
     * @param runnerId the runner id
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void addSelfHostedRunnerToGroupForEnterprise(
            final String enterprise, final long runnerGroupId, final long runnerId) throws IOException {
        requireFlavor(
                "enterprise-admin/add-self-hosted-runner-to-group-for-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        caller.send(put(ADD_SELF_HOSTED_RUNNER_TO_GROUP_FOR_ENTE, enterprise, runnerGroupId, runnerId));
    }

    /**
     * Remove self hosted runner from group for enterprise ({@code DELETE
     * /enterprises/{enterprise}/actions/runner-groups/{runner_group_id}/runners/{runner_id}}).
     *
     * @param enterprise the enterprise
     * @param runnerGroupId the runner group id
     * @param runnerId the runner id
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void removeSelfHostedRunnerFromGroupForEnterprise(
            final String enterprise, final long runnerGroupId, final long runnerId) throws IOException {
        requireFlavor(
                "enterprise-admin/remove-self-hosted-runner-from-group-for-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        caller.send(delete(ADD_SELF_HOSTED_RUNNER_TO_GROUP_FOR_ENTE, enterprise, runnerGroupId, runnerId));
    }
}
