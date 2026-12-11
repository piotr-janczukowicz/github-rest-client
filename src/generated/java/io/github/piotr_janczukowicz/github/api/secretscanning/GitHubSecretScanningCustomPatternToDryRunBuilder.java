package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubSecretScanningCustomPatternToDryRunBuilder {

    private long patternId;
    private OptionalNull<String> customPatternVersion;

    private GitHubSecretScanningCustomPatternToDryRunBuilder() {}

    public static GitHubSecretScanningCustomPatternToDryRunBuilder builder() {
        return new GitHubSecretScanningCustomPatternToDryRunBuilder();
    }

    public static GitHubSecretScanningCustomPatternToDryRunBuilder builder(final GitHubSecretScanningCustomPatternToDryRun from) {
        return new GitHubSecretScanningCustomPatternToDryRunBuilder()
                .patternId(from.patternId())
                .customPatternVersion(from.customPatternVersion());
    }

    public GitHubSecretScanningCustomPatternToDryRunBuilder patternId(final long patternId) {
        this.patternId = patternId;
        return this;
    }

    public GitHubSecretScanningCustomPatternToDryRunBuilder customPatternVersion(final OptionalNull<String> customPatternVersion) {
        this.customPatternVersion = customPatternVersion;
        return this;
    }

    public GitHubSecretScanningCustomPatternToDryRun build() {
        return new GitHubSecretScanningCustomPatternToDryRun(patternId, customPatternVersion);
    }
}
