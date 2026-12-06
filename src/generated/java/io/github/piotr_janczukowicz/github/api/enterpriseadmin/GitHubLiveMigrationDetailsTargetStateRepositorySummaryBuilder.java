package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLiveMigrationDetailsTargetStateRepositorySummaryBuilder {

    private String namespace;
    private String repository;
    private long total;
    private long totalBackfill;
    private long totalLiveUpdate;
    private long totalProcessed;
    private long totalFailed;
    private long totalPending;
    private long totalEligible;
    private long totalAcknowledged;
    private boolean initialGitPushComplete;
    private GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfill backfill;
    private GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdate liveUpdate;

    private GitHubLiveMigrationDetailsTargetStateRepositorySummaryBuilder() {}

    public static GitHubLiveMigrationDetailsTargetStateRepositorySummaryBuilder builder() {
        return new GitHubLiveMigrationDetailsTargetStateRepositorySummaryBuilder();
    }

    public static GitHubLiveMigrationDetailsTargetStateRepositorySummaryBuilder builder(final GitHubLiveMigrationDetailsTargetStateRepositorySummary from) {
        return new GitHubLiveMigrationDetailsTargetStateRepositorySummaryBuilder()
                .namespace(from.namespace())
                .repository(from.repository())
                .total(from.total())
                .totalBackfill(from.totalBackfill())
                .totalLiveUpdate(from.totalLiveUpdate())
                .totalProcessed(from.totalProcessed())
                .totalFailed(from.totalFailed())
                .totalPending(from.totalPending())
                .totalEligible(from.totalEligible())
                .totalAcknowledged(from.totalAcknowledged())
                .initialGitPushComplete(from.initialGitPushComplete())
                .backfill(from.backfill())
                .liveUpdate(from.liveUpdate());
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryBuilder namespace(final String namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryBuilder repository(final String repository) {
        this.repository = repository;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryBuilder total(final long total) {
        this.total = total;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryBuilder totalBackfill(final long totalBackfill) {
        this.totalBackfill = totalBackfill;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryBuilder totalLiveUpdate(final long totalLiveUpdate) {
        this.totalLiveUpdate = totalLiveUpdate;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryBuilder totalProcessed(final long totalProcessed) {
        this.totalProcessed = totalProcessed;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryBuilder totalFailed(final long totalFailed) {
        this.totalFailed = totalFailed;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryBuilder totalPending(final long totalPending) {
        this.totalPending = totalPending;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryBuilder totalEligible(final long totalEligible) {
        this.totalEligible = totalEligible;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryBuilder totalAcknowledged(final long totalAcknowledged) {
        this.totalAcknowledged = totalAcknowledged;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryBuilder initialGitPushComplete(final boolean initialGitPushComplete) {
        this.initialGitPushComplete = initialGitPushComplete;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryBuilder backfill(final GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfill backfill) {
        this.backfill = backfill;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryBuilder liveUpdate(final GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdate liveUpdate) {
        this.liveUpdate = liveUpdate;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositorySummary build() {
        return new GitHubLiveMigrationDetailsTargetStateRepositorySummary(namespace, repository, total, totalBackfill, totalLiveUpdate, totalProcessed, totalFailed, totalPending, totalEligible, totalAcknowledged, initialGitPushComplete, backfill, liveUpdate);
    }
}
