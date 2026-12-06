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

public final class GitHubCopilotModelPolicyManagementApi extends GitHubResourceApi {
    private static final PathTemplate GET_ORGANIZATION_MODEL_POLICIES =
            PathTemplate.of("/orgs/{org}/copilot/model-policies");

    public GitHubCopilotModelPolicyManagementApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get organization model policies ({@code GET /orgs/{org}/copilot/model-policies}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubGetOrganizationModelPoliciesResponse getOrganizationModelPolicies(final String org)
            throws IOException {
        requireFlavor("copilot/get-organization-model-policies", GitHubFlavor.GHEC);
        requireNotBlank(org, "org");
        return caller.fetch(
                get(GET_ORGANIZATION_MODEL_POLICIES, org), GitHubGetOrganizationModelPoliciesResponse.class);
    }

    /**
     * Update organization model policies ({@code PATCH /orgs/{org}/copilot/model-policies}).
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
    public GitHubUpdateOrganizationModelPoliciesResponse updateOrganizationModelPolicies(
            final String org, final GitHubUpdateOrganizationModelPoliciesPayload payload) throws IOException {
        requireFlavor("copilot/update-organization-model-policies", GitHubFlavor.GHEC);
        requireNotBlank(org, "org");
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(GET_ORGANIZATION_MODEL_POLICIES, org), payload),
                GitHubUpdateOrganizationModelPoliciesResponse.class);
    }
}
