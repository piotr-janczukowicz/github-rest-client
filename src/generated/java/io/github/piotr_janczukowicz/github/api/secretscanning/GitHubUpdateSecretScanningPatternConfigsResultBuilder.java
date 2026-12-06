package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateSecretScanningPatternConfigsResultBuilder {

    private String patternConfigVersion;

    private GitHubUpdateSecretScanningPatternConfigsResultBuilder() {}

    public static GitHubUpdateSecretScanningPatternConfigsResultBuilder builder() {
        return new GitHubUpdateSecretScanningPatternConfigsResultBuilder();
    }

    public static GitHubUpdateSecretScanningPatternConfigsResultBuilder builder(final GitHubUpdateSecretScanningPatternConfigsResult from) {
        return new GitHubUpdateSecretScanningPatternConfigsResultBuilder()
                .patternConfigVersion(from.patternConfigVersion());
    }

    public GitHubUpdateSecretScanningPatternConfigsResultBuilder patternConfigVersion(final String patternConfigVersion) {
        this.patternConfigVersion = patternConfigVersion;
        return this;
    }

    public GitHubUpdateSecretScanningPatternConfigsResult build() {
        return new GitHubUpdateSecretScanningPatternConfigsResult(patternConfigVersion);
    }
}
