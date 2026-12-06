package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class GitHubOrganizationRolesApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final String PARAM_TEAMSLUG = "teamSlug";
    private static final String PARAM_USERNAME = "username";
    private static final PathTemplate LIST_ORG_ROLES = PathTemplate.of("/orgs/{org}/organization-roles");
    private static final PathTemplate REVOKE_ALL_ORG_ROLES_TEAM =
            PathTemplate.of("/orgs/{org}/organization-roles/teams/{team_slug}");
    private static final PathTemplate ASSIGN_TEAM_TO_ORG_ROLE =
            PathTemplate.of("/orgs/{org}/organization-roles/teams/{team_slug}/{role_id}");
    private static final PathTemplate REVOKE_ALL_ORG_ROLES_USER =
            PathTemplate.of("/orgs/{org}/organization-roles/users/{username}");
    private static final PathTemplate ASSIGN_USER_TO_ORG_ROLE =
            PathTemplate.of("/orgs/{org}/organization-roles/users/{username}/{role_id}");
    private static final PathTemplate GET_ORG_ROLE = PathTemplate.of("/orgs/{org}/organization-roles/{role_id}");
    private static final PathTemplate LIST_ORG_ROLE_TEAMS =
            PathTemplate.of("/orgs/{org}/organization-roles/{role_id}/teams");
    private static final PathTemplate LIST_ORG_ROLE_USERS =
            PathTemplate.of("/orgs/{org}/organization-roles/{role_id}/users");
    private static final PathTemplate LIST_ORGANIZATION_FINE_GRAINED_PERMISSIO =
            PathTemplate.of("/orgs/{org}/organization-fine-grained-permissions");
    private static final JsonType<List<GitHubTeamRoleAssignment>> TEAM_ROLE_ASSIGNMENT_LIST_TYPE =
            JsonTypes.listOf(GitHubTeamRoleAssignment.class);
    private static final JsonType<List<GitHubUserRoleAssignment>> USER_ROLE_ASSIGNMENT_LIST_TYPE =
            JsonTypes.listOf(GitHubUserRoleAssignment.class);
    private static final JsonType<List<GitHubOrganizationFineGrainedPermission>>
            ORGANIZATION_FINE_GRAINED_PERMISSION_LIST_TYPE =
                    JsonTypes.listOf(GitHubOrganizationFineGrainedPermission.class);
    private static final GitHubListSpec<GitHubTeamRoleAssignment> TEAM_ROLE_ASSIGNMENT_SPEC =
            GitHubListSpec.pages(TEAM_ROLE_ASSIGNMENT_LIST_TYPE);
    private static final GitHubListSpec<GitHubUserRoleAssignment> USER_ROLE_ASSIGNMENT_SPEC =
            GitHubListSpec.pages(USER_ROLE_ASSIGNMENT_LIST_TYPE);

    public GitHubOrganizationRolesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List org roles ({@code GET /orgs/{org}/organization-roles}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubOrganizationRolesPage listOrgRoles(final String org) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(LIST_ORG_ROLES, org), GitHubOrganizationRolesPage.class);
    }

    /**
     * Revoke all org roles team ({@code DELETE /orgs/{org}/organization-roles/teams/{team_slug}}).
     *
     * @param org the org
     * @param teamSlug the team slug
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void revokeAllOrgRolesTeam(final String org, final String teamSlug) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        caller.send(delete(REVOKE_ALL_ORG_ROLES_TEAM, org, teamSlug));
    }

    /**
     * Assign team to org role ({@code PUT /orgs/{org}/organization-roles/teams/{team_slug}/{role_id}}).
     *
     * @param org the org
     * @param teamSlug the team slug
     * @param roleId the role id
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void assignTeamToOrgRole(final String org, final String teamSlug, final long roleId) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        caller.send(put(ASSIGN_TEAM_TO_ORG_ROLE, org, teamSlug, roleId));
    }

    /**
     * Revoke org role team ({@code DELETE /orgs/{org}/organization-roles/teams/{team_slug}/{role_id}}).
     *
     * @param org the org
     * @param teamSlug the team slug
     * @param roleId the role id
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void revokeOrgRoleTeam(final String org, final String teamSlug, final long roleId) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        caller.send(delete(ASSIGN_TEAM_TO_ORG_ROLE, org, teamSlug, roleId));
    }

    /**
     * Revoke all org roles user ({@code DELETE /orgs/{org}/organization-roles/users/{username}}).
     *
     * @param org the org
     * @param username the username
     * @throws IllegalArgumentException if {@code org} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void revokeAllOrgRolesUser(final String org, final String username) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(delete(REVOKE_ALL_ORG_ROLES_USER, org, username));
    }

    /**
     * Assign user to org role ({@code PUT /orgs/{org}/organization-roles/users/{username}/{role_id}}).
     *
     * @param org the org
     * @param username the username
     * @param roleId the role id
     * @throws IllegalArgumentException if {@code org} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void assignUserToOrgRole(final String org, final String username, final long roleId) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(put(ASSIGN_USER_TO_ORG_ROLE, org, username, roleId));
    }

    /**
     * Revoke org role user ({@code DELETE /orgs/{org}/organization-roles/users/{username}/{role_id}}).
     *
     * @param org the org
     * @param username the username
     * @param roleId the role id
     * @throws IllegalArgumentException if {@code org} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void revokeOrgRoleUser(final String org, final String username, final long roleId) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(delete(ASSIGN_USER_TO_ORG_ROLE, org, username, roleId));
    }

    /**
     * Get org role ({@code GET /orgs/{org}/organization-roles/{role_id}}).
     *
     * @param org the org
     * @param roleId the role id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubOrganizationRole> getOrgRole(final String org, final long roleId) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.find(get(GET_ORG_ROLE, org, roleId), GitHubOrganizationRole.class);
    }

    /**
     * List org role teams ({@code GET /orgs/{org}/organization-roles/{role_id}/teams}).
     *
     * @param org the org
     * @param roleId the role id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubTeamRoleAssignment> listOrgRoleTeams(final String org, final long roleId)
            throws IOException {
        return listOrgRoleTeams(org, roleId, GitHubPageRequest.byPage());
    }

    /**
     * List org role teams ({@code GET /orgs/{org}/organization-roles/{role_id}/teams}).
     *
     * @param org the org
     * @param roleId the role id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubTeamRoleAssignment> listOrgRoleTeams(
            final String org, final long roleId, final GitHubPageRequest request) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, "request");
        return list(LIST_ORG_ROLE_TEAMS, Map.of(), request, TEAM_ROLE_ASSIGNMENT_SPEC, org, roleId);
    }

    /**
     * List org role users ({@code GET /orgs/{org}/organization-roles/{role_id}/users}).
     *
     * @param org the org
     * @param roleId the role id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubUserRoleAssignment> listOrgRoleUsers(final String org, final long roleId)
            throws IOException {
        return listOrgRoleUsers(org, roleId, GitHubPageRequest.byPage());
    }

    /**
     * List org role users ({@code GET /orgs/{org}/organization-roles/{role_id}/users}).
     *
     * @param org the org
     * @param roleId the role id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubUserRoleAssignment> listOrgRoleUsers(
            final String org, final long roleId, final GitHubPageRequest request) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, "request");
        return list(LIST_ORG_ROLE_USERS, Map.of(), request, USER_ROLE_ASSIGNMENT_SPEC, org, roleId);
    }

    /**
     * List organization fine grained permissions ({@code GET /orgs/{org}/organization-fine-grained-permissions}).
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
    public List<GitHubOrganizationFineGrainedPermission> listOrganizationFineGrainedPermissions(final String org)
            throws IOException {
        requireFlavor("orgs/list-organization-fine-grained-permissions", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(
                get(LIST_ORGANIZATION_FINE_GRAINED_PERMISSIO, org), ORGANIZATION_FINE_GRAINED_PERMISSION_LIST_TYPE);
    }

    /**
     * Create custom organization role ({@code POST /orgs/{org}/organization-roles}).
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
    public GitHubOrganizationRole createCustomOrganizationRole(
            final String org, final GitHubCreateCustomOrganizationRolePayload payload) throws IOException {
        requireFlavor("orgs/create-custom-organization-role", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST_ORG_ROLES, org), payload), GitHubOrganizationRole.class);
    }

    /**
     * Patch custom organization role ({@code PATCH /orgs/{org}/organization-roles/{role_id}}).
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
    public GitHubOrganizationRole patchCustomOrganizationRole(
            final String org, final long roleId, final GitHubPatchCustomOrganizationRolePayload payload)
            throws IOException {
        requireFlavor("orgs/patch-custom-organization-role", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(patch(GET_ORG_ROLE, org, roleId), payload), GitHubOrganizationRole.class);
    }

    /**
     * Delete custom organization role ({@code DELETE /orgs/{org}/organization-roles/{role_id}}).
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
    public void deleteCustomOrganizationRole(final String org, final long roleId) throws IOException {
        requireFlavor("orgs/delete-custom-organization-role", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(GET_ORG_ROLE, org, roleId));
    }
}
