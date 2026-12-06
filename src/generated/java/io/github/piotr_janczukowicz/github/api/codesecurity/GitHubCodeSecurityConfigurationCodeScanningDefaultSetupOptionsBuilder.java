package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeSecurityConfigurationCodeScanningDefaultSetupOptionsBuilder {

    private GitHubCodeScanningRunnerType runnerType;
    private String runnerLabel;

    private GitHubCodeSecurityConfigurationCodeScanningDefaultSetupOptionsBuilder() {}

    public static GitHubCodeSecurityConfigurationCodeScanningDefaultSetupOptionsBuilder builder() {
        return new GitHubCodeSecurityConfigurationCodeScanningDefaultSetupOptionsBuilder();
    }

    public static GitHubCodeSecurityConfigurationCodeScanningDefaultSetupOptionsBuilder builder(final GitHubCodeSecurityConfigurationCodeScanningDefaultSetupOptions from) {
        return new GitHubCodeSecurityConfigurationCodeScanningDefaultSetupOptionsBuilder()
                .runnerType(from.runnerType())
                .runnerLabel(from.runnerLabel());
    }

    public GitHubCodeSecurityConfigurationCodeScanningDefaultSetupOptionsBuilder runnerType(final GitHubCodeScanningRunnerType runnerType) {
        this.runnerType = runnerType;
        return this;
    }

    public GitHubCodeSecurityConfigurationCodeScanningDefaultSetupOptionsBuilder runnerLabel(final String runnerLabel) {
        this.runnerLabel = runnerLabel;
        return this;
    }

    public GitHubCodeSecurityConfigurationCodeScanningDefaultSetupOptions build() {
        return new GitHubCodeSecurityConfigurationCodeScanningDefaultSetupOptions(runnerType, runnerLabel);
    }
}
