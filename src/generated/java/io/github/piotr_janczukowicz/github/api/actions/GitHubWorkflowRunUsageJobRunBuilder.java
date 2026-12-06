package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWorkflowRunUsageJobRunBuilder {

    private long jobId;
    private long durationMs;

    private GitHubWorkflowRunUsageJobRunBuilder() {}

    public static GitHubWorkflowRunUsageJobRunBuilder builder() {
        return new GitHubWorkflowRunUsageJobRunBuilder();
    }

    public static GitHubWorkflowRunUsageJobRunBuilder builder(final GitHubWorkflowRunUsageJobRun from) {
        return new GitHubWorkflowRunUsageJobRunBuilder()
                .jobId(from.jobId())
                .durationMs(from.durationMs());
    }

    public GitHubWorkflowRunUsageJobRunBuilder jobId(final long jobId) {
        this.jobId = jobId;
        return this;
    }

    public GitHubWorkflowRunUsageJobRunBuilder durationMs(final long durationMs) {
        this.durationMs = durationMs;
        return this;
    }

    public GitHubWorkflowRunUsageJobRun build() {
        return new GitHubWorkflowRunUsageJobRun(jobId, durationMs);
    }
}
