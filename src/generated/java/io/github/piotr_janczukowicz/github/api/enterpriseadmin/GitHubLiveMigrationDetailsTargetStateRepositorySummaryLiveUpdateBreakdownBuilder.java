package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdownBuilder {

    private String state;
    private String kind;
    private String type;
    private long count;

    private GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdownBuilder() {}

    public static GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdownBuilder builder() {
        return new GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdownBuilder();
    }

    public static GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdownBuilder builder(final GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdown from) {
        return new GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdownBuilder()
                .state(from.state())
                .kind(from.kind())
                .type(from.type())
                .count(from.count());
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdownBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdownBuilder kind(final String kind) {
        this.kind = kind;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdownBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdownBuilder count(final long count) {
        this.count = count;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdown build() {
        return new GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdown(state, kind, type, count);
    }
}
