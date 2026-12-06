package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSecretScanningPatternConfigurationBuilder {

    private String patternConfigVersion;
    private List<GitHubSecretScanningPatternOverride> providerPatternOverrides;
    private List<GitHubSecretScanningPatternOverride> customPatternOverrides;

    private GitHubSecretScanningPatternConfigurationBuilder() {}

    public static GitHubSecretScanningPatternConfigurationBuilder builder() {
        return new GitHubSecretScanningPatternConfigurationBuilder();
    }

    public static GitHubSecretScanningPatternConfigurationBuilder builder(final GitHubSecretScanningPatternConfiguration from) {
        return new GitHubSecretScanningPatternConfigurationBuilder()
                .patternConfigVersion(from.patternConfigVersion())
                .providerPatternOverrides(from.providerPatternOverrides())
                .customPatternOverrides(from.customPatternOverrides());
    }

    public GitHubSecretScanningPatternConfigurationBuilder patternConfigVersion(final String patternConfigVersion) {
        this.patternConfigVersion = patternConfigVersion;
        return this;
    }

    public GitHubSecretScanningPatternConfigurationBuilder providerPatternOverrides(final List<GitHubSecretScanningPatternOverride> providerPatternOverrides) {
        this.providerPatternOverrides = providerPatternOverrides;
        return this;
    }

    public GitHubSecretScanningPatternConfigurationBuilder customPatternOverrides(final List<GitHubSecretScanningPatternOverride> customPatternOverrides) {
        this.customPatternOverrides = customPatternOverrides;
        return this;
    }

    public GitHubSecretScanningPatternConfiguration build() {
        return new GitHubSecretScanningPatternConfiguration(patternConfigVersion, providerPatternOverrides, customPatternOverrides);
    }
}
