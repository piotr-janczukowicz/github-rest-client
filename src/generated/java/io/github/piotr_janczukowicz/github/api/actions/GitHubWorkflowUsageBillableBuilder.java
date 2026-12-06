package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWorkflowUsageBillableBuilder {

    private GitHubWorkflowUsageBillableOs ubuntu;
    private GitHubWorkflowUsageBillableOs macos;
    private GitHubWorkflowUsageBillableOs windows;

    private GitHubWorkflowUsageBillableBuilder() {}

    public static GitHubWorkflowUsageBillableBuilder builder() {
        return new GitHubWorkflowUsageBillableBuilder();
    }

    public static GitHubWorkflowUsageBillableBuilder builder(final GitHubWorkflowUsageBillable from) {
        return new GitHubWorkflowUsageBillableBuilder()
                .ubuntu(from.ubuntu())
                .macos(from.macos())
                .windows(from.windows());
    }

    public GitHubWorkflowUsageBillableBuilder ubuntu(final GitHubWorkflowUsageBillableOs ubuntu) {
        this.ubuntu = ubuntu;
        return this;
    }

    public GitHubWorkflowUsageBillableBuilder macos(final GitHubWorkflowUsageBillableOs macos) {
        this.macos = macos;
        return this;
    }

    public GitHubWorkflowUsageBillableBuilder windows(final GitHubWorkflowUsageBillableOs windows) {
        this.windows = windows;
        return this;
    }

    public GitHubWorkflowUsageBillable build() {
        return new GitHubWorkflowUsageBillable(ubuntu, macos, windows);
    }
}
