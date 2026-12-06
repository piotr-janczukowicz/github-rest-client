package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWorkflowRunsBuilder {

    private int totalCount;
    private List<GitHubWorkflowRun> workflowRuns;

    private GitHubWorkflowRunsBuilder() {}

    public static GitHubWorkflowRunsBuilder builder() {
        return new GitHubWorkflowRunsBuilder();
    }

    public static GitHubWorkflowRunsBuilder builder(final GitHubWorkflowRuns from) {
        return new GitHubWorkflowRunsBuilder()
                .totalCount(from.totalCount())
                .workflowRuns(from.workflowRuns());
    }

    public GitHubWorkflowRunsBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubWorkflowRunsBuilder workflowRuns(final List<GitHubWorkflowRun> workflowRuns) {
        this.workflowRuns = workflowRuns;
        return this;
    }

    public GitHubWorkflowRuns build() {
        return new GitHubWorkflowRuns(totalCount, workflowRuns);
    }
}
