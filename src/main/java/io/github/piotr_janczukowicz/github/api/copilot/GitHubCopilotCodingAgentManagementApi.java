package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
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

public final class GitHubCopilotCodingAgentManagementApi extends GitHubResourceApi {
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_PAYLOAD = "payload";
    private static final PathTemplate SET_ENTERPRISE_CODING_AGENT_POLICY =
            PathTemplate.of("/enterprises/{enterprise}/copilot/policies/coding_agent");
    private static final PathTemplate ADD_ORGANIZATIONS_TO_ENTERPRISE_CODING_A =
            PathTemplate.of("/enterprises/{enterprise}/copilot/policies/coding_agent/organizations");
    private static final PathTemplate SET_ENTERPRISE_COPILOT_IN_THE_CLOUD_POLI =
            PathTemplate.of("/enterprises/{enterprise}/copilot/policies/copilot_in_the_cloud");
    private static final PathTemplate ADD_ORGANIZATIONS_TO_ENTERPRISE_COPILOT =
            PathTemplate.of("/enterprises/{enterprise}/copilot/policies/copilot_in_the_cloud/organizations");
    private static final PathTemplate GET_COPILOT_CODING_AGENT_PERMISSIONS_ORG =
            PathTemplate.of("/orgs/{org}/copilot/coding-agent/permissions");
    private static final PathTemplate LIST_COPILOT_CODING_AGENT_SELECTED_REPOS =
            PathTemplate.of("/orgs/{org}/copilot/coding-agent/permissions/repositories");
    private static final PathTemplate ENABLE_COPILOT_CODING_AGENT_FOR_REPOSITO =
            PathTemplate.of("/orgs/{org}/copilot/coding-agent/permissions/repositories/{repository_id}");
    private static final GitHubListSpec<GitHubMinimalRepository>
            LIST_COPILOT_CODING_AGENT_SELECTED_REPOSITORIES_FOR_ORGANIZATION_RESPONSE_SPEC = GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubListCopilotCodingAgentSelectedRepositoriesForOrganizationResponse.class,
                    GitHubListCopilotCodingAgentSelectedRepositoriesForOrganizationResponse::repositories,
                    GitHubListCopilotCodingAgentSelectedRepositoriesForOrganizationResponse::totalCount);

    public GitHubCopilotCodingAgentManagementApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Set enterprise coding agent policy ({@code PUT /enterprises/{enterprise}/copilot/policies/coding_agent}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void setEnterpriseCodingAgentPolicy(
            final String enterprise, final GitHubSetEnterpriseCodingAgentPolicyPayload payload) throws IOException {
        requireFlavor("copilot/set-enterprise-coding-agent-policy", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(SET_ENTERPRISE_CODING_AGENT_POLICY, enterprise), payload));
    }

    /**
     * Add organizations to enterprise coding agent policy ({@code POST
     * /enterprises/{enterprise}/copilot/policies/coding_agent/organizations}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void addOrganizationsToEnterpriseCodingAgentPolicy(
            final String enterprise, final GitHubAddOrganizationsToEnterpriseCodingAgentPolicyPayload payload)
            throws IOException {
        requireFlavor(
                "copilot/add-organizations-to-enterprise-coding-agent-policy", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(post(ADD_ORGANIZATIONS_TO_ENTERPRISE_CODING_A, enterprise), payload));
    }

    /**
     * Remove organizations from enterprise coding agent policy ({@code DELETE
     * /enterprises/{enterprise}/copilot/policies/coding_agent/organizations}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void removeOrganizationsFromEnterpriseCodingAgentPolicy(
            final String enterprise, final GitHubRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayload payload)
            throws IOException {
        requireFlavor(
                "copilot/remove-organizations-from-enterprise-coding-agent-policy",
                GitHubFlavor.CLOUD,
                GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(delete(ADD_ORGANIZATIONS_TO_ENTERPRISE_CODING_A, enterprise), payload));
    }

    /**
     * Set enterprise copilot in the cloud policy ({@code PUT
     * /enterprises/{enterprise}/copilot/policies/copilot_in_the_cloud}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void setEnterpriseCopilotInTheCloudPolicy(
            final String enterprise, final GitHubSetEnterpriseCopilotInTheCloudPolicyPayload payload)
            throws IOException {
        requireFlavor("copilot/set-enterprise-copilot-in-the-cloud-policy", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(SET_ENTERPRISE_COPILOT_IN_THE_CLOUD_POLI, enterprise), payload));
    }

    /**
     * Add organizations to enterprise copilot in the cloud policy ({@code POST
     * /enterprises/{enterprise}/copilot/policies/copilot_in_the_cloud/organizations}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void addOrganizationsToEnterpriseCopilotInTheCloudPolicy(
            final String enterprise, final GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload payload)
            throws IOException {
        requireFlavor(
                "copilot/add-organizations-to-enterprise-copilot-in-the-cloud-policy",
                GitHubFlavor.CLOUD,
                GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(post(ADD_ORGANIZATIONS_TO_ENTERPRISE_COPILOT, enterprise), payload));
    }

    /**
     * Remove organizations from enterprise copilot in the cloud policy ({@code DELETE
     * /enterprises/{enterprise}/copilot/policies/copilot_in_the_cloud/organizations}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void removeOrganizationsFromEnterpriseCopilotInTheCloudPolicy(
            final String enterprise,
            final GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayload payload)
            throws IOException {
        requireFlavor(
                "copilot/remove-organizations-from-enterprise-copilot-in-the-cloud-policy",
                GitHubFlavor.CLOUD,
                GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(delete(ADD_ORGANIZATIONS_TO_ENTERPRISE_COPILOT, enterprise), payload));
    }

    /**
     * Get copilot coding agent permissions organization ({@code GET /orgs/{org}/copilot/coding-agent/permissions}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubGetCopilotCodingAgentPermissionsOrganizationResponse getCopilotCodingAgentPermissionsOrganization(
            final String org) throws IOException {
        requireFlavor(
                "copilot/get-copilot-coding-agent-permissions-organization", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(
                get(GET_COPILOT_CODING_AGENT_PERMISSIONS_ORG, org),
                GitHubGetCopilotCodingAgentPermissionsOrganizationResponse.class);
    }

    /**
     * Set copilot coding agent permissions organization ({@code PUT /orgs/{org}/copilot/coding-agent/permissions}).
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
    public void setCopilotCodingAgentPermissionsOrganization(
            final String org, final GitHubSetCopilotCodingAgentPermissionsOrganizationPayload payload)
            throws IOException {
        requireFlavor(
                "copilot/set-copilot-coding-agent-permissions-organization", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_COPILOT_CODING_AGENT_PERMISSIONS_ORG, org), payload));
    }

    /**
     * List copilot coding agent selected repositories for organization ({@code GET
     * /orgs/{org}/copilot/coding-agent/permissions/repositories}).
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
    public GitHubPage<GitHubMinimalRepository> listCopilotCodingAgentSelectedRepositoriesForOrganization(
            final String org) throws IOException {
        return listCopilotCodingAgentSelectedRepositoriesForOrganization(org, GitHubPageRequest.byPage());
    }

    /**
     * List copilot coding agent selected repositories for organization ({@code GET
     * /orgs/{org}/copilot/coding-agent/permissions/repositories}).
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
    public GitHubPage<GitHubMinimalRepository> listCopilotCodingAgentSelectedRepositoriesForOrganization(
            final String org, final GitHubPageRequest request) throws IOException {
        requireFlavor(
                "copilot/list-copilot-coding-agent-selected-repositories-for-organization",
                GitHubFlavor.CLOUD,
                GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, "request");
        return list(
                LIST_COPILOT_CODING_AGENT_SELECTED_REPOS,
                Map.of(),
                request,
                LIST_COPILOT_CODING_AGENT_SELECTED_REPOSITORIES_FOR_ORGANIZATION_RESPONSE_SPEC,
                org);
    }

    /**
     * Set copilot coding agent selected repositories for organization ({@code PUT
     * /orgs/{org}/copilot/coding-agent/permissions/repositories}).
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
    public void setCopilotCodingAgentSelectedRepositoriesForOrganization(
            final String org, final GitHubSetCopilotCodingAgentSelectedRepositoriesForOrganizationPayload payload)
            throws IOException {
        requireFlavor(
                "copilot/set-copilot-coding-agent-selected-repositories-for-organization",
                GitHubFlavor.CLOUD,
                GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(LIST_COPILOT_CODING_AGENT_SELECTED_REPOS, org), payload));
    }

    /**
     * Enable copilot coding agent for repository in organization ({@code PUT
     * /orgs/{org}/copilot/coding-agent/permissions/repositories/{repository_id}}).
     *
     * @param org the org
     * @param repositoryId the repository id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void enableCopilotCodingAgentForRepositoryInOrganization(final String org, final long repositoryId)
            throws IOException {
        requireFlavor(
                "copilot/enable-copilot-coding-agent-for-repository-in-organization",
                GitHubFlavor.CLOUD,
                GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        caller.send(put(ENABLE_COPILOT_CODING_AGENT_FOR_REPOSITO, org, repositoryId));
    }

    /**
     * Disable copilot coding agent for repository in organization ({@code DELETE
     * /orgs/{org}/copilot/coding-agent/permissions/repositories/{repository_id}}).
     *
     * @param org the org
     * @param repositoryId the repository id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void disableCopilotCodingAgentForRepositoryInOrganization(final String org, final long repositoryId)
            throws IOException {
        requireFlavor(
                "copilot/disable-copilot-coding-agent-for-repository-in-organization",
                GitHubFlavor.CLOUD,
                GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(ENABLE_COPILOT_CODING_AGENT_FOR_REPOSITO, org, repositoryId));
    }
}
