package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubJobsBuilder {

    private int totalCount;
    private List<GitHubJob> jobs;

    private GitHubJobsBuilder() {}

    public static GitHubJobsBuilder builder() {
        return new GitHubJobsBuilder();
    }

    public static GitHubJobsBuilder builder(final GitHubJobs from) {
        return new GitHubJobsBuilder()
                .totalCount(from.totalCount())
                .jobs(from.jobs());
    }

    public GitHubJobsBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubJobsBuilder jobs(final List<GitHubJob> jobs) {
        this.jobs = jobs;
        return this;
    }

    public GitHubJobs build() {
        return new GitHubJobs(totalCount, jobs);
    }
}
