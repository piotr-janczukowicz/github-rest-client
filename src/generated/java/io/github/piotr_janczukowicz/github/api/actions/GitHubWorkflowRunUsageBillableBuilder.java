package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWorkflowRunUsageBillableBuilder {

    private GitHubWorkflowRunUsageBillableOs ubuntu;
    private GitHubWorkflowRunUsageBillableOs macos;
    private GitHubWorkflowRunUsageBillableOs windows;

    private GitHubWorkflowRunUsageBillableBuilder() {}

    public static GitHubWorkflowRunUsageBillableBuilder builder() {
        return new GitHubWorkflowRunUsageBillableBuilder();
    }

    public static GitHubWorkflowRunUsageBillableBuilder builder(final GitHubWorkflowRunUsageBillable from) {
        return new GitHubWorkflowRunUsageBillableBuilder()
                .ubuntu(from.ubuntu())
                .macos(from.macos())
                .windows(from.windows());
    }

    public GitHubWorkflowRunUsageBillableBuilder ubuntu(final GitHubWorkflowRunUsageBillableOs ubuntu) {
        this.ubuntu = ubuntu;
        return this;
    }

    public GitHubWorkflowRunUsageBillableBuilder macos(final GitHubWorkflowRunUsageBillableOs macos) {
        this.macos = macos;
        return this;
    }

    public GitHubWorkflowRunUsageBillableBuilder windows(final GitHubWorkflowRunUsageBillableOs windows) {
        this.windows = windows;
        return this;
    }

    public GitHubWorkflowRunUsageBillable build() {
        return new GitHubWorkflowRunUsageBillable(ubuntu, macos, windows);
    }
}
