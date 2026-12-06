package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBuilder {

    private long total;
    private long totalPending;
    private long totalProcessed;
    private long totalFailed;
    private long totalEligible;
    private long totalAcknowledged;
    private List<GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdown> breakdown;

    private GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBuilder() {}

    public static GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBuilder builder() {
        return new GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBuilder();
    }

    public static GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBuilder builder(final GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdate from) {
        return new GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBuilder()
                .total(from.total())
                .totalPending(from.totalPending())
                .totalProcessed(from.totalProcessed())
                .totalFailed(from.totalFailed())
                .totalEligible(from.totalEligible())
                .totalAcknowledged(from.totalAcknowledged())
                .breakdown(from.breakdown());
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBuilder total(final long total) {
        this.total = total;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBuilder totalPending(final long totalPending) {
        this.totalPending = totalPending;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBuilder totalProcessed(final long totalProcessed) {
        this.totalProcessed = totalProcessed;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBuilder totalFailed(final long totalFailed) {
        this.totalFailed = totalFailed;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBuilder totalEligible(final long totalEligible) {
        this.totalEligible = totalEligible;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBuilder totalAcknowledged(final long totalAcknowledged) {
        this.totalAcknowledged = totalAcknowledged;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBuilder breakdown(final List<GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdown> breakdown) {
        this.breakdown = breakdown;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdate build() {
        return new GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdate(total, totalPending, totalProcessed, totalFailed, totalEligible, totalAcknowledged, breakdown);
    }
}
