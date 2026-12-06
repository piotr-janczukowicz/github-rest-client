package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWorkflowRunUsageBillableOsBuilder {

    private long totalMs;
    private int jobs;
    private List<GitHubWorkflowRunUsageJobRun> jobRuns;

    private GitHubWorkflowRunUsageBillableOsBuilder() {}

    public static GitHubWorkflowRunUsageBillableOsBuilder builder() {
        return new GitHubWorkflowRunUsageBillableOsBuilder();
    }

    public static GitHubWorkflowRunUsageBillableOsBuilder builder(final GitHubWorkflowRunUsageBillableOs from) {
        return new GitHubWorkflowRunUsageBillableOsBuilder()
                .totalMs(from.totalMs())
                .jobs(from.jobs())
                .jobRuns(from.jobRuns());
    }

    public GitHubWorkflowRunUsageBillableOsBuilder totalMs(final long totalMs) {
        this.totalMs = totalMs;
        return this;
    }

    public GitHubWorkflowRunUsageBillableOsBuilder jobs(final int jobs) {
        this.jobs = jobs;
        return this;
    }

    public GitHubWorkflowRunUsageBillableOsBuilder jobRuns(final List<GitHubWorkflowRunUsageJobRun> jobRuns) {
        this.jobRuns = jobRuns;
        return this;
    }

    public GitHubWorkflowRunUsageBillableOs build() {
        return new GitHubWorkflowRunUsageBillableOs(totalMs, jobs, jobRuns);
    }
}
