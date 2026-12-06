package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubSecretScanningCustomPatternBuilder {

    private long id;
    private String name;
    private String pattern;
    private String slug;
    private GitHubSecretScanningCustomPatternState state;
    private boolean pushProtectionEnabled;
    private String startDelimiter;
    private String endDelimiter;
    private List<String> mustMatch;
    private List<String> mustNotMatch;
    private String customPatternVersion;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubSecretScanningCustomPatternBuilder() {}

    public static GitHubSecretScanningCustomPatternBuilder builder() {
        return new GitHubSecretScanningCustomPatternBuilder();
    }

    public static GitHubSecretScanningCustomPatternBuilder builder(final GitHubSecretScanningCustomPattern from) {
        return new GitHubSecretScanningCustomPatternBuilder()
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
                .updatedAt(from.updatedAt());
    }

    public GitHubSecretScanningCustomPatternBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubSecretScanningCustomPatternBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubSecretScanningCustomPatternBuilder pattern(final String pattern) {
        this.pattern = pattern;
        return this;
    }

    public GitHubSecretScanningCustomPatternBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubSecretScanningCustomPatternBuilder state(final GitHubSecretScanningCustomPatternState state) {
        this.state = state;
        return this;
    }

    public GitHubSecretScanningCustomPatternBuilder pushProtectionEnabled(final boolean pushProtectionEnabled) {
        this.pushProtectionEnabled = pushProtectionEnabled;
        return this;
    }

    public GitHubSecretScanningCustomPatternBuilder startDelimiter(final String startDelimiter) {
        this.startDelimiter = startDelimiter;
        return this;
    }

    public GitHubSecretScanningCustomPatternBuilder endDelimiter(final String endDelimiter) {
        this.endDelimiter = endDelimiter;
        return this;
    }

    public GitHubSecretScanningCustomPatternBuilder mustMatch(final List<String> mustMatch) {
        this.mustMatch = mustMatch;
        return this;
    }

    public GitHubSecretScanningCustomPatternBuilder mustNotMatch(final List<String> mustNotMatch) {
        this.mustNotMatch = mustNotMatch;
        return this;
    }

    public GitHubSecretScanningCustomPatternBuilder customPatternVersion(final String customPatternVersion) {
        this.customPatternVersion = customPatternVersion;
        return this;
    }

    public GitHubSecretScanningCustomPatternBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubSecretScanningCustomPatternBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubSecretScanningCustomPattern build() {
        return new GitHubSecretScanningCustomPattern(id, name, pattern, slug, state, pushProtectionEnabled, startDelimiter, endDelimiter, mustMatch, mustNotMatch, customPatternVersion, createdAt, updatedAt);
    }
}
