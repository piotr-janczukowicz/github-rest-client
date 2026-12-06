package io.github.piotr_janczukowicz.github.api.dependencygraph;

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

public final class GitHubDependencyGraphLicenseComplianceApi extends GitHubResourceApi {
    private static final PathTemplate GET_ENTERPRISE_LICENSE_POLICY =
            PathTemplate.of("/enterprises/{enterprise}/license-compliance/policies/{policy_id}");
    private static final PathTemplate CHECK_LICENSE_COMPLIANCE_FOR_PACKAGES =
            PathTemplate.of("/repos/{owner}/{repo}/license-compliance/package-checks");

    public GitHubDependencyGraphLicenseComplianceApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get enterprise license policy ({@code GET /enterprises/{enterprise}/license-compliance/policies/{policy_id}}).
     *
     * @param enterprise the enterprise
     * @param policyId the policy id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} or {@code policyId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Optional<GitHubEnterpriseLicensePolicyResponse> getEnterpriseLicensePolicy(
            final String enterprise, final String policyId) throws IOException {
        requireFlavor("dependency-graph/get-enterprise-license-policy", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, "enterprise");
        requireNotBlank(policyId, "policyId");
        return caller.find(
                get(GET_ENTERPRISE_LICENSE_POLICY, enterprise, policyId), GitHubEnterpriseLicensePolicyResponse.class);
    }

    /**
     * Set enterprise license policy ({@code PUT /enterprises/{enterprise}/license-compliance/policies/{policy_id}}).
     *
     * @param enterprise the enterprise
     * @param policyId the policy id
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} or {@code policyId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public void setEnterpriseLicensePolicy(
            final String enterprise, final String policyId, final GitHubEnterpriseLicensePolicyItem payload)
            throws IOException {
        requireFlavor("dependency-graph/set-enterprise-license-policy", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, "enterprise");
        requireNotBlank(policyId, "policyId");
        requireNonNull(payload, "payload");
        caller.send(caller.json(put(GET_ENTERPRISE_LICENSE_POLICY, enterprise, policyId), payload));
    }

    /**
     * Check license compliance for packages ({@code POST /repos/{owner}/{repo}/license-compliance/package-checks}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubCheckLicenseComplianceForPackagesResponse checkLicenseComplianceForPackages(
            final String owner, final String repo, final GitHubCheckLicenseComplianceForPackagesPayload payload)
            throws IOException {
        requireFlavor("dependency-graph/check-license-compliance-for-packages", GitHubFlavor.GHEC);
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(CHECK_LICENSE_COMPLIANCE_FOR_PACKAGES, owner, repo), payload),
                GitHubCheckLicenseComplianceForPackagesResponse.class);
    }
}
