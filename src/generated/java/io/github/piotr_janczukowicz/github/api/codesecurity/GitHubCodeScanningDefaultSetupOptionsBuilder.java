package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubCodeScanningDefaultSetupOptionsBuilder {

    private GitHubCodeScanningRunnerType runnerType;
    private OptionalNull<String> runnerLabel;

    private GitHubCodeScanningDefaultSetupOptionsBuilder() {}

    public static GitHubCodeScanningDefaultSetupOptionsBuilder builder() {
        return new GitHubCodeScanningDefaultSetupOptionsBuilder();
    }

    public static GitHubCodeScanningDefaultSetupOptionsBuilder builder(final GitHubCodeScanningDefaultSetupOptions from) {
        return new GitHubCodeScanningDefaultSetupOptionsBuilder()
                .runnerType(from.runnerType())
                .runnerLabel(from.runnerLabel());
    }

    public GitHubCodeScanningDefaultSetupOptionsBuilder runnerType(final GitHubCodeScanningRunnerType runnerType) {
        this.runnerType = runnerType;
        return this;
    }

    public GitHubCodeScanningDefaultSetupOptionsBuilder runnerLabel(final OptionalNull<String> runnerLabel) {
        this.runnerLabel = runnerLabel;
        return this;
    }

    public GitHubCodeScanningDefaultSetupOptions build() {
        return new GitHubCodeScanningDefaultSetupOptions(runnerType, runnerLabel);
    }
}
