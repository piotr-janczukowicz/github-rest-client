package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningCustomPatternDryRunResultBuilder {

    private long id;
    private String name;
    private String customPatternVersion;
    private GitHubSecretScanningCustomPatternDryRunResultStatus status;
    private int matchCount;
    private String reason;

    private GitHubSecretScanningCustomPatternDryRunResultBuilder() {}

    public static GitHubSecretScanningCustomPatternDryRunResultBuilder builder() {
        return new GitHubSecretScanningCustomPatternDryRunResultBuilder();
    }

    public static GitHubSecretScanningCustomPatternDryRunResultBuilder builder(final GitHubSecretScanningCustomPatternDryRunResult from) {
        return new GitHubSecretScanningCustomPatternDryRunResultBuilder()
                .id(from.id())
                .name(from.name())
                .customPatternVersion(from.customPatternVersion())
                .status(from.status())
                .matchCount(from.matchCount())
                .reason(from.reason());
    }

    public GitHubSecretScanningCustomPatternDryRunResultBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubSecretScanningCustomPatternDryRunResultBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubSecretScanningCustomPatternDryRunResultBuilder customPatternVersion(final String customPatternVersion) {
        this.customPatternVersion = customPatternVersion;
        return this;
    }

    public GitHubSecretScanningCustomPatternDryRunResultBuilder status(final GitHubSecretScanningCustomPatternDryRunResultStatus status) {
        this.status = status;
        return this;
    }

    public GitHubSecretScanningCustomPatternDryRunResultBuilder matchCount(final int matchCount) {
        this.matchCount = matchCount;
        return this;
    }

    public GitHubSecretScanningCustomPatternDryRunResultBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitHubSecretScanningCustomPatternDryRunResult build() {
        return new GitHubSecretScanningCustomPatternDryRunResult(id, name, customPatternVersion, status, matchCount, reason);
    }
}
