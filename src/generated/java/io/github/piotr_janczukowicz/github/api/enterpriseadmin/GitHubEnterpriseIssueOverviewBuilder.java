package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseIssueOverviewBuilder {

    private int totalIssues;
    private int openIssues;
    private int closedIssues;

    private GitHubEnterpriseIssueOverviewBuilder() {}

    public static GitHubEnterpriseIssueOverviewBuilder builder() {
        return new GitHubEnterpriseIssueOverviewBuilder();
    }

    public static GitHubEnterpriseIssueOverviewBuilder builder(final GitHubEnterpriseIssueOverview from) {
        return new GitHubEnterpriseIssueOverviewBuilder()
                .totalIssues(from.totalIssues())
                .openIssues(from.openIssues())
                .closedIssues(from.closedIssues());
    }

    public GitHubEnterpriseIssueOverviewBuilder totalIssues(final int totalIssues) {
        this.totalIssues = totalIssues;
        return this;
    }

    public GitHubEnterpriseIssueOverviewBuilder openIssues(final int openIssues) {
        this.openIssues = openIssues;
        return this;
    }

    public GitHubEnterpriseIssueOverviewBuilder closedIssues(final int closedIssues) {
        this.closedIssues = closedIssues;
        return this;
    }

    public GitHubEnterpriseIssueOverview build() {
        return new GitHubEnterpriseIssueOverview(totalIssues, openIssues, closedIssues);
    }
}
