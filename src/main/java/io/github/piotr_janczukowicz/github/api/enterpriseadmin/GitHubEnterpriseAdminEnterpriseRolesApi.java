package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnterpriseTeam;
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

public final class GitHubEnterpriseAdminEnterpriseRolesApi extends GitHubResourceApi {
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_TEAMSLUG = "teamSlug";
    private static final String PARAM_USERNAME = "username";
    private static final PathTemplate LIST_ENTERPRISE_ROLES =
            PathTemplate.of("/enterprises/{enterprise}/enterprise-roles");
    private static final PathTemplate REVOKE_ALL_ENTERPRISE_ROLES_TEAM =
            PathTemplate.of("/enterprises/{enterprise}/enterprise-roles/teams/{team_slug}");
    private static final PathTemplate ASSIGN_TEAM_TO_ENTERPRISE_ROLE =
            PathTemplate.of("/enterprises/{enterprise}/enterprise-roles/teams/{team_slug}/{role_id}");
    private static final PathTemplate REMOVE_ALL_ENTERPRISE_ROLES_FROM_USER =
            PathTemplate.of("/enterprises/{enterprise}/enterprise-roles/users/{username}");
    private static final PathTemplate ASSIGN_ENTERPRISE_ROLE_TO_USER =
            PathTemplate.of("/enterprises/{enterprise}/enterprise-roles/users/{username}/{role_id}");
    private static final PathTemplate GET_ENTERPRISE_ROLE =
            PathTemplate.of("/enterprises/{enterprise}/enterprise-roles/{role_id}");
    private static final PathTemplate LIST_ENTERPRISE_ROLE_TEAMS =
            PathTemplate.of("/enterprises/{enterprise}/enterprise-roles/{role_id}/teams");
    private static final PathTemplate LIST_ENTERPRISE_ROLE_USERS =
            PathTemplate.of("/enterprises/{enterprise}/enterprise-roles/{role_id}/users");
    private static final JsonType<List<GitHubEnterpriseTeam>> ENTERPRISE_TEAM_LIST_TYPE =
            JsonTypes.listOf(GitHubEnterpriseTeam.class);
    private static final JsonType<List<GitHubEnterpriseUserRoleAssignment>> ENTERPRISE_USER_ROLE_ASSIGNMENT_LIST_TYPE =
            JsonTypes.listOf(GitHubEnterpriseUserRoleAssignment.class);
    private static final GitHubListSpec<GitHubEnterpriseTeam> ENTERPRISE_TEAM_SPEC =
            GitHubListSpec.pages(ENTERPRISE_TEAM_LIST_TYPE);
    private static final GitHubListSpec<GitHubEnterpriseUserRoleAssignment> ENTERPRISE_USER_ROLE_ASSIGNMENT_SPEC =
            GitHubListSpec.pages(ENTERPRISE_USER_ROLE_ASSIGNMENT_LIST_TYPE);

    public GitHubEnterpriseAdminEnterpriseRolesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List enterprise roles ({@code GET /enterprises/{enterprise}/enterprise-roles}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubEnterpriseRoleList listEnterpriseRoles(final String enterprise) throws IOException {
        requireFlavor("enterprise-admin/list-enterprise-roles", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(get(LIST_ENTERPRISE_ROLES, enterprise), GitHubEnterpriseRoleList.class);
    }

    /**
     * Revoke all enterprise roles team ({@code DELETE /enterprises/{enterprise}/enterprise-roles/teams/{team_slug}}).
     *
     * @param enterprise the enterprise
     * @param teamSlug the team slug
     * @throws IllegalArgumentException if {@code enterprise} or {@code teamSlug} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public void revokeAllEnterpriseRolesTeam(final String enterprise, final String teamSlug) throws IOException {
        requireFlavor("enterprise-admin/revoke-all-enterprise-roles-team", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        caller.send(delete(REVOKE_ALL_ENTERPRISE_ROLES_TEAM, enterprise, teamSlug));
    }

    /**
     * Assign team to enterprise role ({@code PUT
     * /enterprises/{enterprise}/enterprise-roles/teams/{team_slug}/{role_id}}).
     *
     * @param enterprise the enterprise
     * @param teamSlug the team slug
     * @param roleId the role id
     * @throws IllegalArgumentException if {@code enterprise} or {@code teamSlug} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public void assignTeamToEnterpriseRole(final String enterprise, final String teamSlug, final long roleId)
            throws IOException {
        requireFlavor("enterprise-admin/assign-team-to-enterprise-role", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        caller.send(put(ASSIGN_TEAM_TO_ENTERPRISE_ROLE, enterprise, teamSlug, roleId));
    }

    /**
     * Revoke enterprise role team ({@code DELETE
     * /enterprises/{enterprise}/enterprise-roles/teams/{team_slug}/{role_id}}).
     *
     * @param enterprise the enterprise
     * @param teamSlug the team slug
     * @param roleId the role id
     * @throws IllegalArgumentException if {@code enterprise} or {@code teamSlug} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public void revokeEnterpriseRoleTeam(final String enterprise, final String teamSlug, final long roleId)
            throws IOException {
        requireFlavor("enterprise-admin/revoke-enterprise-role-team", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        caller.send(delete(ASSIGN_TEAM_TO_ENTERPRISE_ROLE, enterprise, teamSlug, roleId));
    }

    /**
     * Remove all enterprise roles from user ({@code DELETE
     * /enterprises/{enterprise}/enterprise-roles/users/{username}}).
     *
     * @param enterprise the enterprise
     * @param username the username
     * @throws IllegalArgumentException if {@code enterprise} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public void removeAllEnterpriseRolesFromUser(final String enterprise, final String username) throws IOException {
        requireFlavor("enterprise-admin/remove-all-enterprise-roles-from-user", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(delete(REMOVE_ALL_ENTERPRISE_ROLES_FROM_USER, enterprise, username));
    }

    /**
     * Assign enterprise role to user ({@code PUT
     * /enterprises/{enterprise}/enterprise-roles/users/{username}/{role_id}}).
     *
     * @param enterprise the enterprise
     * @param username the username
     * @param roleId the role id
     * @throws IllegalArgumentException if {@code enterprise} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public void assignEnterpriseRoleToUser(final String enterprise, final String username, final long roleId)
            throws IOException {
        requireFlavor("enterprise-admin/assign-enterprise-role-to-user", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(put(ASSIGN_ENTERPRISE_ROLE_TO_USER, enterprise, username, roleId));
    }

    /**
     * Remove enterprise user role assignment ({@code DELETE
     * /enterprises/{enterprise}/enterprise-roles/users/{username}/{role_id}}).
     *
     * @param enterprise the enterprise
     * @param username the username
     * @param roleId the role id
     * @throws IllegalArgumentException if {@code enterprise} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public void removeEnterpriseUserRoleAssignment(final String enterprise, final String username, final long roleId)
            throws IOException {
        requireFlavor("enterprise-admin/remove-enterprise-user-role-assignment", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(delete(ASSIGN_ENTERPRISE_ROLE_TO_USER, enterprise, username, roleId));
    }

    /**
     * Get enterprise role ({@code GET /enterprises/{enterprise}/enterprise-roles/{role_id}}).
     *
     * @param enterprise the enterprise
     * @param roleId the role id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Optional<GitHubEnterpriseRole> getEnterpriseRole(final String enterprise, final long roleId)
            throws IOException {
        requireFlavor("enterprise-admin/get-enterprise-role", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.find(get(GET_ENTERPRISE_ROLE, enterprise, roleId), GitHubEnterpriseRole.class);
    }

    /**
     * List enterprise role teams ({@code GET /enterprises/{enterprise}/enterprise-roles/{role_id}/teams}).
     *
     * @param enterprise the enterprise
     * @param roleId the role id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubEnterpriseTeam> listEnterpriseRoleTeams(final String enterprise, final long roleId)
            throws IOException {
        return listEnterpriseRoleTeams(enterprise, roleId, GitHubPageRequest.byPage());
    }

    /**
     * List enterprise role teams ({@code GET /enterprises/{enterprise}/enterprise-roles/{role_id}/teams}).
     *
     * @param enterprise the enterprise
     * @param roleId the role id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubEnterpriseTeam> listEnterpriseRoleTeams(
            final String enterprise, final long roleId, final GitHubPageRequest request) throws IOException {
        requireFlavor("enterprise-admin/list-enterprise-role-teams", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(request, "request");
        return list(LIST_ENTERPRISE_ROLE_TEAMS, Map.of(), request, ENTERPRISE_TEAM_SPEC, enterprise, roleId);
    }

    /**
     * List enterprise role users ({@code GET /enterprises/{enterprise}/enterprise-roles/{role_id}/users}).
     *
     * @param enterprise the enterprise
     * @param roleId the role id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubEnterpriseUserRoleAssignment> listEnterpriseRoleUsers(
            final String enterprise, final long roleId) throws IOException {
        return listEnterpriseRoleUsers(enterprise, roleId, GitHubPageRequest.byPage());
    }

    /**
     * List enterprise role users ({@code GET /enterprises/{enterprise}/enterprise-roles/{role_id}/users}).
     *
     * @param enterprise the enterprise
     * @param roleId the role id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubEnterpriseUserRoleAssignment> listEnterpriseRoleUsers(
            final String enterprise, final long roleId, final GitHubPageRequest request) throws IOException {
        requireFlavor("enterprise-admin/list-enterprise-role-users", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(request, "request");
        return list(
                LIST_ENTERPRISE_ROLE_USERS,
                Map.of(),
                request,
                ENTERPRISE_USER_ROLE_ASSIGNMENT_SPEC,
                enterprise,
                roleId);
    }
}
