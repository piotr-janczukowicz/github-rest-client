package io.github.piotr_janczukowicz.github.api.enterpriseteams;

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

public final class GitHubEnterpriseTeamApi extends GitHubResourceApi {
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_TEAMSLUG = "teamSlug";
    private static final PathTemplate LIST = PathTemplate.of("/enterprises/{enterprise}/teams");
    private static final PathTemplate GET = PathTemplate.of("/enterprises/{enterprise}/teams/{team_slug}");
    private static final JsonType<List<GitHubEnterpriseTeam>> ENTERPRISE_TEAM_LIST_TYPE =
            JsonTypes.listOf(GitHubEnterpriseTeam.class);
    private static final GitHubListSpec<GitHubEnterpriseTeam> ENTERPRISE_TEAM_SPEC =
            GitHubListSpec.pages(ENTERPRISE_TEAM_LIST_TYPE);

    public GitHubEnterpriseTeamApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List ({@code GET /enterprises/{enterprise}/teams}).
     *
     * @param enterprise the enterprise
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubEnterpriseTeam> list(final String enterprise) throws IOException {
        return list(enterprise, GitHubPageRequest.byPage());
    }

    /**
     * List ({@code GET /enterprises/{enterprise}/teams}).
     *
     * @param enterprise the enterprise
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubEnterpriseTeam> list(final String enterprise, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("enterprise-teams/list", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(request, "request");
        return list(LIST, Map.of(), request, ENTERPRISE_TEAM_SPEC, enterprise);
    }

    /**
     * Create ({@code POST /enterprises/{enterprise}/teams}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubEnterpriseTeam create(final String enterprise, final GitHubCreateEnterpriseTeamPayload payload)
            throws IOException {
        requireFlavor("enterprise-teams/create", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST, enterprise), payload), GitHubEnterpriseTeam.class);
    }

    /**
     * Get ({@code GET /enterprises/{enterprise}/teams/{team_slug}}).
     *
     * @param enterprise the enterprise
     * @param teamSlug the team slug
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} or {@code teamSlug} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public Optional<GitHubEnterpriseTeamWithMemberCount> get(final String enterprise, final String teamSlug)
            throws IOException {
        requireFlavor("enterprise-teams/get", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        return caller.find(get(GET, enterprise, teamSlug), GitHubEnterpriseTeamWithMemberCount.class);
    }

    /**
     * Update ({@code PATCH /enterprises/{enterprise}/teams/{team_slug}}).
     *
     * @param enterprise the enterprise
     * @param teamSlug the team slug
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} or {@code teamSlug} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubEnterpriseTeam update(
            final String enterprise, final String teamSlug, final GitHubUpdateEnterpriseTeamPayload payload)
            throws IOException {
        requireFlavor("enterprise-teams/update", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(patch(GET, enterprise, teamSlug), payload), GitHubEnterpriseTeam.class);
    }

    /**
     * Delete ({@code DELETE /enterprises/{enterprise}/teams/{team_slug}}).
     *
     * @param enterprise the enterprise
     * @param teamSlug the team slug
     * @throws IllegalArgumentException if {@code enterprise} or {@code teamSlug} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void delete(final String enterprise, final String teamSlug) throws IOException {
        requireFlavor("enterprise-teams/delete", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        caller.send(delete(GET, enterprise, teamSlug));
    }
}
