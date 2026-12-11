package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBulkDryRunRepoCustomPatternsResponseBuilder {

    private long dryRunId;

    private GitHubBulkDryRunRepoCustomPatternsResponseBuilder() {}

    public static GitHubBulkDryRunRepoCustomPatternsResponseBuilder builder() {
        return new GitHubBulkDryRunRepoCustomPatternsResponseBuilder();
    }

    public static GitHubBulkDryRunRepoCustomPatternsResponseBuilder builder(final GitHubBulkDryRunRepoCustomPatternsResponse from) {
        return new GitHubBulkDryRunRepoCustomPatternsResponseBuilder()
                .dryRunId(from.dryRunId());
    }

    public GitHubBulkDryRunRepoCustomPatternsResponseBuilder dryRunId(final long dryRunId) {
        this.dryRunId = dryRunId;
        return this;
    }

    public GitHubBulkDryRunRepoCustomPatternsResponse build() {
        return new GitHubBulkDryRunRepoCustomPatternsResponse(dryRunId);
    }
}
