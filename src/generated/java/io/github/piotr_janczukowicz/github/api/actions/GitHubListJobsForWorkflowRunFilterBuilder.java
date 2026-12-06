package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListJobsForWorkflowRunFilterBuilder {

    private GitHubJobFilterMode filter;

    private GitHubListJobsForWorkflowRunFilterBuilder() {}

    public static GitHubListJobsForWorkflowRunFilterBuilder builder() {
        return new GitHubListJobsForWorkflowRunFilterBuilder();
    }

    public static GitHubListJobsForWorkflowRunFilterBuilder builder(final GitHubListJobsForWorkflowRunFilter from) {
        return new GitHubListJobsForWorkflowRunFilterBuilder()
                .filter(from.filter());
    }

    public GitHubListJobsForWorkflowRunFilterBuilder filter(final GitHubJobFilterMode filter) {
        this.filter = filter;
        return this;
    }

    public GitHubListJobsForWorkflowRunFilter build() {
        return new GitHubListJobsForWorkflowRunFilter(filter);
    }
}
