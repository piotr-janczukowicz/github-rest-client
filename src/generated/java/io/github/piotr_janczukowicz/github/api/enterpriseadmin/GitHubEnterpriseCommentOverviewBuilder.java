package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseCommentOverviewBuilder {

    private int totalCommitComments;
    private int totalGistComments;
    private int totalIssueComments;
    private int totalPullRequestComments;

    private GitHubEnterpriseCommentOverviewBuilder() {}

    public static GitHubEnterpriseCommentOverviewBuilder builder() {
        return new GitHubEnterpriseCommentOverviewBuilder();
    }

    public static GitHubEnterpriseCommentOverviewBuilder builder(final GitHubEnterpriseCommentOverview from) {
        return new GitHubEnterpriseCommentOverviewBuilder()
                .totalCommitComments(from.totalCommitComments())
                .totalGistComments(from.totalGistComments())
                .totalIssueComments(from.totalIssueComments())
                .totalPullRequestComments(from.totalPullRequestComments());
    }

    public GitHubEnterpriseCommentOverviewBuilder totalCommitComments(final int totalCommitComments) {
        this.totalCommitComments = totalCommitComments;
        return this;
    }

    public GitHubEnterpriseCommentOverviewBuilder totalGistComments(final int totalGistComments) {
        this.totalGistComments = totalGistComments;
        return this;
    }

    public GitHubEnterpriseCommentOverviewBuilder totalIssueComments(final int totalIssueComments) {
        this.totalIssueComments = totalIssueComments;
        return this;
    }

    public GitHubEnterpriseCommentOverviewBuilder totalPullRequestComments(final int totalPullRequestComments) {
        this.totalPullRequestComments = totalPullRequestComments;
        return this;
    }

    public GitHubEnterpriseCommentOverview build() {
        return new GitHubEnterpriseCommentOverview(totalCommitComments, totalGistComments, totalIssueComments, totalPullRequestComments);
    }
}
