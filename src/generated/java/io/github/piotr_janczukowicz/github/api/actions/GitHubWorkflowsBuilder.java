package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWorkflowsBuilder {

    private int totalCount;
    private List<GitHubWorkflow> workflows;

    private GitHubWorkflowsBuilder() {}

    public static GitHubWorkflowsBuilder builder() {
        return new GitHubWorkflowsBuilder();
    }

    public static GitHubWorkflowsBuilder builder(final GitHubWorkflows from) {
        return new GitHubWorkflowsBuilder()
                .totalCount(from.totalCount())
                .workflows(from.workflows());
    }

    public GitHubWorkflowsBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubWorkflowsBuilder workflows(final List<GitHubWorkflow> workflows) {
        this.workflows = workflows;
        return this;
    }

    public GitHubWorkflows build() {
        return new GitHubWorkflows(totalCount, workflows);
    }
}
