package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWorkflowUsageBuilder {

    private GitHubWorkflowUsageBillable billable;

    private GitHubWorkflowUsageBuilder() {}

    public static GitHubWorkflowUsageBuilder builder() {
        return new GitHubWorkflowUsageBuilder();
    }

    public static GitHubWorkflowUsageBuilder builder(final GitHubWorkflowUsage from) {
        return new GitHubWorkflowUsageBuilder()
                .billable(from.billable());
    }

    public GitHubWorkflowUsageBuilder billable(final GitHubWorkflowUsageBillable billable) {
        this.billable = billable;
        return this;
    }

    public GitHubWorkflowUsage build() {
        return new GitHubWorkflowUsage(billable);
    }
}
