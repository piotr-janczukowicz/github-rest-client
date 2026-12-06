package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public final class GitHubOrganizationsCustomRolesApi extends GitHubResourceApi {
    private static final String SINCE_2023_03_06 = "2023-03-06";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_PAYLOAD = "payload";
    private static final PathTemplate LIST_CUSTOM_REPO_ROLES = PathTemplate.of("/orgs/{org}/custom-repository-roles");
    private static final PathTemplate GET_CUSTOM_REPO_ROLE =
            PathTemplate.of("/orgs/{org}/custom-repository-roles/{role_id}");
    private static final PathTemplate CREATE_CUSTOM_ROLE = PathTemplate.of("/orgs/{org}/custom_roles");
    private static final PathTemplate GET_CUSTOM_ROLE = PathTemplate.of("/orgs/{org}/custom_roles/{role_id}");
    private static final PathTemplate LIST_FINE_GRAINED_PERMISSIONS =
            PathTemplate.of("/orgs/{org}/fine_grained_permissions");
    private static final PathTemplate LIST_REPO_FINE_GRAINED_PERMISSIONS =
            PathTemplate.of("/orgs/{org}/repository-fine-grained-permissions");
    private static final String REMOVED_MESSAGE =
            "This operation is closing down and will be removed in the future. Use the \"List custom repository roles\" endpoint instead.";
    private static final JsonType<List<GitHubRepositoryFineGrainedPermission>>
            REPOSITORY_FINE_GRAINED_PERMISSION_LIST_TYPE =
                    JsonTypes.listOf(GitHubRepositoryFineGrainedPermission.class);

    public GitHubOrganizationsCustomRolesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List custom roles ({@code GET /organizations/{organization_id}/custom_roles}).
     *
     * @param organizationId the organization id
     * @throws UnsupportedOperationException always: the operation has been removed
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @Deprecated(since = "2023-02-15")
    public void listCustomRoles(final String organizationId) {
        requireFlavor("orgs/list-custom-roles", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        throw new UnsupportedOperationException(REMOVED_MESSAGE);
    }

    /**
     * List custom repo roles ({@code GET /orgs/{org}/custom-repository-roles}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubListCustomRepoRolesResponse listCustomRepoRoles(final String org) throws IOException {
        requireFlavor("orgs/list-custom-repo-roles", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(LIST_CUSTOM_REPO_ROLES, org), GitHubListCustomRepoRolesResponse.class);
    }

    /**
     * Create custom repo role ({@code POST /orgs/{org}/custom-repository-roles}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubOrganizationCustomRepositoryRole createCustomRepoRole(
            final String org, final GitHubCreateCustomRepoRolePayload payload) throws IOException {
        requireFlavor("orgs/create-custom-repo-role", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_CUSTOM_REPO_ROLES, org), payload), GitHubOrganizationCustomRepositoryRole.class);
    }

    /**
     * Get custom repo role ({@code GET /orgs/{org}/custom-repository-roles/{role_id}}).
     *
     * @param org the org
     * @param roleId the role id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public Optional<GitHubOrganizationCustomRepositoryRole> getCustomRepoRole(final String org, final long roleId)
            throws IOException {
        requireFlavor("orgs/get-custom-repo-role", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(org, PARAM_ORG);
        return caller.find(get(GET_CUSTOM_REPO_ROLE, org, roleId), GitHubOrganizationCustomRepositoryRole.class);
    }

    /**
     * Update custom repo role ({@code PATCH /orgs/{org}/custom-repository-roles/{role_id}}).
     *
     * @param org the org
     * @param roleId the role id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubOrganizationCustomRepositoryRole updateCustomRepoRole(
            final String org, final long roleId, final GitHubUpdateCustomRepoRolePayload payload) throws IOException {
        requireFlavor("orgs/update-custom-repo-role", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_CUSTOM_REPO_ROLE, org, roleId), payload),
                GitHubOrganizationCustomRepositoryRole.class);
    }

    /**
     * Delete custom repo role ({@code DELETE /orgs/{org}/custom-repository-roles/{role_id}}).
     *
     * @param org the org
     * @param roleId the role id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void deleteCustomRepoRole(final String org, final long roleId) throws IOException {
        requireFlavor("orgs/delete-custom-repo-role", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(GET_CUSTOM_REPO_ROLE, org, roleId));
    }

    /**
     * Create custom role ({@code POST /orgs/{org}/custom_roles}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHEC)
    @Deprecated(since = SINCE_2023_03_06)
    public GitHubOrganizationCustomRepositoryRole createCustomRole(
            final String org, final GitHubCreateCustomRolePayload payload) throws IOException {
        requireFlavor("orgs/create-custom-role", GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(CREATE_CUSTOM_ROLE, org), payload), GitHubOrganizationCustomRepositoryRole.class);
    }

    /**
     * Get custom role ({@code GET /orgs/{org}/custom_roles/{role_id}}).
     *
     * @param org the org
     * @param roleId the role id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHEC)
    @Deprecated(since = SINCE_2023_03_06)
    public Optional<GitHubOrganizationCustomRepositoryRole> getCustomRole(final String org, final long roleId)
            throws IOException {
        requireFlavor("orgs/get-custom-role", GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.find(get(GET_CUSTOM_ROLE, org, roleId), GitHubOrganizationCustomRepositoryRole.class);
    }

    /**
     * Update custom role ({@code PATCH /orgs/{org}/custom_roles/{role_id}}).
     *
     * @param org the org
     * @param roleId the role id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHEC)
    @Deprecated(since = SINCE_2023_03_06)
    public GitHubOrganizationCustomRepositoryRole updateCustomRole(
            final String org, final long roleId, final GitHubUpdateCustomRolePayload payload) throws IOException {
        requireFlavor("orgs/update-custom-role", GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_CUSTOM_ROLE, org, roleId), payload),
                GitHubOrganizationCustomRepositoryRole.class);
    }

    /**
     * Delete custom role ({@code DELETE /orgs/{org}/custom_roles/{role_id}}).
     *
     * @param org the org
     * @param roleId the role id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHEC)
    @Deprecated(since = SINCE_2023_03_06)
    public void deleteCustomRole(final String org, final long roleId) throws IOException {
        requireFlavor("orgs/delete-custom-role", GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(GET_CUSTOM_ROLE, org, roleId));
    }

    /**
     * List fine grained permissions ({@code GET /orgs/{org}/fine_grained_permissions}).
     *
     * @param org the org
     * @return the items
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHEC)
    @Deprecated(since = SINCE_2023_03_06)
    public List<GitHubRepositoryFineGrainedPermission> listFineGrainedPermissions(final String org) throws IOException {
        requireFlavor("orgs/list-fine-grained-permissions", GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(LIST_FINE_GRAINED_PERMISSIONS, org), REPOSITORY_FINE_GRAINED_PERMISSION_LIST_TYPE);
    }

    /**
     * List repo fine grained permissions ({@code GET /orgs/{org}/repository-fine-grained-permissions}).
     *
     * @param org the org
     * @return the items
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public List<GitHubRepositoryFineGrainedPermission> listRepoFineGrainedPermissions(final String org)
            throws IOException {
        requireFlavor("orgs/list-repo-fine-grained-permissions", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(LIST_REPO_FINE_GRAINED_PERMISSIONS, org), REPOSITORY_FINE_GRAINED_PERMISSION_LIST_TYPE);
    }
}
