package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetWorkflowRunAttemptFilterBuilder {

    private Boolean excludePullRequests;

    private GitHubGetWorkflowRunAttemptFilterBuilder() {}

    public static GitHubGetWorkflowRunAttemptFilterBuilder builder() {
        return new GitHubGetWorkflowRunAttemptFilterBuilder();
    }

    public static GitHubGetWorkflowRunAttemptFilterBuilder builder(final GitHubGetWorkflowRunAttemptFilter from) {
        return new GitHubGetWorkflowRunAttemptFilterBuilder()
                .excludePullRequests(from.excludePullRequests());
    }

    public GitHubGetWorkflowRunAttemptFilterBuilder excludePullRequests(final Boolean excludePullRequests) {
        this.excludePullRequests = excludePullRequests;
        return this;
    }

    public GitHubGetWorkflowRunAttemptFilter build() {
        return new GitHubGetWorkflowRunAttemptFilter(excludePullRequests);
    }
}
