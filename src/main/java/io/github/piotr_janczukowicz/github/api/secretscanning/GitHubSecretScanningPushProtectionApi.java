package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitHubSecretScanningPushProtectionApi extends GitHubResourceApi {
    private static final PathTemplate LIST_ORG_PATTERN_CONFIGS =
            PathTemplate.of("/orgs/{org}/secret-scanning/pattern-configurations");
    private static final PathTemplate LIST_ENTERPRISE_PATTERN_CONFIGS =
            PathTemplate.of("/enterprises/{enterprise}/secret-scanning/pattern-configurations");

    public GitHubSecretScanningPushProtectionApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List org pattern configs ({@code GET /orgs/{org}/secret-scanning/pattern-configurations}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubSecretScanningPatternConfiguration listOrgPatternConfigs(final String org) throws IOException {
        requireNotBlank(org, "org");
        return caller.fetch(get(LIST_ORG_PATTERN_CONFIGS, org), GitHubSecretScanningPatternConfiguration.class);
    }

    /**
     * Update org pattern configs ({@code PATCH /orgs/{org}/secret-scanning/pattern-configurations}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubUpdateSecretScanningPatternConfigsResult updateOrgPatternConfigs(
            final String org, final GitHubUpdateSecretScanningPatternConfigsPayload payload) throws IOException {
        requireNotBlank(org, "org");
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(LIST_ORG_PATTERN_CONFIGS, org), payload),
                GitHubUpdateSecretScanningPatternConfigsResult.class);
    }

    /**
     * List enterprise pattern configs ({@code GET /enterprises/{enterprise}/secret-scanning/pattern-configurations}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubSecretScanningPatternConfiguration listEnterprisePatternConfigs(final String enterprise)
            throws IOException {
        requireFlavor("secret-scanning/list-enterprise-pattern-configs", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, "enterprise");
        return caller.fetch(
                get(LIST_ENTERPRISE_PATTERN_CONFIGS, enterprise), GitHubSecretScanningPatternConfiguration.class);
    }

    /**
     * Update enterprise pattern configs ({@code PATCH
     * /enterprises/{enterprise}/secret-scanning/pattern-configurations}).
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
    public GitHubUpdateEnterprisePatternConfigsResult updateEnterprisePatternConfigs(
            final String enterprise, final GitHubUpdateEnterprisePatternConfigsPayload payload) throws IOException {
        requireFlavor("secret-scanning/update-enterprise-pattern-configs", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, "enterprise");
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(LIST_ENTERPRISE_PATTERN_CONFIGS, enterprise), payload),
                GitHubUpdateEnterprisePatternConfigsResult.class);
    }
}
