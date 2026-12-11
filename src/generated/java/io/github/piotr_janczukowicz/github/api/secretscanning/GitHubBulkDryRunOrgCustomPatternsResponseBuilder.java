package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBulkDryRunOrgCustomPatternsResponseBuilder {

    private long dryRunId;

    private GitHubBulkDryRunOrgCustomPatternsResponseBuilder() {}

    public static GitHubBulkDryRunOrgCustomPatternsResponseBuilder builder() {
        return new GitHubBulkDryRunOrgCustomPatternsResponseBuilder();
    }

    public static GitHubBulkDryRunOrgCustomPatternsResponseBuilder builder(final GitHubBulkDryRunOrgCustomPatternsResponse from) {
        return new GitHubBulkDryRunOrgCustomPatternsResponseBuilder()
                .dryRunId(from.dryRunId());
    }

    public GitHubBulkDryRunOrgCustomPatternsResponseBuilder dryRunId(final long dryRunId) {
        this.dryRunId = dryRunId;
        return this;
    }

    public GitHubBulkDryRunOrgCustomPatternsResponse build() {
        return new GitHubBulkDryRunOrgCustomPatternsResponse(dryRunId);
    }
}
