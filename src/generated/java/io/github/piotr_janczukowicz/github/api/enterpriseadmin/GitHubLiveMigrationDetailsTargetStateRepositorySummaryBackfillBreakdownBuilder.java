package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdownBuilder {

    private String state;
    private String kind;
    private String type;
    private long count;

    private GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdownBuilder() {}

    public static GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdownBuilder builder() {
        return new GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdownBuilder();
    }

    public static GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdownBuilder builder(final GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdown from) {
        return new GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdownBuilder()
                .state(from.state())
                .kind(from.kind())
                .type(from.type())
                .count(from.count());
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdownBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdownBuilder kind(final String kind) {
        this.kind = kind;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdownBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdownBuilder count(final long count) {
        this.count = count;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdown build() {
        return new GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdown(state, kind, type, count);
    }
}
