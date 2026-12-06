package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetWorkflowRunFilterBuilder {

    private Boolean excludePullRequests;

    private GitHubGetWorkflowRunFilterBuilder() {}

    public static GitHubGetWorkflowRunFilterBuilder builder() {
        return new GitHubGetWorkflowRunFilterBuilder();
    }

    public static GitHubGetWorkflowRunFilterBuilder builder(final GitHubGetWorkflowRunFilter from) {
        return new GitHubGetWorkflowRunFilterBuilder()
                .excludePullRequests(from.excludePullRequests());
    }

    public GitHubGetWorkflowRunFilterBuilder excludePullRequests(final Boolean excludePullRequests) {
        this.excludePullRequests = excludePullRequests;
        return this;
    }

    public GitHubGetWorkflowRunFilter build() {
        return new GitHubGetWorkflowRunFilter(excludePullRequests);
    }
}
