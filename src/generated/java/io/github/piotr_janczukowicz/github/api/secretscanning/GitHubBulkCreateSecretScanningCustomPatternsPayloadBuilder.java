package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubBulkCreateSecretScanningCustomPatternsPayloadBuilder {

    private List<GitHubSecretScanningCustomPatternToCreate> patterns;

    private GitHubBulkCreateSecretScanningCustomPatternsPayloadBuilder() {}

    public static GitHubBulkCreateSecretScanningCustomPatternsPayloadBuilder builder() {
        return new GitHubBulkCreateSecretScanningCustomPatternsPayloadBuilder();
    }

    public static GitHubBulkCreateSecretScanningCustomPatternsPayloadBuilder builder(final GitHubBulkCreateSecretScanningCustomPatternsPayload from) {
        return new GitHubBulkCreateSecretScanningCustomPatternsPayloadBuilder()
                .patterns(from.patterns());
    }

    public GitHubBulkCreateSecretScanningCustomPatternsPayloadBuilder patterns(final List<GitHubSecretScanningCustomPatternToCreate> patterns) {
        this.patterns = patterns;
        return this;
    }

    public GitHubBulkCreateSecretScanningCustomPatternsPayload build() {
        return new GitHubBulkCreateSecretScanningCustomPatternsPayload(patterns);
    }
}
