package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubSecretScanningCustomPatternWithDryRunBuilder {

    private long id;
    private String name;
    private String pattern;
    private String slug;
    private GitHubSecretScanningCustomPatternWithDryRunState state;
    private boolean pushProtectionEnabled;
    private String startDelimiter;
    private String endDelimiter;
    private List<String> mustMatch;
    private List<String> mustNotMatch;
    private String customPatternVersion;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubSecretScanningCustomPatternWithDryRunDryRun dryRun;

    private GitHubSecretScanningCustomPatternWithDryRunBuilder() {}

    public static GitHubSecretScanningCustomPatternWithDryRunBuilder builder() {
        return new GitHubSecretScanningCustomPatternWithDryRunBuilder();
    }

    public static GitHubSecretScanningCustomPatternWithDryRunBuilder builder(final GitHubSecretScanningCustomPatternWithDryRun from) {
        return new GitHubSecretScanningCustomPatternWithDryRunBuilder()
                .id(from.id())
                .name(from.name())
                .pattern(from.pattern())
                .slug(from.slug())
                .state(from.state())
                .pushProtectionEnabled(from.pushProtectionEnabled())
                .startDelimiter(from.startDelimiter())
                .endDelimiter(from.endDelimiter())
                .mustMatch(from.mustMatch())
                .mustNotMatch(from.mustNotMatch())
                .customPatternVersion(from.customPatternVersion())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .dryRun(from.dryRun());
    }

    public GitHubSecretScanningCustomPatternWithDryRunBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubSecretScanningCustomPatternWithDryRunBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubSecretScanningCustomPatternWithDryRunBuilder pattern(final String pattern) {
        this.pattern = pattern;
        return this;
    }

    public GitHubSecretScanningCustomPatternWithDryRunBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubSecretScanningCustomPatternWithDryRunBuilder state(final GitHubSecretScanningCustomPatternWithDryRunState state) {
        this.state = state;
        return this;
    }

    public GitHubSecretScanningCustomPatternWithDryRunBuilder pushProtectionEnabled(final boolean pushProtectionEnabled) {
        this.pushProtectionEnabled = pushProtectionEnabled;
        return this;
    }

    public GitHubSecretScanningCustomPatternWithDryRunBuilder startDelimiter(final String startDelimiter) {
        this.startDelimiter = startDelimiter;
        return this;
    }

    public GitHubSecretScanningCustomPatternWithDryRunBuilder endDelimiter(final String endDelimiter) {
        this.endDelimiter = endDelimiter;
        return this;
    }

    public GitHubSecretScanningCustomPatternWithDryRunBuilder mustMatch(final List<String> mustMatch) {
        this.mustMatch = mustMatch;
        return this;
    }

    public GitHubSecretScanningCustomPatternWithDryRunBuilder mustNotMatch(final List<String> mustNotMatch) {
        this.mustNotMatch = mustNotMatch;
        return this;
    }

    public GitHubSecretScanningCustomPatternWithDryRunBuilder customPatternVersion(final String customPatternVersion) {
        this.customPatternVersion = customPatternVersion;
        return this;
    }

    public GitHubSecretScanningCustomPatternWithDryRunBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubSecretScanningCustomPatternWithDryRunBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubSecretScanningCustomPatternWithDryRunBuilder dryRun(final GitHubSecretScanningCustomPatternWithDryRunDryRun dryRun) {
        this.dryRun = dryRun;
        return this;
    }

    public GitHubSecretScanningCustomPatternWithDryRun build() {
        return new GitHubSecretScanningCustomPatternWithDryRun(id, name, pattern, slug, state, pushProtectionEnabled, startDelimiter, endDelimiter, mustMatch, mustNotMatch, customPatternVersion, createdAt, updatedAt, dryRun);
    }
}
