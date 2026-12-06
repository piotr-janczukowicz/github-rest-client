package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public final class GitHubCopilotContentExclusionManagementApi extends GitHubResourceApi {
    private static final PathTemplate COPILOT_CONTENT_EXCLUSION_FOR_ORGANIZATI =
            PathTemplate.of("/orgs/{org}/copilot/content_exclusion");
    private static final PathTemplate COPILOT_CONTENT_EXCLUSION_FOR_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/copilot/content_exclusion");
    private static final JsonType<Map<String, List<String>>> STRING_LIST_MAP_TYPE =
            JsonTypes.mapOf(JsonTypes.listOf(String.class));

    public GitHubCopilotContentExclusionManagementApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Copilot content exclusion for organization ({@code GET /orgs/{org}/copilot/content_exclusion}).
     *
     * @param org the org
     * @return the values by name
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Map<String, List<String>> copilotContentExclusionForOrganization(final String org) throws IOException {
        requireFlavor("copilot/copilot-content-exclusion-for-organization", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, "org");
        return caller.fetch(get(COPILOT_CONTENT_EXCLUSION_FOR_ORGANIZATI, org), STRING_LIST_MAP_TYPE);
    }

    /**
     * Set copilot content exclusion for organization ({@code PUT /orgs/{org}/copilot/content_exclusion}).
     *
     * @param org the org
     * @param body the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code body} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @SuppressWarnings("PMD.LinguisticNaming")
    public GitHubSetCopilotContentExclusionForOrganizationResponse setCopilotContentExclusionForOrganization(
            final String org, final Map<String, List<GitHubCopilotContentExclusionRule>> body) throws IOException {
        requireFlavor("copilot/set-copilot-content-exclusion-for-organization", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, "org");
        requireNonNull(body, "body");
        return caller.fetch(
                caller.json(put(COPILOT_CONTENT_EXCLUSION_FOR_ORGANIZATI, org), body),
                GitHubSetCopilotContentExclusionForOrganizationResponse.class);
    }

    /**
     * Copilot content exclusion for enterprise ({@code GET /enterprises/{enterprise}/copilot/content_exclusion}).
     *
     * @param enterprise the enterprise
     * @return the values by name
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Map<String, List<String>> copilotContentExclusionForEnterprise(final String enterprise) throws IOException {
        requireFlavor("copilot/copilot-content-exclusion-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, "enterprise");
        return caller.fetch(get(COPILOT_CONTENT_EXCLUSION_FOR_ENTERPRISE, enterprise), STRING_LIST_MAP_TYPE);
    }

    /**
     * Set copilot content exclusion for enterprise ({@code PUT /enterprises/{enterprise}/copilot/content_exclusion}).
     *
     * @param enterprise the enterprise
     * @param body the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code body} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    @SuppressWarnings("PMD.LinguisticNaming")
    public GitHubSetCopilotContentExclusionForEnterpriseResponse setCopilotContentExclusionForEnterprise(
            final String enterprise, final Map<String, List<GitHubCopilotEnterpriseContentExclusionRule>> body)
            throws IOException {
        requireFlavor("copilot/set-copilot-content-exclusion-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, "enterprise");
        requireNonNull(body, "body");
        return caller.fetch(
                caller.json(put(COPILOT_CONTENT_EXCLUSION_FOR_ENTERPRISE, enterprise), body),
                GitHubSetCopilotContentExclusionForEnterpriseResponse.class);
    }
}
