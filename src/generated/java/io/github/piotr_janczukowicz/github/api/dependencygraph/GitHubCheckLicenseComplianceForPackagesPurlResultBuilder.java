package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCheckLicenseComplianceForPackagesPurlResultBuilder {

    private GitHubCheckLicenseComplianceForPackagesPurlResultStatus status;
    private String license;
    private GitHubCheckLicenseComplianceForPackagesPurlResultReason reason;

    private GitHubCheckLicenseComplianceForPackagesPurlResultBuilder() {}

    public static GitHubCheckLicenseComplianceForPackagesPurlResultBuilder builder() {
        return new GitHubCheckLicenseComplianceForPackagesPurlResultBuilder();
    }

    public static GitHubCheckLicenseComplianceForPackagesPurlResultBuilder builder(final GitHubCheckLicenseComplianceForPackagesPurlResult from) {
        return new GitHubCheckLicenseComplianceForPackagesPurlResultBuilder()
                .status(from.status())
                .license(from.license())
                .reason(from.reason());
    }

    public GitHubCheckLicenseComplianceForPackagesPurlResultBuilder status(final GitHubCheckLicenseComplianceForPackagesPurlResultStatus status) {
        this.status = status;
        return this;
    }

    public GitHubCheckLicenseComplianceForPackagesPurlResultBuilder license(final String license) {
        this.license = license;
        return this;
    }

    public GitHubCheckLicenseComplianceForPackagesPurlResultBuilder reason(final GitHubCheckLicenseComplianceForPackagesPurlResultReason reason) {
        this.reason = reason;
        return this;
    }

    public GitHubCheckLicenseComplianceForPackagesPurlResult build() {
        return new GitHubCheckLicenseComplianceForPackagesPurlResult(status, license, reason);
    }
}
