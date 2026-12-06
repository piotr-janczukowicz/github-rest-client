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

public final class GitHubCopilotFeaturePolicyManagementApi extends GitHubResourceApi {
    private static final PathTemplate GET_ORGANIZATION_FEATURE_POLICIES =
            PathTemplate.of("/orgs/{org}/copilot/feature-policies");

    public GitHubCopilotFeaturePolicyManagementApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get organization feature policies ({@code GET /orgs/{org}/copilot/feature-policies}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubGetOrganizationFeaturePoliciesResponse getOrganizationFeaturePolicies(final String org)
            throws IOException {
        requireFlavor("copilot/get-organization-feature-policies", GitHubFlavor.GHEC);
        requireNotBlank(org, "org");
        return caller.fetch(
                get(GET_ORGANIZATION_FEATURE_POLICIES, org), GitHubGetOrganizationFeaturePoliciesResponse.class);
    }

    /**
     * Update organization feature policies ({@code PATCH /orgs/{org}/copilot/feature-policies}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubUpdateOrganizationFeaturePoliciesResponse updateOrganizationFeaturePolicies(
            final String org, final GitHubUpdateOrganizationFeaturePoliciesPayload payload) throws IOException {
        requireFlavor("copilot/update-organization-feature-policies", GitHubFlavor.GHEC);
        requireNotBlank(org, "org");
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(GET_ORGANIZATION_FEATURE_POLICIES, org), payload),
                GitHubUpdateOrganizationFeaturePoliciesResponse.class);
    }
}
