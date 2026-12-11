package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCancelBulkDryRunOrgCustomPatternsResponseBuilder {

    private long dryRunId;
    private GitHubCancelBulkDryRunOrgCustomPatternsResponseStatus status;

    private GitHubCancelBulkDryRunOrgCustomPatternsResponseBuilder() {}

    public static GitHubCancelBulkDryRunOrgCustomPatternsResponseBuilder builder() {
        return new GitHubCancelBulkDryRunOrgCustomPatternsResponseBuilder();
    }

    public static GitHubCancelBulkDryRunOrgCustomPatternsResponseBuilder builder(final GitHubCancelBulkDryRunOrgCustomPatternsResponse from) {
        return new GitHubCancelBulkDryRunOrgCustomPatternsResponseBuilder()
                .dryRunId(from.dryRunId())
                .status(from.status());
    }

    public GitHubCancelBulkDryRunOrgCustomPatternsResponseBuilder dryRunId(final long dryRunId) {
        this.dryRunId = dryRunId;
        return this;
    }

    public GitHubCancelBulkDryRunOrgCustomPatternsResponseBuilder status(final GitHubCancelBulkDryRunOrgCustomPatternsResponseStatus status) {
        this.status = status;
        return this;
    }

    public GitHubCancelBulkDryRunOrgCustomPatternsResponse build() {
        return new GitHubCancelBulkDryRunOrgCustomPatternsResponse(dryRunId, status);
    }
}
