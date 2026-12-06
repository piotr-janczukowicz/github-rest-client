package io.github.piotr_janczukowicz.github.api.campaigns;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCampaignSummaryAlertStatsBuilder {

    private int openCount;
    private int closedCount;
    private int inProgressCount;

    private GitHubCampaignSummaryAlertStatsBuilder() {}

    public static GitHubCampaignSummaryAlertStatsBuilder builder() {
        return new GitHubCampaignSummaryAlertStatsBuilder();
    }

    public static GitHubCampaignSummaryAlertStatsBuilder builder(final GitHubCampaignSummaryAlertStats from) {
        return new GitHubCampaignSummaryAlertStatsBuilder()
                .openCount(from.openCount())
                .closedCount(from.closedCount())
                .inProgressCount(from.inProgressCount());
    }

    public GitHubCampaignSummaryAlertStatsBuilder openCount(final int openCount) {
        this.openCount = openCount;
        return this;
    }

    public GitHubCampaignSummaryAlertStatsBuilder closedCount(final int closedCount) {
        this.closedCount = closedCount;
        return this;
    }

    public GitHubCampaignSummaryAlertStatsBuilder inProgressCount(final int inProgressCount) {
        this.inProgressCount = inProgressCount;
        return this;
    }

    public GitHubCampaignSummaryAlertStats build() {
        return new GitHubCampaignSummaryAlertStats(openCount, closedCount, inProgressCount);
    }
}
