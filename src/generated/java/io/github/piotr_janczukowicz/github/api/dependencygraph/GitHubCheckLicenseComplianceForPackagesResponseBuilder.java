package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitHubCheckLicenseComplianceForPackagesResponseBuilder {

    private Map<String, GitHubCheckLicenseComplianceForPackagesPurlResult> purls;

    private GitHubCheckLicenseComplianceForPackagesResponseBuilder() {}

    public static GitHubCheckLicenseComplianceForPackagesResponseBuilder builder() {
        return new GitHubCheckLicenseComplianceForPackagesResponseBuilder();
    }

    public static GitHubCheckLicenseComplianceForPackagesResponseBuilder builder(final GitHubCheckLicenseComplianceForPackagesResponse from) {
        return new GitHubCheckLicenseComplianceForPackagesResponseBuilder()
                .purls(from.purls());
    }

    public GitHubCheckLicenseComplianceForPackagesResponseBuilder purls(final Map<String, GitHubCheckLicenseComplianceForPackagesPurlResult> purls) {
        this.purls = purls;
        return this;
    }

    public GitHubCheckLicenseComplianceForPackagesResponse build() {
        return new GitHubCheckLicenseComplianceForPackagesResponse(purls);
    }
}
