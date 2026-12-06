package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBuilder {

    private long total;
    private long totalPending;
    private long totalProcessed;
    private long totalFailed;
    private long totalEligible;
    private long totalAcknowledged;
    private List<GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdown> breakdown;

    private GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBuilder() {}

    public static GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBuilder builder() {
        return new GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBuilder();
    }

    public static GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBuilder builder(final GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfill from) {
        return new GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBuilder()
                .total(from.total())
                .totalPending(from.totalPending())
                .totalProcessed(from.totalProcessed())
                .totalFailed(from.totalFailed())
                .totalEligible(from.totalEligible())
                .totalAcknowledged(from.totalAcknowledged())
                .breakdown(from.breakdown());
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBuilder total(final long total) {
        this.total = total;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBuilder totalPending(final long totalPending) {
        this.totalPending = totalPending;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBuilder totalProcessed(final long totalProcessed) {
        this.totalProcessed = totalProcessed;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBuilder totalFailed(final long totalFailed) {
        this.totalFailed = totalFailed;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBuilder totalEligible(final long totalEligible) {
        this.totalEligible = totalEligible;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBuilder totalAcknowledged(final long totalAcknowledged) {
        this.totalAcknowledged = totalAcknowledged;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBuilder breakdown(final List<GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdown> breakdown) {
        this.breakdown = breakdown;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfill build() {
        return new GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfill(total, totalPending, totalProcessed, totalFailed, totalEligible, totalAcknowledged, breakdown);
    }
}
