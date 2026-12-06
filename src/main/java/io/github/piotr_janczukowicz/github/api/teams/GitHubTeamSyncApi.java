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

public final class GitHubTeamSyncApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final PathTemplate LIST_IDP_GROUPS_FOR_ORG = PathTemplate.of("/orgs/{org}/team-sync/groups");
    private static final PathTemplate LIST_IDP_GROUPS_IN_ORG =
            PathTemplate.of("/orgs/{org}/teams/{team_slug}/team-sync/group-mappings");
    private static final PathTemplate LIST_IDP_GROUPS_FOR_LEGACY =
            PathTemplate.of("/teams/{team_id}/team-sync/group-mappings");
    private static final GitHubListSpec<GitHubGroupMappingGroup> GROUP_MAPPING_SPEC = GitHubListSpec.wrapped(
            Set.of(GitHubPageRequestKind.PAGE), GitHubGroupMapping.class, GitHubGroupMapping::groups, null);

    public GitHubTeamSyncApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List idp groups for org ({@code GET /orgs/{org}/team-sync/groups}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubGroupMappingGroup> listIdpGroupsForOrg(final String org) throws IOException {
        return listIdpGroupsForOrg(org, GitHubListIdpGroupsForOrgFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List idp groups for org ({@code GET /orgs/{org}/team-sync/groups}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubGroupMappingGroup> listIdpGroupsForOrg(final String org, final GitHubPageRequest request)
            throws IOException {
        return listIdpGroupsForOrg(org, GitHubListIdpGroupsForOrgFilter.empty(), request);
    }

    /**
     * List idp groups for org ({@code GET /orgs/{org}/team-sync/groups}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubGroupMappingGroup> listIdpGroupsForOrg(
            final String org, final GitHubListIdpGroupsForOrgFilter filter) throws IOException {
        return listIdpGroupsForOrg(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * List idp groups for org ({@code GET /orgs/{org}/team-sync/groups}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubGroupMappingGroup> listIdpGroupsForOrg(
            final String org, final GitHubListIdpGroupsForOrgFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("teams/list-idp-groups-for-org", GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(LIST_IDP_GROUPS_FOR_ORG, filter.toQueryParameters(), request, GROUP_MAPPING_SPEC, org);
    }

    /**
     * List idp groups in org ({@code GET /orgs/{org}/teams/{team_slug}/team-sync/group-mappings}).
     *
     * @param org the org
     * @param teamSlug the team slug
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Optional<GitHubGroupMapping> listIdpGroupsInOrg(final String org, final String teamSlug) throws IOException {
        requireFlavor("teams/list-idp-groups-in-org", GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, "teamSlug");
        return caller.find(get(LIST_IDP_GROUPS_IN_ORG, org, teamSlug), GitHubGroupMapping.class);
    }

    /**
     * Create or update idp group connections in org ({@code PATCH
     * /orgs/{org}/teams/{team_slug}/team-sync/group-mappings}).
     *
     * @param org the org
     * @param teamSlug the team slug
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubGroupMapping createOrUpdateIdpGroupConnectionsInOrg(
            final String org, final String teamSlug, final GitHubCreateOrUpdateIdpGroupConnectionsInOrgPayload payload)
            throws IOException {
        requireFlavor("teams/create-or-update-idp-group-connections-in-org", GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, "teamSlug");
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(LIST_IDP_GROUPS_IN_ORG, org, teamSlug), payload), GitHubGroupMapping.class);
    }

    /**
     * List idp groups for legacy ({@code GET /teams/{team_id}/team-sync/group-mappings}).
     *
     * @param teamId the team id
     * @return the resource, or empty when GitHub answers 404
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHEC)
    @Deprecated(since = "2020-01-21")
    public Optional<GitHubGroupMapping> listIdpGroupsForLegacy(final long teamId) throws IOException {
        requireFlavor("teams/list-idp-groups-for-legacy", GitHubFlavor.GHEC);
        return caller.find(get(LIST_IDP_GROUPS_FOR_LEGACY, teamId), GitHubGroupMapping.class);
    }

    /**
     * Create or update idp group connections legacy ({@code PATCH /teams/{team_id}/team-sync/group-mappings}).
     *
     * @param teamId the team id
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHEC)
    @Deprecated(since = "2020-01-21")
    public GitHubGroupMapping createOrUpdateIdpGroupConnectionsLegacy(
            final long teamId, final GitHubCreateOrUpdateIdpGroupConnectionsLegacyPayload payload) throws IOException {
        requireFlavor("teams/create-or-update-idp-group-connections-legacy", GitHubFlavor.GHEC);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(patch(LIST_IDP_GROUPS_FOR_LEGACY, teamId), payload), GitHubGroupMapping.class);
    }
}
