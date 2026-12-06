package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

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

public final class GitHubEnterpriseAdminAiControlsApi extends GitHubResourceApi {
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_PAYLOAD = "payload";
    private static final PathTemplate GET_ENTERPRISE_APPS_MODEL_POLICIES =
            PathTemplate.of("/enterprises/{enterprise}/copilot/apps/model-policies");
    private static final PathTemplate GET_ENTERPRISE_FEATURE_POLICIES =
            PathTemplate.of("/enterprises/{enterprise}/copilot/feature-policies");
    private static final PathTemplate GET_ENTERPRISE_FUSION_MODEL_POLICIES =
            PathTemplate.of("/enterprises/{enterprise}/copilot/fusion/model-policies");
    private static final PathTemplate GET_ENTERPRISE_MODEL_POLICIES =
            PathTemplate.of("/enterprises/{enterprise}/copilot/model-policies");
    private static final PathTemplate GET_ENTERPRISE_TEAM_MODEL_POLICIES =
            PathTemplate.of("/enterprises/{enterprise}/teams/{team_id}/copilot/model-policies");

    public GitHubEnterpriseAdminAiControlsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get enterprise apps model policies ({@code GET /enterprises/{enterprise}/copilot/apps/model-policies}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubGetEnterpriseAppsModelPoliciesResponse getEnterpriseAppsModelPolicies(final String enterprise)
            throws IOException {
        requireFlavor("enterprise-admin/get-enterprise-apps-model-policies", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(GET_ENTERPRISE_APPS_MODEL_POLICIES, enterprise),
                GitHubGetEnterpriseAppsModelPoliciesResponse.class);
    }

    /**
     * Update enterprise apps model policies ({@code PATCH /enterprises/{enterprise}/copilot/apps/model-policies}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubUpdateEnterpriseAppsModelPoliciesResponse updateEnterpriseAppsModelPolicies(
            final String enterprise, final GitHubUpdateEnterpriseAppsModelPoliciesPayload payload) throws IOException {
        requireFlavor("enterprise-admin/update-enterprise-apps-model-policies", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_ENTERPRISE_APPS_MODEL_POLICIES, enterprise), payload),
                GitHubUpdateEnterpriseAppsModelPoliciesResponse.class);
    }

    /**
     * Get enterprise feature policies ({@code GET /enterprises/{enterprise}/copilot/feature-policies}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubGetEnterpriseFeaturePoliciesResponse getEnterpriseFeaturePolicies(final String enterprise)
            throws IOException {
        requireFlavor("enterprise-admin/get-enterprise-feature-policies", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(GET_ENTERPRISE_FEATURE_POLICIES, enterprise), GitHubGetEnterpriseFeaturePoliciesResponse.class);
    }

    /**
     * Update enterprise feature policies ({@code PATCH /enterprises/{enterprise}/copilot/feature-policies}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubUpdateEnterpriseFeaturePoliciesResponse updateEnterpriseFeaturePolicies(
            final String enterprise, final GitHubUpdateEnterpriseFeaturePoliciesPayload payload) throws IOException {
        requireFlavor("enterprise-admin/update-enterprise-feature-policies", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_ENTERPRISE_FEATURE_POLICIES, enterprise), payload),
                GitHubUpdateEnterpriseFeaturePoliciesResponse.class);
    }

    /**
     * Get enterprise fusion model policies ({@code GET /enterprises/{enterprise}/copilot/fusion/model-policies}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubGetEnterpriseFusionModelPoliciesResponse getEnterpriseFusionModelPolicies(final String enterprise)
            throws IOException {
        requireFlavor("enterprise-admin/get-enterprise-fusion-model-policies", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(GET_ENTERPRISE_FUSION_MODEL_POLICIES, enterprise),
                GitHubGetEnterpriseFusionModelPoliciesResponse.class);
    }

    /**
     * Update enterprise fusion model policies ({@code PATCH /enterprises/{enterprise}/copilot/fusion/model-policies}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubUpdateEnterpriseFusionModelPoliciesResponse updateEnterpriseFusionModelPolicies(
            final String enterprise, final GitHubUpdateEnterpriseFusionModelPoliciesPayload payload)
            throws IOException {
        requireFlavor("enterprise-admin/update-enterprise-fusion-model-policies", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_ENTERPRISE_FUSION_MODEL_POLICIES, enterprise), payload),
                GitHubUpdateEnterpriseFusionModelPoliciesResponse.class);
    }

    /**
     * Get enterprise model policies ({@code GET /enterprises/{enterprise}/copilot/model-policies}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubGetEnterpriseModelPoliciesResponse getEnterpriseModelPolicies(final String enterprise)
            throws IOException {
        requireFlavor("enterprise-admin/get-enterprise-model-policies", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(GET_ENTERPRISE_MODEL_POLICIES, enterprise), GitHubGetEnterpriseModelPoliciesResponse.class);
    }

    /**
     * Update enterprise model policies ({@code PATCH /enterprises/{enterprise}/copilot/model-policies}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubUpdateEnterpriseModelPoliciesResponse updateEnterpriseModelPolicies(
            final String enterprise, final GitHubUpdateEnterpriseModelPoliciesPayload payload) throws IOException {
        requireFlavor("enterprise-admin/update-enterprise-model-policies", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_ENTERPRISE_MODEL_POLICIES, enterprise), payload),
                GitHubUpdateEnterpriseModelPoliciesResponse.class);
    }

    /**
     * Get enterprise team model policies ({@code GET
     * /enterprises/{enterprise}/teams/{team_id}/copilot/model-policies}).
     *
     * @param enterprise the enterprise
     * @param teamId the team id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Optional<GitHubGetEnterpriseTeamModelPoliciesResponse> getEnterpriseTeamModelPolicies(
            final String enterprise, final long teamId) throws IOException {
        requireFlavor("enterprise-admin/get-enterprise-team-model-policies", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.find(
                get(GET_ENTERPRISE_TEAM_MODEL_POLICIES, enterprise, teamId),
                GitHubGetEnterpriseTeamModelPoliciesResponse.class);
    }

    /**
     * Update enterprise team model policies ({@code PATCH
     * /enterprises/{enterprise}/teams/{team_id}/copilot/model-policies}).
     *
     * @param enterprise the enterprise
     * @param teamId the team id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubUpdateEnterpriseTeamModelPoliciesResponse updateEnterpriseTeamModelPolicies(
            final String enterprise, final long teamId, final GitHubUpdateEnterpriseTeamModelPoliciesPayload payload)
            throws IOException {
        requireFlavor("enterprise-admin/update-enterprise-team-model-policies", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_ENTERPRISE_TEAM_MODEL_POLICIES, enterprise, teamId), payload),
                GitHubUpdateEnterpriseTeamModelPoliciesResponse.class);
    }
}
