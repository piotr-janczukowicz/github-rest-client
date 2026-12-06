package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubBulkCreateEnterpriseCustomPatternsResultBuilder {

    private List<GitHubSecretScanningCustomPattern> createdPatterns;

    private GitHubBulkCreateEnterpriseCustomPatternsResultBuilder() {}

    public static GitHubBulkCreateEnterpriseCustomPatternsResultBuilder builder() {
        return new GitHubBulkCreateEnterpriseCustomPatternsResultBuilder();
    }

    public static GitHubBulkCreateEnterpriseCustomPatternsResultBuilder builder(final GitHubBulkCreateEnterpriseCustomPatternsResult from) {
        return new GitHubBulkCreateEnterpriseCustomPatternsResultBuilder()
                .createdPatterns(from.createdPatterns());
    }

    public GitHubBulkCreateEnterpriseCustomPatternsResultBuilder createdPatterns(final List<GitHubSecretScanningCustomPattern> createdPatterns) {
        this.createdPatterns = createdPatterns;
        return this;
    }

    public GitHubBulkCreateEnterpriseCustomPatternsResult build() {
        return new GitHubBulkCreateEnterpriseCustomPatternsResult(createdPatterns);
    }
}
