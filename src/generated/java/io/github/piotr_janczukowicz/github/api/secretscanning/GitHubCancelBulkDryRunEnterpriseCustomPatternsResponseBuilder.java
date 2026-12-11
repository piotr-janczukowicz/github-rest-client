package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCancelBulkDryRunEnterpriseCustomPatternsResponseBuilder {

    private long dryRunId;
    private GitHubCancelBulkDryRunEnterpriseCustomPatternsResponseStatus status;

    private GitHubCancelBulkDryRunEnterpriseCustomPatternsResponseBuilder() {}

    public static GitHubCancelBulkDryRunEnterpriseCustomPatternsResponseBuilder builder() {
        return new GitHubCancelBulkDryRunEnterpriseCustomPatternsResponseBuilder();
    }

    public static GitHubCancelBulkDryRunEnterpriseCustomPatternsResponseBuilder builder(final GitHubCancelBulkDryRunEnterpriseCustomPatternsResponse from) {
        return new GitHubCancelBulkDryRunEnterpriseCustomPatternsResponseBuilder()
                .dryRunId(from.dryRunId())
                .status(from.status());
    }

    public GitHubCancelBulkDryRunEnterpriseCustomPatternsResponseBuilder dryRunId(final long dryRunId) {
        this.dryRunId = dryRunId;
        return this;
    }

    public GitHubCancelBulkDryRunEnterpriseCustomPatternsResponseBuilder status(final GitHubCancelBulkDryRunEnterpriseCustomPatternsResponseStatus status) {
        this.status = status;
        return this;
    }

    public GitHubCancelBulkDryRunEnterpriseCustomPatternsResponse build() {
        return new GitHubCancelBulkDryRunEnterpriseCustomPatternsResponse(dryRunId, status);
    }
}
