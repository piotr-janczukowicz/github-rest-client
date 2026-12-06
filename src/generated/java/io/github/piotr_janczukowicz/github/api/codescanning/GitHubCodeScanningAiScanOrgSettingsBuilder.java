package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeScanningAiScanOrgSettingsBuilder {

    private GitHubCodeScanningAiScanPrScan prScan;
    private GitHubCodeScanningAiScanPrScan repositoryScan;

    private GitHubCodeScanningAiScanOrgSettingsBuilder() {}

    public static GitHubCodeScanningAiScanOrgSettingsBuilder builder() {
        return new GitHubCodeScanningAiScanOrgSettingsBuilder();
    }

    public static GitHubCodeScanningAiScanOrgSettingsBuilder builder(final GitHubCodeScanningAiScanOrgSettings from) {
        return new GitHubCodeScanningAiScanOrgSettingsBuilder()
                .prScan(from.prScan())
                .repositoryScan(from.repositoryScan());
    }

    public GitHubCodeScanningAiScanOrgSettingsBuilder prScan(final GitHubCodeScanningAiScanPrScan prScan) {
        this.prScan = prScan;
        return this;
    }

    public GitHubCodeScanningAiScanOrgSettingsBuilder repositoryScan(final GitHubCodeScanningAiScanPrScan repositoryScan) {
        this.repositoryScan = repositoryScan;
        return this;
    }

    public GitHubCodeScanningAiScanOrgSettings build() {
        return new GitHubCodeScanningAiScanOrgSettings(prScan, repositoryScan);
    }
}
