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

@Deprecated
public final class GitHubEnterpriseAdminCodeSecurityAndAnalysisApi extends GitHubResourceApi {
    private static final String SINCE_2024_09_27 = "2024-09-27";
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final PathTemplate GET_SECURITY_ANALYSIS_SETTINGS_FOR_ENTER =
            PathTemplate.of("/enterprises/{enterprise}/code_security_and_analysis");
    private static final PathTemplate POST_SECURITY_PRODUCT_ENABLEMENT_FOR_ENT =
            PathTemplate.of("/enterprises/{enterprise}/{security_product}/{enablement}");

    public GitHubEnterpriseAdminCodeSecurityAndAnalysisApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get security analysis settings for enterprise ({@code GET /enterprises/{enterprise}/code_security_and_analysis}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @Deprecated(since = SINCE_2024_09_27)
    public GitHubEnterpriseSecurityAnalysisSettings getSecurityAnalysisSettingsForEnterprise(final String enterprise)
            throws IOException {
        requireFlavor(
                "secret-scanning/get-security-analysis-settings-for-enterprise", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(GET_SECURITY_ANALYSIS_SETTINGS_FOR_ENTER, enterprise),
                GitHubEnterpriseSecurityAnalysisSettings.class);
    }

    /**
     * Patch security analysis settings for enterprise ({@code PATCH
     * /enterprises/{enterprise}/code_security_and_analysis}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @Deprecated(since = SINCE_2024_09_27)
    public void patchSecurityAnalysisSettingsForEnterprise(
            final String enterprise, final GitHubPatchSecurityAnalysisSettingsForEnterprisePayload payload)
            throws IOException {
        requireFlavor(
                "secret-scanning/patch-security-analysis-settings-for-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, "payload");
        caller.send(caller.json(patch(GET_SECURITY_ANALYSIS_SETTINGS_FOR_ENTER, enterprise), payload));
    }

    /**
     * Patch security analysis settings for enterprise ({@code PATCH
     * /enterprises/{enterprise}/code_security_and_analysis}).
     *
     * @param enterprise the enterprise
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @Deprecated(since = SINCE_2024_09_27)
    public void patchSecurityAnalysisSettingsForEnterprise(final String enterprise) throws IOException {
        requireFlavor(
                "secret-scanning/patch-security-analysis-settings-for-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        caller.send(patch(GET_SECURITY_ANALYSIS_SETTINGS_FOR_ENTER, enterprise));
    }

    /**
     * Post security product enablement for enterprise ({@code POST
     * /enterprises/{enterprise}/{security_product}/{enablement}}).
     *
     * @param enterprise the enterprise
     * @param securityProduct the security product
     * @param enablement the enablement
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code securityProduct} or {@code enablement} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @Deprecated(since = SINCE_2024_09_27)
    public void postSecurityProductEnablementForEnterprise(
            final String enterprise,
            final GitHubEnterpriseSecurityProduct securityProduct,
            final GitHubEnterpriseSecurityProductEnablement enablement)
            throws IOException {
        requireFlavor(
                "secret-scanning/post-security-product-enablement-for-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(securityProduct, "securityProduct");
        requireNonNull(enablement, "enablement");
        caller.send(post(
                POST_SECURITY_PRODUCT_ENABLEMENT_FOR_ENT, enterprise, securityProduct.value(), enablement.value()));
    }
}
