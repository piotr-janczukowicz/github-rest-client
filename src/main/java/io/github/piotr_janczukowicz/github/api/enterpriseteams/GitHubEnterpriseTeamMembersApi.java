package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnterpriseTeam;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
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

public final class GitHubEnterpriseTeamMembersApi extends GitHubResourceApi {
    private static final String GHES_VERSIONS_SINCE_3_23 = "3.23";
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_ENTERPRISETEAM = "enterpriseTeam";
    private static final String PARAM_USERNAME = "username";
    private static final PathTemplate LIST_TEAMS_FOR_USER =
            PathTemplate.of("/enterprises/{enterprise}/members/{username}/teams");
    private static final PathTemplate LIST =
            PathTemplate.of("/enterprises/{enterprise}/teams/{enterprise-team}/memberships");
    private static final PathTemplate BULK_ADD =
            PathTemplate.of("/enterprises/{enterprise}/teams/{enterprise-team}/memberships/add");
    private static final PathTemplate BULK_REMOVE =
            PathTemplate.of("/enterprises/{enterprise}/teams/{enterprise-team}/memberships/remove");
    private static final PathTemplate GET =
            PathTemplate.of("/enterprises/{enterprise}/teams/{enterprise-team}/memberships/{username}");
    private static final JsonType<List<GitHubEnterpriseTeam>> ENTERPRISE_TEAM_LIST_TYPE =
            JsonTypes.listOf(GitHubEnterpriseTeam.class);
    private static final JsonType<List<GitHubSimpleUser>> SIMPLE_USER_LIST_TYPE =
            JsonTypes.listOf(GitHubSimpleUser.class);
    private static final GitHubListSpec<GitHubEnterpriseTeam> ENTERPRISE_TEAM_SPEC =
            GitHubListSpec.pages(ENTERPRISE_TEAM_LIST_TYPE);
    private static final GitHubListSpec<GitHubSimpleUser> SIMPLE_USER_SPEC =
            GitHubListSpec.pages(SIMPLE_USER_LIST_TYPE);

    public GitHubEnterpriseTeamMembersApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List teams for user ({@code GET /enterprises/{enterprise}/members/{username}/teams}).
     *
     * @param enterprise the enterprise
     * @param username the username
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubPage<GitHubEnterpriseTeam> listTeamsForUser(final String enterprise, final String username)
            throws IOException {
        return listTeamsForUser(enterprise, username, GitHubPageRequest.byPage());
    }

    /**
     * List teams for user ({@code GET /enterprises/{enterprise}/members/{username}/teams}).
     *
     * @param enterprise the enterprise
     * @param username the username
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} or {@code username} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubPage<GitHubEnterpriseTeam> listTeamsForUser(
            final String enterprise, final String username, final GitHubPageRequest request) throws IOException {
        requireFlavor("enterprise-team-memberships/list-teams-for-user", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion("enterprise-team-memberships/list-teams-for-user", GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(request, "request");
        return list(LIST_TEAMS_FOR_USER, Map.of(), request, ENTERPRISE_TEAM_SPEC, enterprise, username);
    }

    /**
     * List ({@code GET /enterprises/{enterprise}/teams/{enterprise-team}/memberships}).
     *
     * @param enterprise the enterprise
     * @param enterpriseTeam the enterprise team
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} or {@code enterpriseTeam} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubSimpleUser> list(final String enterprise, final String enterpriseTeam) throws IOException {
        return list(enterprise, enterpriseTeam, GitHubPageRequest.byPage());
    }

    /**
     * List ({@code GET /enterprises/{enterprise}/teams/{enterprise-team}/memberships}).
     *
     * @param enterprise the enterprise
     * @param enterpriseTeam the enterprise team
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} or {@code enterpriseTeam} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubSimpleUser> list(
            final String enterprise, final String enterpriseTeam, final GitHubPageRequest request) throws IOException {
        requireFlavor("enterprise-team-memberships/list", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(enterpriseTeam, PARAM_ENTERPRISETEAM);
        requireNonNull(request, "request");
        return list(LIST, Map.of(), request, SIMPLE_USER_SPEC, enterprise, enterpriseTeam);
    }

    /**
     * Bulk add ({@code POST /enterprises/{enterprise}/teams/{enterprise-team}/memberships/add}).
     *
     * @param enterprise the enterprise
     * @param enterpriseTeam the enterprise team
     * @param payload the request body
     * @return the items
     * @throws IllegalArgumentException if {@code enterprise} or {@code enterpriseTeam} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public List<GitHubSimpleUser> bulkAdd(
            final String enterprise,
            final String enterpriseTeam,
            final GitHubBulkAddEnterpriseTeamMembershipsPayload payload)
            throws IOException {
        requireFlavor("enterprise-team-memberships/bulk-add", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(enterpriseTeam, PARAM_ENTERPRISETEAM);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(BULK_ADD, enterprise, enterpriseTeam), payload), SIMPLE_USER_LIST_TYPE);
    }

    /**
     * Bulk remove ({@code POST /enterprises/{enterprise}/teams/{enterprise-team}/memberships/remove}).
     *
     * @param enterprise the enterprise
     * @param enterpriseTeam the enterprise team
     * @param payload the request body
     * @return the items
     * @throws IllegalArgumentException if {@code enterprise} or {@code enterpriseTeam} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public List<GitHubSimpleUser> bulkRemove(
            final String enterprise,
            final String enterpriseTeam,
            final GitHubBulkRemoveEnterpriseTeamMembershipsPayload payload)
            throws IOException {
        requireFlavor("enterprise-team-memberships/bulk-remove", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(enterpriseTeam, PARAM_ENTERPRISETEAM);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(BULK_REMOVE, enterprise, enterpriseTeam), payload), SIMPLE_USER_LIST_TYPE);
    }

    /**
     * Get ({@code GET /enterprises/{enterprise}/teams/{enterprise-team}/memberships/{username}}).
     *
     * @param enterprise the enterprise
     * @param enterpriseTeam the enterprise team
     * @param username the username
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise}, {@code enterpriseTeam} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Optional<GitHubSimpleUser> get(final String enterprise, final String enterpriseTeam, final String username)
            throws IOException {
        requireFlavor("enterprise-team-memberships/get", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(enterpriseTeam, PARAM_ENTERPRISETEAM);
        requireNotBlank(username, PARAM_USERNAME);
        return caller.find(get(GET, enterprise, enterpriseTeam, username), GitHubSimpleUser.class);
    }

    /**
     * Add ({@code PUT /enterprises/{enterprise}/teams/{enterprise-team}/memberships/{username}}).
     *
     * @param enterprise the enterprise
     * @param enterpriseTeam the enterprise team
     * @param username the username
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise}, {@code enterpriseTeam} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubSimpleUser add(final String enterprise, final String enterpriseTeam, final String username)
            throws IOException {
        requireFlavor("enterprise-team-memberships/add", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(enterpriseTeam, PARAM_ENTERPRISETEAM);
        requireNotBlank(username, PARAM_USERNAME);
        return caller.fetch(put(GET, enterprise, enterpriseTeam, username), GitHubSimpleUser.class);
    }

    /**
     * Remove ({@code DELETE /enterprises/{enterprise}/teams/{enterprise-team}/memberships/{username}}).
     *
     * @param enterprise the enterprise
     * @param enterpriseTeam the enterprise team
     * @param username the username
     * @throws IllegalArgumentException if {@code enterprise}, {@code enterpriseTeam} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void remove(final String enterprise, final String enterpriseTeam, final String username) throws IOException {
        requireFlavor("enterprise-team-memberships/remove", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(enterpriseTeam, PARAM_ENTERPRISETEAM);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(delete(GET, enterprise, enterpriseTeam, username));
    }
}
