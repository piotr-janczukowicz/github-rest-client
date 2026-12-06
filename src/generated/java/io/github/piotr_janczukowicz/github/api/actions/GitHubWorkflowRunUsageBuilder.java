package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWorkflowRunUsageBuilder {

    private GitHubWorkflowRunUsageBillable billable;
    private Long runDurationMs;

    private GitHubWorkflowRunUsageBuilder() {}

    public static GitHubWorkflowRunUsageBuilder builder() {
        return new GitHubWorkflowRunUsageBuilder();
    }

    public static GitHubWorkflowRunUsageBuilder builder(final GitHubWorkflowRunUsage from) {
        return new GitHubWorkflowRunUsageBuilder()
                .billable(from.billable())
                .runDurationMs(from.runDurationMs());
    }

    public GitHubWorkflowRunUsageBuilder billable(final GitHubWorkflowRunUsageBillable billable) {
        this.billable = billable;
        return this;
    }

    public GitHubWorkflowRunUsageBuilder runDurationMs(final Long runDurationMs) {
        this.runDurationMs = runDurationMs;
        return this;
    }

    public GitHubWorkflowRunUsage build() {
        return new GitHubWorkflowRunUsage(billable, runDurationMs);
    }
}
