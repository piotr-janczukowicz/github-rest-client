package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubTeamSimple;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;

@Deprecated
public final class GitHubOrganizationsSecurityManagersApi extends GitHubResourceApi {
    private static final String SINCE_2024_12_01 = "2024-12-01";
    private static final String PARAM_ORG = "org";
    private static final PathTemplate LIST_SECURITY_MANAGER_TEAMS = PathTemplate.of("/orgs/{org}/security-managers");
    private static final PathTemplate ADD_SECURITY_MANAGER_TEAM =
            PathTemplate.of("/orgs/{org}/security-managers/teams/{team_slug}");
    private static final JsonType<List<GitHubTeamSimple>> TEAM_SIMPLE_LIST_TYPE =
            JsonTypes.listOf(GitHubTeamSimple.class);

    public GitHubOrganizationsSecurityManagersApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List security manager teams ({@code GET /orgs/{org}/security-managers}).
     *
     * @param org the org
     * @return the items
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = SINCE_2024_12_01)
    public List<GitHubTeamSimple> listSecurityManagerTeams(final String org) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(LIST_SECURITY_MANAGER_TEAMS, org), TEAM_SIMPLE_LIST_TYPE);
    }

    /**
     * Add security manager team ({@code PUT /orgs/{org}/security-managers/teams/{team_slug}}).
     *
     * @param org the org
     * @param teamSlug the team slug
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = SINCE_2024_12_01)
    public void addSecurityManagerTeam(final String org, final String teamSlug) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, "teamSlug");
        caller.send(put(ADD_SECURITY_MANAGER_TEAM, org, teamSlug));
    }

    /**
     * Remove security manager team ({@code DELETE /orgs/{org}/security-managers/teams/{team_slug}}).
     *
     * @param org the org
     * @param teamSlug the team slug
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = SINCE_2024_12_01)
    public void removeSecurityManagerTeam(final String org, final String teamSlug) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, "teamSlug");
        caller.send(delete(ADD_SECURITY_MANAGER_TEAM, org, teamSlug));
    }
}
