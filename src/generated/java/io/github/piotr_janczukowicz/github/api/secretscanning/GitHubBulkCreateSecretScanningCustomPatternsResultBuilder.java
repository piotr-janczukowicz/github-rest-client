package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubBulkCreateSecretScanningCustomPatternsResultBuilder {

    private List<GitHubSecretScanningCustomPattern> createdPatterns;

    private GitHubBulkCreateSecretScanningCustomPatternsResultBuilder() {}

    public static GitHubBulkCreateSecretScanningCustomPatternsResultBuilder builder() {
        return new GitHubBulkCreateSecretScanningCustomPatternsResultBuilder();
    }

    public static GitHubBulkCreateSecretScanningCustomPatternsResultBuilder builder(final GitHubBulkCreateSecretScanningCustomPatternsResult from) {
        return new GitHubBulkCreateSecretScanningCustomPatternsResultBuilder()
                .createdPatterns(from.createdPatterns());
    }

    public GitHubBulkCreateSecretScanningCustomPatternsResultBuilder createdPatterns(final List<GitHubSecretScanningCustomPattern> createdPatterns) {
        this.createdPatterns = createdPatterns;
        return this;
    }

    public GitHubBulkCreateSecretScanningCustomPatternsResult build() {
        return new GitHubBulkCreateSecretScanningCustomPatternsResult(createdPatterns);
    }
}
