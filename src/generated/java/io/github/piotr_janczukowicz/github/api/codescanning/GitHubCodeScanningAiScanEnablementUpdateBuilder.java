package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeScanningAiScanEnablementUpdateBuilder {

    private GitHubCodeScanningAiScanPrScan prScan;
    private GitHubCodeScanningAiScanPrScan repositoryScan;

    private GitHubCodeScanningAiScanEnablementUpdateBuilder() {}

    public static GitHubCodeScanningAiScanEnablementUpdateBuilder builder() {
        return new GitHubCodeScanningAiScanEnablementUpdateBuilder();
    }

    public static GitHubCodeScanningAiScanEnablementUpdateBuilder builder(final GitHubCodeScanningAiScanEnablementUpdate from) {
        return new GitHubCodeScanningAiScanEnablementUpdateBuilder()
                .prScan(from.prScan())
                .repositoryScan(from.repositoryScan());
    }

    public GitHubCodeScanningAiScanEnablementUpdateBuilder prScan(final GitHubCodeScanningAiScanPrScan prScan) {
        this.prScan = prScan;
        return this;
    }

    public GitHubCodeScanningAiScanEnablementUpdateBuilder repositoryScan(final GitHubCodeScanningAiScanPrScan repositoryScan) {
        this.repositoryScan = repositoryScan;
        return this;
    }

    public GitHubCodeScanningAiScanEnablementUpdate build() {
        return new GitHubCodeScanningAiScanEnablementUpdate(prScan, repositoryScan);
    }
}
