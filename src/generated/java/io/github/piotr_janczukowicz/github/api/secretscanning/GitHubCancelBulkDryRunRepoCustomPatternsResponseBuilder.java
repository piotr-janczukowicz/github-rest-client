package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCancelBulkDryRunRepoCustomPatternsResponseBuilder {

    private long dryRunId;
    private GitHubCancelBulkDryRunRepoCustomPatternsResponseStatus status;

    private GitHubCancelBulkDryRunRepoCustomPatternsResponseBuilder() {}

    public static GitHubCancelBulkDryRunRepoCustomPatternsResponseBuilder builder() {
        return new GitHubCancelBulkDryRunRepoCustomPatternsResponseBuilder();
    }

    public static GitHubCancelBulkDryRunRepoCustomPatternsResponseBuilder builder(final GitHubCancelBulkDryRunRepoCustomPatternsResponse from) {
        return new GitHubCancelBulkDryRunRepoCustomPatternsResponseBuilder()
                .dryRunId(from.dryRunId())
                .status(from.status());
    }

    public GitHubCancelBulkDryRunRepoCustomPatternsResponseBuilder dryRunId(final long dryRunId) {
        this.dryRunId = dryRunId;
        return this;
    }

    public GitHubCancelBulkDryRunRepoCustomPatternsResponseBuilder status(final GitHubCancelBulkDryRunRepoCustomPatternsResponseStatus status) {
        this.status = status;
        return this;
    }

    public GitHubCancelBulkDryRunRepoCustomPatternsResponse build() {
        return new GitHubCancelBulkDryRunRepoCustomPatternsResponse(dryRunId, status);
    }
}
