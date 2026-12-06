package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCheckLicenseComplianceForPackagesPayloadBuilder {

    private List<String> purls;

    private GitHubCheckLicenseComplianceForPackagesPayloadBuilder() {}

    public static GitHubCheckLicenseComplianceForPackagesPayloadBuilder builder() {
        return new GitHubCheckLicenseComplianceForPackagesPayloadBuilder();
    }

    public static GitHubCheckLicenseComplianceForPackagesPayloadBuilder builder(final GitHubCheckLicenseComplianceForPackagesPayload from) {
        return new GitHubCheckLicenseComplianceForPackagesPayloadBuilder()
                .purls(from.purls());
    }

    public GitHubCheckLicenseComplianceForPackagesPayloadBuilder purls(final List<String> purls) {
        this.purls = purls;
        return this;
    }

    public GitHubCheckLicenseComplianceForPackagesPayload build() {
        return new GitHubCheckLicenseComplianceForPackagesPayload(purls);
    }
}
