package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubServerStatisticsGheStatsIssuesBuilder {

    private Integer totalIssues;
    private Integer openIssues;
    private Integer closedIssues;

    private GitHubServerStatisticsGheStatsIssuesBuilder() {}

    public static GitHubServerStatisticsGheStatsIssuesBuilder builder() {
        return new GitHubServerStatisticsGheStatsIssuesBuilder();
    }

    public static GitHubServerStatisticsGheStatsIssuesBuilder builder(final GitHubServerStatisticsGheStatsIssues from) {
        return new GitHubServerStatisticsGheStatsIssuesBuilder()
                .totalIssues(from.totalIssues())
                .openIssues(from.openIssues())
                .closedIssues(from.closedIssues());
    }

    public GitHubServerStatisticsGheStatsIssuesBuilder totalIssues(final Integer totalIssues) {
        this.totalIssues = totalIssues;
        return this;
    }

    public GitHubServerStatisticsGheStatsIssuesBuilder openIssues(final Integer openIssues) {
        this.openIssues = openIssues;
        return this;
    }

    public GitHubServerStatisticsGheStatsIssuesBuilder closedIssues(final Integer closedIssues) {
        this.closedIssues = closedIssues;
        return this;
    }

    public GitHubServerStatisticsGheStatsIssues build() {
        return new GitHubServerStatisticsGheStatsIssues(totalIssues, openIssues, closedIssues);
    }
}
