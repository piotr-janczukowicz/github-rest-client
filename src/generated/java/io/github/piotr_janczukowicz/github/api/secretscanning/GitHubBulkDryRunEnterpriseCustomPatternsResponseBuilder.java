package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBulkDryRunEnterpriseCustomPatternsResponseBuilder {

    private long dryRunId;

    private GitHubBulkDryRunEnterpriseCustomPatternsResponseBuilder() {}

    public static GitHubBulkDryRunEnterpriseCustomPatternsResponseBuilder builder() {
        return new GitHubBulkDryRunEnterpriseCustomPatternsResponseBuilder();
    }

    public static GitHubBulkDryRunEnterpriseCustomPatternsResponseBuilder builder(final GitHubBulkDryRunEnterpriseCustomPatternsResponse from) {
        return new GitHubBulkDryRunEnterpriseCustomPatternsResponseBuilder()
                .dryRunId(from.dryRunId());
    }

    public GitHubBulkDryRunEnterpriseCustomPatternsResponseBuilder dryRunId(final long dryRunId) {
        this.dryRunId = dryRunId;
        return this;
    }

    public GitHubBulkDryRunEnterpriseCustomPatternsResponse build() {
        return new GitHubBulkDryRunEnterpriseCustomPatternsResponse(dryRunId);
    }
}
