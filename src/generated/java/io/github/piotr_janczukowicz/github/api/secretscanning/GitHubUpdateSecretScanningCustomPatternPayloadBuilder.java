package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubUpdateSecretScanningCustomPatternPayloadBuilder {

    private String pattern;
    private String startDelimiter;
    private String endDelimiter;
    private List<String> mustMatch;
    private List<String> mustNotMatch;
    private OptionalNull<String> customPatternVersion;

    private GitHubUpdateSecretScanningCustomPatternPayloadBuilder() {}

    public static GitHubUpdateSecretScanningCustomPatternPayloadBuilder builder() {
        return new GitHubUpdateSecretScanningCustomPatternPayloadBuilder();
    }

    public static GitHubUpdateSecretScanningCustomPatternPayloadBuilder builder(final GitHubUpdateSecretScanningCustomPatternPayload from) {
        return new GitHubUpdateSecretScanningCustomPatternPayloadBuilder()
                .pattern(from.pattern())
                .startDelimiter(from.startDelimiter())
                .endDelimiter(from.endDelimiter())
                .mustMatch(from.mustMatch())
                .mustNotMatch(from.mustNotMatch())
                .customPatternVersion(from.customPatternVersion());
    }

    public GitHubUpdateSecretScanningCustomPatternPayloadBuilder pattern(final String pattern) {
        this.pattern = pattern;
        return this;
    }

    public GitHubUpdateSecretScanningCustomPatternPayloadBuilder startDelimiter(final String startDelimiter) {
        this.startDelimiter = startDelimiter;
        return this;
    }

    public GitHubUpdateSecretScanningCustomPatternPayloadBuilder endDelimiter(final String endDelimiter) {
        this.endDelimiter = endDelimiter;
        return this;
    }

    public GitHubUpdateSecretScanningCustomPatternPayloadBuilder mustMatch(final List<String> mustMatch) {
        this.mustMatch = mustMatch;
        return this;
    }

    public GitHubUpdateSecretScanningCustomPatternPayloadBuilder mustNotMatch(final List<String> mustNotMatch) {
        this.mustNotMatch = mustNotMatch;
        return this;
    }

    public GitHubUpdateSecretScanningCustomPatternPayloadBuilder customPatternVersion(final OptionalNull<String> customPatternVersion) {
        this.customPatternVersion = customPatternVersion;
        return this;
    }

    public GitHubUpdateSecretScanningCustomPatternPayload build() {
        return new GitHubUpdateSecretScanningCustomPatternPayload(pattern, startDelimiter, endDelimiter, mustMatch, mustNotMatch, customPatternVersion);
    }
}
