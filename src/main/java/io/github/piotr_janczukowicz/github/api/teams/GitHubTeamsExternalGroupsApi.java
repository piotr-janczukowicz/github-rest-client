package io.github.piotr_janczukowicz.github.api.teams;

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
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKind;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;
import java.util.Set;

public final class GitHubTeamsExternalGroupsApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final String PARAM_TEAMSLUG = "teamSlug";
    private static final PathTemplate EXTERNAL_IDP_GROUP_INFO_FOR_ORG =
            PathTemplate.of("/orgs/{org}/external-group/{group_id}");
    private static final PathTemplate LIST_EXTERNAL_IDP_GROUPS_FOR_ORG = PathTemplate.of("/orgs/{org}/external-groups");
    private static final PathTemplate LIST_LINKED_EXTERNAL_IDP_GROUPS_TO_TEAM =
            PathTemplate.of("/orgs/{org}/teams/{team_slug}/external-groups");
    private static final GitHubListSpec<GitHubExternalGroupsGroup> EXTERNAL_GROUPS_SPEC = GitHubListSpec.wrapped(
            Set.of(GitHubPageRequestKind.PAGE), GitHubExternalGroups.class, GitHubExternalGroups::groups, null);

    public GitHubTeamsExternalGroupsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * External idp group info for org ({@code GET /orgs/{org}/external-group/{group_id}}).
     *
     * @param org the org
     * @param groupId the group id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public Optional<GitHubExternalGroup> externalIdpGroupInfoForOrg(final String org, final long groupId)
            throws IOException {
        return externalIdpGroupInfoForOrg(org, groupId, GitHubPageRequest.none());
    }

    /**
     * External idp group info for org ({@code GET /orgs/{org}/external-group/{group_id}}).
     *
     * @param org the org
     * @param groupId the group id
     * @param request the page to start at
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public Optional<GitHubExternalGroup> externalIdpGroupInfoForOrg(
            final String org, final long groupId, final GitHubPageRequest request) throws IOException {
        requireFlavor("teams/external-idp-group-info-for-org", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, "request");
        return caller.find(
                caller.pageParameters(
                        get(EXTERNAL_IDP_GROUP_INFO_FOR_ORG, org, groupId),
                        request,
                        Set.of(GitHubPageRequestKind.PAGE)),
                GitHubExternalGroup.class);
    }

    /**
     * List external idp groups for org ({@code GET /orgs/{org}/external-groups}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubExternalGroupsGroup> listExternalIdpGroupsForOrg(final String org) throws IOException {
        return listExternalIdpGroupsForOrg(
                org, GitHubListExternalIdpGroupsForOrgFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List external idp groups for org ({@code GET /orgs/{org}/external-groups}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubExternalGroupsGroup> listExternalIdpGroupsForOrg(
            final String org, final GitHubPageRequest request) throws IOException {
        return listExternalIdpGroupsForOrg(org, GitHubListExternalIdpGroupsForOrgFilter.empty(), request);
    }

    /**
     * List external idp groups for org ({@code GET /orgs/{org}/external-groups}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubExternalGroupsGroup> listExternalIdpGroupsForOrg(
            final String org, final GitHubListExternalIdpGroupsForOrgFilter filter) throws IOException {
        return listExternalIdpGroupsForOrg(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * List external idp groups for org ({@code GET /orgs/{org}/external-groups}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubExternalGroupsGroup> listExternalIdpGroupsForOrg(
            final String org, final GitHubListExternalIdpGroupsForOrgFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("teams/list-external-idp-groups-for-org", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(LIST_EXTERNAL_IDP_GROUPS_FOR_ORG, filter.toQueryParameters(), request, EXTERNAL_GROUPS_SPEC, org);
    }

    /**
     * List linked external idp groups to team for org ({@code GET /orgs/{org}/teams/{team_slug}/external-groups}).
     *
     * @param org the org
     * @param teamSlug the team slug
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public Optional<GitHubExternalGroups> listLinkedExternalIdpGroupsToTeamForOrg(
            final String org, final String teamSlug) throws IOException {
        requireFlavor("teams/list-linked-external-idp-groups-to-team-for-org", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        return caller.find(get(LIST_LINKED_EXTERNAL_IDP_GROUPS_TO_TEAM, org, teamSlug), GitHubExternalGroups.class);
    }

    /**
     * Link external idp group to team for org ({@code PATCH /orgs/{org}/teams/{team_slug}/external-groups}).
     *
     * @param org the org
     * @param teamSlug the team slug
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubExternalGroup linkExternalIdpGroupToTeamForOrg(
            final String org, final String teamSlug, final GitHubLinkExternalIdpGroupToTeamForOrgPayload payload)
            throws IOException {
        requireFlavor("teams/link-external-idp-group-to-team-for-org", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(LIST_LINKED_EXTERNAL_IDP_GROUPS_TO_TEAM, org, teamSlug), payload),
                GitHubExternalGroup.class);
    }

    /**
     * Unlink external idp group from team for org ({@code DELETE /orgs/{org}/teams/{team_slug}/external-groups}).
     *
     * @param org the org
     * @param teamSlug the team slug
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void unlinkExternalIdpGroupFromTeamForOrg(final String org, final String teamSlug) throws IOException {
        requireFlavor("teams/unlink-external-idp-group-from-team-for-org", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        caller.send(delete(LIST_LINKED_EXTERNAL_IDP_GROUPS_TO_TEAM, org, teamSlug));
    }
}
