package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeScanningAiScanOrgEnablementUpdateBuilder {

    private GitHubCodeScanningAiScanPrScan prScan;
    private GitHubCodeScanningAiScanPrScan repositoryScan;

    private GitHubCodeScanningAiScanOrgEnablementUpdateBuilder() {}

    public static GitHubCodeScanningAiScanOrgEnablementUpdateBuilder builder() {
        return new GitHubCodeScanningAiScanOrgEnablementUpdateBuilder();
    }

    public static GitHubCodeScanningAiScanOrgEnablementUpdateBuilder builder(final GitHubCodeScanningAiScanOrgEnablementUpdate from) {
        return new GitHubCodeScanningAiScanOrgEnablementUpdateBuilder()
                .prScan(from.prScan())
                .repositoryScan(from.repositoryScan());
    }

    public GitHubCodeScanningAiScanOrgEnablementUpdateBuilder prScan(final GitHubCodeScanningAiScanPrScan prScan) {
        this.prScan = prScan;
        return this;
    }

    public GitHubCodeScanningAiScanOrgEnablementUpdateBuilder repositoryScan(final GitHubCodeScanningAiScanPrScan repositoryScan) {
        this.repositoryScan = repositoryScan;
        return this;
    }

    public GitHubCodeScanningAiScanOrgEnablementUpdate build() {
        return new GitHubCodeScanningAiScanOrgEnablementUpdate(prScan, repositoryScan);
    }
}
