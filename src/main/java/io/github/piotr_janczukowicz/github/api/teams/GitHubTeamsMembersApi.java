package io.github.piotr_janczukowicz.github.api.teams;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationInvitation;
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

public final class GitHubTeamsMembersApi extends GitHubResourceApi {
    private static final String SINCE_2020_01_21 = "2020-01-21";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_REQUEST = "request";
    private static final String PARAM_TEAMSLUG = "teamSlug";
    private static final String PARAM_USERNAME = "username";
    private static final PathTemplate LIST_PENDING_INVITATIONS_IN_ORG =
            PathTemplate.of("/orgs/{org}/teams/{team_slug}/invitations");
    private static final PathTemplate LIST_MEMBERS_IN_ORG = PathTemplate.of("/orgs/{org}/teams/{team_slug}/members");
    private static final PathTemplate GET_MEMBERSHIP_FOR_USER_IN_ORG =
            PathTemplate.of("/orgs/{org}/teams/{team_slug}/memberships/{username}");
    private static final PathTemplate LIST_PENDING_INVITATIONS_LEGACY = PathTemplate.of("/teams/{team_id}/invitations");
    private static final PathTemplate LIST_MEMBERS_LEGACY = PathTemplate.of("/teams/{team_id}/members");
    private static final PathTemplate GET_MEMBER_LEGACY = PathTemplate.of("/teams/{team_id}/members/{username}");
    private static final PathTemplate GET_MEMBERSHIP_FOR_USER_LEGACY =
            PathTemplate.of("/teams/{team_id}/memberships/{username}");
    private static final JsonType<List<GitHubOrganizationInvitation>> ORGANIZATION_INVITATION_LIST_TYPE =
            JsonTypes.listOf(GitHubOrganizationInvitation.class);
    private static final JsonType<List<GitHubTeamMember>> TEAM_MEMBER_LIST_TYPE =
            JsonTypes.listOf(GitHubTeamMember.class);
    private static final GitHubListSpec<GitHubOrganizationInvitation> ORGANIZATION_INVITATION_SPEC =
            GitHubListSpec.pages(ORGANIZATION_INVITATION_LIST_TYPE);
    private static final GitHubListSpec<GitHubTeamMember> TEAM_MEMBER_SPEC =
            GitHubListSpec.pages(TEAM_MEMBER_LIST_TYPE);

    public GitHubTeamsMembersApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List pending invitations in org ({@code GET /orgs/{org}/teams/{team_slug}/invitations}).
     *
     * @param org the org
     * @param teamSlug the team slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubOrganizationInvitation> listPendingInvitationsInOrg(final String org, final String teamSlug)
            throws IOException {
        return listPendingInvitationsInOrg(org, teamSlug, GitHubPageRequest.byPage());
    }

    /**
     * List pending invitations in org ({@code GET /orgs/{org}/teams/{team_slug}/invitations}).
     *
     * @param org the org
     * @param teamSlug the team slug
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubOrganizationInvitation> listPendingInvitationsInOrg(
            final String org, final String teamSlug, final GitHubPageRequest request) throws IOException {
        requireFlavor("teams/list-pending-invitations-in-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_PENDING_INVITATIONS_IN_ORG, Map.of(), request, ORGANIZATION_INVITATION_SPEC, org, teamSlug);
    }

    /**
     * List members in org ({@code GET /orgs/{org}/teams/{team_slug}/members}).
     *
     * @param org the org
     * @param teamSlug the team slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubTeamMember> listMembersInOrg(final String org, final String teamSlug) throws IOException {
        return listMembersInOrg(org, teamSlug, GitHubListTeamMembersFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List members in org ({@code GET /orgs/{org}/teams/{team_slug}/members}).
     *
     * @param org the org
     * @param teamSlug the team slug
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubTeamMember> listMembersInOrg(
            final String org, final String teamSlug, final GitHubPageRequest request) throws IOException {
        return listMembersInOrg(org, teamSlug, GitHubListTeamMembersFilter.empty(), request);
    }

    /**
     * List members in org ({@code GET /orgs/{org}/teams/{team_slug}/members}).
     *
     * @param org the org
     * @param teamSlug the team slug
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubTeamMember> listMembersInOrg(
            final String org, final String teamSlug, final GitHubListTeamMembersFilter filter) throws IOException {
        return listMembersInOrg(org, teamSlug, filter, GitHubPageRequest.byPage());
    }

    /**
     * List members in org ({@code GET /orgs/{org}/teams/{team_slug}/members}).
     *
     * @param org the org
     * @param teamSlug the team slug
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubTeamMember> listMembersInOrg(
            final String org,
            final String teamSlug,
            final GitHubListTeamMembersFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        requireNonNull(filter, "filter");
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_MEMBERS_IN_ORG, filter.toQueryParameters(), request, TEAM_MEMBER_SPEC, org, teamSlug);
    }

    /**
     * Get membership for user in org ({@code GET /orgs/{org}/teams/{team_slug}/memberships/{username}}).
     *
     * @param org the org
     * @param teamSlug the team slug
     * @param username the username
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org}, {@code teamSlug} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubTeamMembership> getMembershipForUserInOrg(
            final String org, final String teamSlug, final String username) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        requireNotBlank(username, PARAM_USERNAME);
        return caller.find(get(GET_MEMBERSHIP_FOR_USER_IN_ORG, org, teamSlug, username), GitHubTeamMembership.class);
    }

    /**
     * Add or update membership for user in org ({@code PUT /orgs/{org}/teams/{team_slug}/memberships/{username}}).
     *
     * @param org the org
     * @param teamSlug the team slug
     * @param username the username
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org}, {@code teamSlug} or {@code username} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubTeamMembership addOrUpdateMembershipForUserInOrg(
            final String org,
            final String teamSlug,
            final String username,
            final GitHubUpsertTeamMembershipPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(GET_MEMBERSHIP_FOR_USER_IN_ORG, org, teamSlug, username), payload),
                GitHubTeamMembership.class);
    }

    /**
     * Add or update membership for user in org ({@code PUT /orgs/{org}/teams/{team_slug}/memberships/{username}}).
     *
     * @param org the org
     * @param teamSlug the team slug
     * @param username the username
     * @return the resource
     * @throws IllegalArgumentException if {@code org}, {@code teamSlug} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubTeamMembership addOrUpdateMembershipForUserInOrg(
            final String org, final String teamSlug, final String username) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        requireNotBlank(username, PARAM_USERNAME);
        return caller.fetch(put(GET_MEMBERSHIP_FOR_USER_IN_ORG, org, teamSlug, username), GitHubTeamMembership.class);
    }

    /**
     * Remove membership for user in org ({@code DELETE /orgs/{org}/teams/{team_slug}/memberships/{username}}).
     *
     * @param org the org
     * @param teamSlug the team slug
     * @param username the username
     * @throws IllegalArgumentException if {@code org}, {@code teamSlug} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void removeMembershipForUserInOrg(final String org, final String teamSlug, final String username)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(delete(GET_MEMBERSHIP_FOR_USER_IN_ORG, org, teamSlug, username));
    }

    /**
     * List pending invitations legacy ({@code GET /teams/{team_id}/invitations}).
     *
     * @param teamId the team id
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @Deprecated(since = SINCE_2020_01_21)
    public GitHubPage<GitHubOrganizationInvitation> listPendingInvitationsLegacy(final long teamId) throws IOException {
        return listPendingInvitationsLegacy(teamId, GitHubPageRequest.byPage());
    }

    /**
     * List pending invitations legacy ({@code GET /teams/{team_id}/invitations}).
     *
     * @param teamId the team id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @Deprecated(since = SINCE_2020_01_21)
    public GitHubPage<GitHubOrganizationInvitation> listPendingInvitationsLegacy(
            final long teamId, final GitHubPageRequest request) throws IOException {
        requireFlavor("teams/list-pending-invitations-legacy", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_PENDING_INVITATIONS_LEGACY, Map.of(), request, ORGANIZATION_INVITATION_SPEC, teamId);
    }

    /**
     * List members legacy ({@code GET /teams/{team_id}/members}).
     *
     * @param teamId the team id
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = SINCE_2020_01_21)
    public GitHubPage<GitHubTeamMember> listMembersLegacy(final long teamId) throws IOException {
        return listMembersLegacy(teamId, GitHubListTeamMembersFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List members legacy ({@code GET /teams/{team_id}/members}).
     *
     * @param teamId the team id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = SINCE_2020_01_21)
    public GitHubPage<GitHubTeamMember> listMembersLegacy(final long teamId, final GitHubPageRequest request)
            throws IOException {
        return listMembersLegacy(teamId, GitHubListTeamMembersFilter.empty(), request);
    }

    /**
     * List members legacy ({@code GET /teams/{team_id}/members}).
     *
     * @param teamId the team id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = SINCE_2020_01_21)
    public GitHubPage<GitHubTeamMember> listMembersLegacy(final long teamId, final GitHubListTeamMembersFilter filter)
            throws IOException {
        return listMembersLegacy(teamId, filter, GitHubPageRequest.byPage());
    }

    /**
     * List members legacy ({@code GET /teams/{team_id}/members}).
     *
     * @param teamId the team id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = SINCE_2020_01_21)
    public GitHubPage<GitHubTeamMember> listMembersLegacy(
            final long teamId, final GitHubListTeamMembersFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNonNull(filter, "filter");
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_MEMBERS_LEGACY, filter.toQueryParameters(), request, TEAM_MEMBER_SPEC, teamId);
    }

    /**
     * Get member legacy ({@code GET /teams/{team_id}/members/{username}}).
     *
     * @param teamId the team id
     * @param username the username
     * @return whether the resource exists
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = SINCE_2020_01_21)
    public boolean getMemberLegacy(final long teamId, final String username) throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        return caller.exists(get(GET_MEMBER_LEGACY, teamId, username));
    }

    /**
     * Add member legacy ({@code PUT /teams/{team_id}/members/{username}}).
     *
     * @param teamId the team id
     * @param username the username
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = SINCE_2020_01_21)
    public void addMemberLegacy(final long teamId, final String username) throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(put(GET_MEMBER_LEGACY, teamId, username));
    }

    /**
     * Remove member legacy ({@code DELETE /teams/{team_id}/members/{username}}).
     *
     * @param teamId the team id
     * @param username the username
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = SINCE_2020_01_21)
    public void removeMemberLegacy(final long teamId, final String username) throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(delete(GET_MEMBER_LEGACY, teamId, username));
    }

    /**
     * Get membership for user legacy ({@code GET /teams/{team_id}/memberships/{username}}).
     *
     * @param teamId the team id
     * @param username the username
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = SINCE_2020_01_21)
    public Optional<GitHubTeamMembership> getMembershipForUserLegacy(final long teamId, final String username)
            throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        return caller.find(get(GET_MEMBERSHIP_FOR_USER_LEGACY, teamId, username), GitHubTeamMembership.class);
    }

    /**
     * Add or update membership for user legacy ({@code PUT /teams/{team_id}/memberships/{username}}).
     *
     * @param teamId the team id
     * @param username the username
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = SINCE_2020_01_21)
    public GitHubTeamMembership addOrUpdateMembershipForUserLegacy(
            final long teamId, final String username, final GitHubUpsertTeamMembershipPayload payload)
            throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(GET_MEMBERSHIP_FOR_USER_LEGACY, teamId, username), payload),
                GitHubTeamMembership.class);
    }

    /**
     * Add or update membership for user legacy ({@code PUT /teams/{team_id}/memberships/{username}}).
     *
     * @param teamId the team id
     * @param username the username
     * @return the resource
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = SINCE_2020_01_21)
    public GitHubTeamMembership addOrUpdateMembershipForUserLegacy(final long teamId, final String username)
            throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        return caller.fetch(put(GET_MEMBERSHIP_FOR_USER_LEGACY, teamId, username), GitHubTeamMembership.class);
    }

    /**
     * Remove membership for user legacy ({@code DELETE /teams/{team_id}/memberships/{username}}).
     *
     * @param teamId the team id
     * @param username the username
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = SINCE_2020_01_21)
    public void removeMembershipForUserLegacy(final long teamId, final String username) throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(delete(GET_MEMBERSHIP_FOR_USER_LEGACY, teamId, username));
    }
}
