package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSecretScanningCustomPatternToCreateBuilder {

    private String name;
    private String pattern;
    private String startDelimiter;
    private String endDelimiter;
    private List<String> mustMatch;
    private List<String> mustNotMatch;

    private GitHubSecretScanningCustomPatternToCreateBuilder() {}

    public static GitHubSecretScanningCustomPatternToCreateBuilder builder() {
        return new GitHubSecretScanningCustomPatternToCreateBuilder();
    }

    public static GitHubSecretScanningCustomPatternToCreateBuilder builder(final GitHubSecretScanningCustomPatternToCreate from) {
        return new GitHubSecretScanningCustomPatternToCreateBuilder()
                .name(from.name())
                .pattern(from.pattern())
                .startDelimiter(from.startDelimiter())
                .endDelimiter(from.endDelimiter())
                .mustMatch(from.mustMatch())
                .mustNotMatch(from.mustNotMatch());
    }

    public GitHubSecretScanningCustomPatternToCreateBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubSecretScanningCustomPatternToCreateBuilder pattern(final String pattern) {
        this.pattern = pattern;
        return this;
    }

    public GitHubSecretScanningCustomPatternToCreateBuilder startDelimiter(final String startDelimiter) {
        this.startDelimiter = startDelimiter;
        return this;
    }

    public GitHubSecretScanningCustomPatternToCreateBuilder endDelimiter(final String endDelimiter) {
        this.endDelimiter = endDelimiter;
        return this;
    }

    public GitHubSecretScanningCustomPatternToCreateBuilder mustMatch(final List<String> mustMatch) {
        this.mustMatch = mustMatch;
        return this;
    }

    public GitHubSecretScanningCustomPatternToCreateBuilder mustNotMatch(final List<String> mustNotMatch) {
        this.mustNotMatch = mustNotMatch;
        return this;
    }

    public GitHubSecretScanningCustomPatternToCreate build() {
        return new GitHubSecretScanningCustomPatternToCreate(name, pattern, startDelimiter, endDelimiter, mustMatch, mustNotMatch);
    }
}
