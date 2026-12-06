package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleLicenseComplianceScanningBuilder {

    private GitHubRepositoryRuleLicenseComplianceScanningType type;

    private GitHubRepositoryRuleLicenseComplianceScanningBuilder() {}

    public static GitHubRepositoryRuleLicenseComplianceScanningBuilder builder() {
        return new GitHubRepositoryRuleLicenseComplianceScanningBuilder();
    }

    public static GitHubRepositoryRuleLicenseComplianceScanningBuilder builder(final GitHubRepositoryRuleLicenseComplianceScanning from) {
        return new GitHubRepositoryRuleLicenseComplianceScanningBuilder()
                .type(from.type());
    }

    public GitHubRepositoryRuleLicenseComplianceScanningBuilder type(final GitHubRepositoryRuleLicenseComplianceScanningType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleLicenseComplianceScanning build() {
        return new GitHubRepositoryRuleLicenseComplianceScanning(type);
    }
}
