package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubServerStatisticsGheStatsCommentsBuilder {

    private Integer totalCommitComments;
    private Integer totalGistComments;
    private Integer totalIssueComments;
    private Integer totalPullRequestComments;

    private GitHubServerStatisticsGheStatsCommentsBuilder() {}

    public static GitHubServerStatisticsGheStatsCommentsBuilder builder() {
        return new GitHubServerStatisticsGheStatsCommentsBuilder();
    }

    public static GitHubServerStatisticsGheStatsCommentsBuilder builder(final GitHubServerStatisticsGheStatsComments from) {
        return new GitHubServerStatisticsGheStatsCommentsBuilder()
                .totalCommitComments(from.totalCommitComments())
                .totalGistComments(from.totalGistComments())
                .totalIssueComments(from.totalIssueComments())
                .totalPullRequestComments(from.totalPullRequestComments());
    }

    public GitHubServerStatisticsGheStatsCommentsBuilder totalCommitComments(final Integer totalCommitComments) {
        this.totalCommitComments = totalCommitComments;
        return this;
    }

    public GitHubServerStatisticsGheStatsCommentsBuilder totalGistComments(final Integer totalGistComments) {
        this.totalGistComments = totalGistComments;
        return this;
    }

    public GitHubServerStatisticsGheStatsCommentsBuilder totalIssueComments(final Integer totalIssueComments) {
        this.totalIssueComments = totalIssueComments;
        return this;
    }

    public GitHubServerStatisticsGheStatsCommentsBuilder totalPullRequestComments(final Integer totalPullRequestComments) {
        this.totalPullRequestComments = totalPullRequestComments;
        return this;
    }

    public GitHubServerStatisticsGheStatsComments build() {
        return new GitHubServerStatisticsGheStatsComments(totalCommitComments, totalGistComments, totalIssueComments, totalPullRequestComments);
    }
}
