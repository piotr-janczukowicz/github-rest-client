package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;

public final class GitHubCopilotTeamCustomizationsApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final String PARAM_TEAMSLUG = "teamSlug";
    private static final PathTemplate GET_COPILOT_TEAM_CUSTOMIZATIONS =
            PathTemplate.of("/orgs/{org}/teams/{team_slug}/copilot/customizations");

    public GitHubCopilotTeamCustomizationsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get copilot team customizations ({@code GET /orgs/{org}/teams/{team_slug}/copilot/customizations}).
     *
     * @param org the org
     * @param teamSlug the team slug
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubGetCopilotTeamCustomizationsResponse> getCopilotTeamCustomizations(
            final String org, final String teamSlug) throws IOException {
        requireFlavor("copilot/get-copilot-team-customizations", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        return caller.find(
                get(GET_COPILOT_TEAM_CUSTOMIZATIONS, org, teamSlug), GitHubGetCopilotTeamCustomizationsResponse.class);
    }

    /**
     * Set copilot team customizations ({@code PUT /orgs/{org}/teams/{team_slug}/copilot/customizations}).
     *
     * @param org the org
     * @param teamSlug the team slug
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @SuppressWarnings("PMD.LinguisticNaming")
    public GitHubSetCopilotTeamCustomizationsResponse setCopilotTeamCustomizations(
            final String org, final String teamSlug, final GitHubSetCopilotTeamCustomizationsPayload payload)
            throws IOException {
        requireFlavor("copilot/set-copilot-team-customizations", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(GET_COPILOT_TEAM_CUSTOMIZATIONS, org, teamSlug), payload),
                GitHubSetCopilotTeamCustomizationsResponse.class);
    }

    /**
     * Delete copilot team customizations ({@code DELETE /orgs/{org}/teams/{team_slug}/copilot/customizations}).
     *
     * @param org the org
     * @param teamSlug the team slug
     * @throws IllegalArgumentException if {@code org} or {@code teamSlug} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteCopilotTeamCustomizations(final String org, final String teamSlug) throws IOException {
        requireFlavor("copilot/delete-copilot-team-customizations", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(teamSlug, PARAM_TEAMSLUG);
        caller.send(delete(GET_COPILOT_TEAM_CUSTOMIZATIONS, org, teamSlug));
    }
}
