package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSubIssuesSummaryBuilder {

    private int total;
    private int completed;
    private int percentCompleted;

    private GitHubSubIssuesSummaryBuilder() {}

    public static GitHubSubIssuesSummaryBuilder builder() {
        return new GitHubSubIssuesSummaryBuilder();
    }

    public static GitHubSubIssuesSummaryBuilder builder(final GitHubSubIssuesSummary from) {
        return new GitHubSubIssuesSummaryBuilder()
                .total(from.total())
                .completed(from.completed())
                .percentCompleted(from.percentCompleted());
    }

    public GitHubSubIssuesSummaryBuilder total(final int total) {
        this.total = total;
        return this;
    }

    public GitHubSubIssuesSummaryBuilder completed(final int completed) {
        this.completed = completed;
        return this;
    }

    public GitHubSubIssuesSummaryBuilder percentCompleted(final int percentCompleted) {
        this.percentCompleted = percentCompleted;
        return this;
    }

    public GitHubSubIssuesSummary build() {
        return new GitHubSubIssuesSummary(total, completed, percentCompleted);
    }
}
