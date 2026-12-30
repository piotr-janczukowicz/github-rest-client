package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeScanningAiScanEnablementBuilder {

    private GitHubCodeScanningAiScanPrScan prScan;
    private GitHubCodeScanningAiScanPrScan repositoryScan;
    private GitHubCodeScanningAiScanEnablementScheduledRepositoryScan scheduledRepositoryScan;

    private GitHubCodeScanningAiScanEnablementBuilder() {}

    public static GitHubCodeScanningAiScanEnablementBuilder builder() {
        return new GitHubCodeScanningAiScanEnablementBuilder();
    }

    public static GitHubCodeScanningAiScanEnablementBuilder builder(final GitHubCodeScanningAiScanEnablement from) {
        return new GitHubCodeScanningAiScanEnablementBuilder()
                .prScan(from.prScan())
                .repositoryScan(from.repositoryScan())
                .scheduledRepositoryScan(from.scheduledRepositoryScan());
    }

    public GitHubCodeScanningAiScanEnablementBuilder prScan(final GitHubCodeScanningAiScanPrScan prScan) {
        this.prScan = prScan;
        return this;
    }

    public GitHubCodeScanningAiScanEnablementBuilder repositoryScan(final GitHubCodeScanningAiScanPrScan repositoryScan) {
        this.repositoryScan = repositoryScan;
        return this;
    }

    public GitHubCodeScanningAiScanEnablementBuilder scheduledRepositoryScan(final GitHubCodeScanningAiScanEnablementScheduledRepositoryScan scheduledRepositoryScan) {
        this.scheduledRepositoryScan = scheduledRepositoryScan;
        return this;
    }

    public GitHubCodeScanningAiScanEnablement build() {
        return new GitHubCodeScanningAiScanEnablement(prScan, repositoryScan, scheduledRepositoryScan);
    }
}
