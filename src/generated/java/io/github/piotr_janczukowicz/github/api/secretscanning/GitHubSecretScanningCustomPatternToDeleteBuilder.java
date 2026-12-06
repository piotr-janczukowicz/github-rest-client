package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubSecretScanningCustomPatternToDeleteBuilder {

    private long patternId;
    private OptionalNull<String> customPatternVersion;

    private GitHubSecretScanningCustomPatternToDeleteBuilder() {}

    public static GitHubSecretScanningCustomPatternToDeleteBuilder builder() {
        return new GitHubSecretScanningCustomPatternToDeleteBuilder();
    }

    public static GitHubSecretScanningCustomPatternToDeleteBuilder builder(final GitHubSecretScanningCustomPatternToDelete from) {
        return new GitHubSecretScanningCustomPatternToDeleteBuilder()
                .patternId(from.patternId())
                .customPatternVersion(from.customPatternVersion());
    }

    public GitHubSecretScanningCustomPatternToDeleteBuilder patternId(final long patternId) {
        this.patternId = patternId;
        return this;
    }

    public GitHubSecretScanningCustomPatternToDeleteBuilder customPatternVersion(final OptionalNull<String> customPatternVersion) {
        this.customPatternVersion = customPatternVersion;
        return this;
    }

    public GitHubSecretScanningCustomPatternToDelete build() {
        return new GitHubSecretScanningCustomPatternToDelete(patternId, customPatternVersion);
    }
}
