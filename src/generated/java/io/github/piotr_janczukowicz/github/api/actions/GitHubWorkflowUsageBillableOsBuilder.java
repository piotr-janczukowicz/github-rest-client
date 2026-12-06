package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWorkflowUsageBillableOsBuilder {

    private Long totalMs;

    private GitHubWorkflowUsageBillableOsBuilder() {}

    public static GitHubWorkflowUsageBillableOsBuilder builder() {
        return new GitHubWorkflowUsageBillableOsBuilder();
    }

    public static GitHubWorkflowUsageBillableOsBuilder builder(final GitHubWorkflowUsageBillableOs from) {
        return new GitHubWorkflowUsageBillableOsBuilder()
                .totalMs(from.totalMs());
    }

    public GitHubWorkflowUsageBillableOsBuilder totalMs(final Long totalMs) {
        this.totalMs = totalMs;
        return this;
    }

    public GitHubWorkflowUsageBillableOs build() {
        return new GitHubWorkflowUsageBillableOs(totalMs);
    }
}
