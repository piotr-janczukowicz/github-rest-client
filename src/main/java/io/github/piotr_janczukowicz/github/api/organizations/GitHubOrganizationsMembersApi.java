package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationInvitation;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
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

public final class GitHubOrganizationsMembersApi extends GitHubResourceApi {
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REQUEST = "request";
    private static final String PARAM_USERNAME = "username";
    private static final PathTemplate LIST_FAILED_INVITATIONS = PathTemplate.of("/orgs/{org}/failed_invitations");
    private static final PathTemplate LIST_PENDING_INVITATIONS = PathTemplate.of("/orgs/{org}/invitations");
    private static final PathTemplate CANCEL_INVITATION = PathTemplate.of("/orgs/{org}/invitations/{invitation_id}");
    private static final PathTemplate LIST_INVITATION_TEAMS =
            PathTemplate.of("/orgs/{org}/invitations/{invitation_id}/teams");
    private static final PathTemplate LIST_MEMBERS = PathTemplate.of("/orgs/{org}/members");
    private static final PathTemplate CHECK_MEMBERSHIP_FOR_USER = PathTemplate.of("/orgs/{org}/members/{username}");
    private static final PathTemplate GET_MEMBERSHIP_FOR_USER = PathTemplate.of("/orgs/{org}/memberships/{username}");
    private static final PathTemplate LIST_PUBLIC_MEMBERS = PathTemplate.of("/orgs/{org}/public_members");
    private static final PathTemplate CHECK_PUBLIC_MEMBERSHIP_FOR_USER =
            PathTemplate.of("/orgs/{org}/public_members/{username}");
    private static final PathTemplate LIST_MEMBERSHIPS_FOR_AUTHENTICATED_USER =
            PathTemplate.of("/user/memberships/orgs");
    private static final PathTemplate GET_MEMBERSHIP_FOR_AUTHENTICATED_USER =
            PathTemplate.of("/user/memberships/orgs/{org}");
    private static final JsonType<List<GitHubOrganizationInvitation>> ORGANIZATION_INVITATION_LIST_TYPE =
            JsonTypes.listOf(GitHubOrganizationInvitation.class);
    private static final JsonType<List<GitHubTeam>> TEAM_LIST_TYPE = JsonTypes.listOf(GitHubTeam.class);
    private static final JsonType<List<GitHubSimpleUser>> SIMPLE_USER_LIST_TYPE =
            JsonTypes.listOf(GitHubSimpleUser.class);
    private static final JsonType<List<GitHubOrgMembership>> ORG_MEMBERSHIP_LIST_TYPE =
            JsonTypes.listOf(GitHubOrgMembership.class);
    private static final GitHubListSpec<GitHubOrganizationInvitation> ORGANIZATION_INVITATION_SPEC =
            GitHubListSpec.pages(ORGANIZATION_INVITATION_LIST_TYPE);
    private static final GitHubListSpec<GitHubTeam> TEAM_SPEC = GitHubListSpec.pages(TEAM_LIST_TYPE);
    private static final GitHubListSpec<GitHubSimpleUser> SIMPLE_USER_SPEC =
            GitHubListSpec.pages(SIMPLE_USER_LIST_TYPE);
    private static final GitHubListSpec<GitHubOrgMembership> ORG_MEMBERSHIP_SPEC =
            GitHubListSpec.pages(ORG_MEMBERSHIP_LIST_TYPE);

    public GitHubOrganizationsMembersApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List failed invitations ({@code GET /orgs/{org}/failed_invitations}).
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
    public GitHubPage<GitHubOrganizationInvitation> listFailedInvitations(final String org) throws IOException {
        return listFailedInvitations(org, GitHubPageRequest.byPage());
    }

    /**
     * List failed invitations ({@code GET /orgs/{org}/failed_invitations}).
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
    public GitHubPage<GitHubOrganizationInvitation> listFailedInvitations(
            final String org, final GitHubPageRequest request) throws IOException {
        requireFlavor("orgs/list-failed-invitations", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_FAILED_INVITATIONS, Map.of(), request, ORGANIZATION_INVITATION_SPEC, org);
    }

    /**
     * List pending invitations ({@code GET /orgs/{org}/invitations}).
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
    public GitHubPage<GitHubOrganizationInvitation> listPendingInvitations(final String org) throws IOException {
        return listPendingInvitations(
                org, GitHubOrganizationsPendingInvitationsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List pending invitations ({@code GET /orgs/{org}/invitations}).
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
    public GitHubPage<GitHubOrganizationInvitation> listPendingInvitations(
            final String org, final GitHubPageRequest request) throws IOException {
        return listPendingInvitations(org, GitHubOrganizationsPendingInvitationsFilter.empty(), request);
    }

    /**
     * List pending invitations ({@code GET /orgs/{org}/invitations}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubOrganizationInvitation> listPendingInvitations(
            final String org, final GitHubOrganizationsPendingInvitationsFilter filter) throws IOException {
        return listPendingInvitations(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * List pending invitations ({@code GET /orgs/{org}/invitations}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubOrganizationInvitation> listPendingInvitations(
            final String org, final GitHubOrganizationsPendingInvitationsFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("orgs/list-pending-invitations", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_PENDING_INVITATIONS, filter.toQueryParameters(), request, ORGANIZATION_INVITATION_SPEC, org);
    }

    /**
     * Create invitation ({@code POST /orgs/{org}/invitations}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubOrganizationInvitation createInvitation(
            final String org, final GitHubCreateOrganizationInvitationPayload payload) throws IOException {
        requireFlavor("orgs/create-invitation", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_PENDING_INVITATIONS, org), payload), GitHubOrganizationInvitation.class);
    }

    /**
     * Create invitation ({@code POST /orgs/{org}/invitations}).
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
    public GitHubOrganizationInvitation createInvitation(final String org) throws IOException {
        requireFlavor("orgs/create-invitation", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(post(LIST_PENDING_INVITATIONS, org), GitHubOrganizationInvitation.class);
    }

    /**
     * Cancel invitation ({@code DELETE /orgs/{org}/invitations/{invitation_id}}).
     *
     * @param org the org
     * @param invitationId the invitation id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void cancelInvitation(final String org, final long invitationId) throws IOException {
        requireFlavor("orgs/cancel-invitation", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(CANCEL_INVITATION, org, invitationId));
    }

    /**
     * List invitation teams ({@code GET /orgs/{org}/invitations/{invitation_id}/teams}).
     *
     * @param org the org
     * @param invitationId the invitation id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubTeam> listInvitationTeams(final String org, final long invitationId) throws IOException {
        return listInvitationTeams(org, invitationId, GitHubPageRequest.byPage());
    }

    /**
     * List invitation teams ({@code GET /orgs/{org}/invitations/{invitation_id}/teams}).
     *
     * @param org the org
     * @param invitationId the invitation id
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
    public GitHubPage<GitHubTeam> listInvitationTeams(
            final String org, final long invitationId, final GitHubPageRequest request) throws IOException {
        requireFlavor("orgs/list-invitation-teams", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_INVITATION_TEAMS, Map.of(), request, TEAM_SPEC, org, invitationId);
    }

    /**
     * List members ({@code GET /orgs/{org}/members}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleUser> listMembers(final String org) throws IOException {
        return listMembers(org, GitHubOrganizationsMembersFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List members ({@code GET /orgs/{org}/members}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleUser> listMembers(final String org, final GitHubPageRequest request)
            throws IOException {
        return listMembers(org, GitHubOrganizationsMembersFilter.empty(), request);
    }

    /**
     * List members ({@code GET /orgs/{org}/members}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleUser> listMembers(final String org, final GitHubOrganizationsMembersFilter filter)
            throws IOException {
        return listMembers(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * List members ({@code GET /orgs/{org}/members}).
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
    public GitHubPage<GitHubSimpleUser> listMembers(
            final String org, final GitHubOrganizationsMembersFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_MEMBERS, filter.toQueryParameters(), request, SIMPLE_USER_SPEC, org);
    }

    /**
     * Check membership for user ({@code GET /orgs/{org}/members/{username}}).
     *
     * @param org the org
     * @param username the username
     * @return whether the resource exists
     * @throws IllegalArgumentException if {@code org} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public boolean checkMembershipForUser(final String org, final String username) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(username, PARAM_USERNAME);
        return caller.exists(get(CHECK_MEMBERSHIP_FOR_USER, org, username));
    }

    /**
     * Remove member ({@code DELETE /orgs/{org}/members/{username}}).
     *
     * @param org the org
     * @param username the username
     * @throws IllegalArgumentException if {@code org} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void removeMember(final String org, final String username) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(delete(CHECK_MEMBERSHIP_FOR_USER, org, username));
    }

    /**
     * Get membership for user ({@code GET /orgs/{org}/memberships/{username}}).
     *
     * @param org the org
     * @param username the username
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubOrgMembership> getMembershipForUser(final String org, final String username)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(username, PARAM_USERNAME);
        return caller.find(get(GET_MEMBERSHIP_FOR_USER, org, username), GitHubOrgMembership.class);
    }

    /**
     * Set membership for user ({@code PUT /orgs/{org}/memberships/{username}}).
     *
     * @param org the org
     * @param username the username
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} or {@code username} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @SuppressWarnings("PMD.LinguisticNaming")
    public GitHubOrgMembership setMembershipForUser(
            final String org, final String username, final GitHubSetOrganizationMembershipPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_MEMBERSHIP_FOR_USER, org, username), payload), GitHubOrgMembership.class);
    }

    /**
     * Set membership for user ({@code PUT /orgs/{org}/memberships/{username}}).
     *
     * @param org the org
     * @param username the username
     * @return the resource
     * @throws IllegalArgumentException if {@code org} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @SuppressWarnings("PMD.LinguisticNaming")
    public GitHubOrgMembership setMembershipForUser(final String org, final String username) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(username, PARAM_USERNAME);
        return caller.fetch(put(GET_MEMBERSHIP_FOR_USER, org, username), GitHubOrgMembership.class);
    }

    /**
     * Remove membership for user ({@code DELETE /orgs/{org}/memberships/{username}}).
     *
     * @param org the org
     * @param username the username
     * @throws IllegalArgumentException if {@code org} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void removeMembershipForUser(final String org, final String username) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(delete(GET_MEMBERSHIP_FOR_USER, org, username));
    }

    /**
     * List public members ({@code GET /orgs/{org}/public_members}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleUser> listPublicMembers(final String org) throws IOException {
        return listPublicMembers(org, GitHubPageRequest.byPage());
    }

    /**
     * List public members ({@code GET /orgs/{org}/public_members}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleUser> listPublicMembers(final String org, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_PUBLIC_MEMBERS, Map.of(), request, SIMPLE_USER_SPEC, org);
    }

    /**
     * Check public membership for user ({@code GET /orgs/{org}/public_members/{username}}).
     *
     * @param org the org
     * @param username the username
     * @return whether the resource exists
     * @throws IllegalArgumentException if {@code org} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public boolean checkPublicMembershipForUser(final String org, final String username) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(username, PARAM_USERNAME);
        return caller.exists(get(CHECK_PUBLIC_MEMBERSHIP_FOR_USER, org, username));
    }

    /**
     * Set public membership for authenticated user ({@code PUT /orgs/{org}/public_members/{username}}).
     *
     * @param org the org
     * @param username the username
     * @throws IllegalArgumentException if {@code org} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setPublicMembershipForAuthenticatedUser(final String org, final String username) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(put(CHECK_PUBLIC_MEMBERSHIP_FOR_USER, org, username));
    }

    /**
     * Remove public membership for authenticated user ({@code DELETE /orgs/{org}/public_members/{username}}).
     *
     * @param org the org
     * @param username the username
     * @throws IllegalArgumentException if {@code org} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void removePublicMembershipForAuthenticatedUser(final String org, final String username) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(delete(CHECK_PUBLIC_MEMBERSHIP_FOR_USER, org, username));
    }

    /**
     * List memberships for authenticated user ({@code GET /user/memberships/orgs}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrgMembership> listMembershipsForAuthenticatedUser() throws IOException {
        return listMembershipsForAuthenticatedUser(
                GitHubOrganizationsAuthenticatedMembershipsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List memberships for authenticated user ({@code GET /user/memberships/orgs}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrgMembership> listMembershipsForAuthenticatedUser(final GitHubPageRequest request)
            throws IOException {
        return listMembershipsForAuthenticatedUser(GitHubOrganizationsAuthenticatedMembershipsFilter.empty(), request);
    }

    /**
     * List memberships for authenticated user ({@code GET /user/memberships/orgs}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrgMembership> listMembershipsForAuthenticatedUser(
            final GitHubOrganizationsAuthenticatedMembershipsFilter filter) throws IOException {
        return listMembershipsForAuthenticatedUser(filter, GitHubPageRequest.byPage());
    }

    /**
     * List memberships for authenticated user ({@code GET /user/memberships/orgs}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrgMembership> listMembershipsForAuthenticatedUser(
            final GitHubOrganizationsAuthenticatedMembershipsFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_MEMBERSHIPS_FOR_AUTHENTICATED_USER, filter.toQueryParameters(), request, ORG_MEMBERSHIP_SPEC);
    }

    /**
     * Get membership for authenticated user ({@code GET /user/memberships/orgs/{org}}).
     *
     * @param org the org
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubOrgMembership> getMembershipForAuthenticatedUser(final String org) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.find(get(GET_MEMBERSHIP_FOR_AUTHENTICATED_USER, org), GitHubOrgMembership.class);
    }

    /**
     * Update membership for authenticated user ({@code PATCH /user/memberships/orgs/{org}}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubOrgMembership updateMembershipForAuthenticatedUser(
            final String org, final GitHubUpdateAuthenticatedOrganizationMembershipPayload payload) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_MEMBERSHIP_FOR_AUTHENTICATED_USER, org), payload), GitHubOrgMembership.class);
    }
}
