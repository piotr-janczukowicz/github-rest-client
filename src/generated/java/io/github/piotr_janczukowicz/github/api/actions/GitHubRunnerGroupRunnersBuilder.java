package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRunnerGroupRunnersBuilder {

    private int totalCount;
    private List<GitHubRunner> runners;

    private GitHubRunnerGroupRunnersBuilder() {}

    public static GitHubRunnerGroupRunnersBuilder builder() {
        return new GitHubRunnerGroupRunnersBuilder();
    }

    public static GitHubRunnerGroupRunnersBuilder builder(final GitHubRunnerGroupRunners from) {
        return new GitHubRunnerGroupRunnersBuilder()
                .totalCount(from.totalCount())
                .runners(from.runners());
    }

    public GitHubRunnerGroupRunnersBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubRunnerGroupRunnersBuilder runners(final List<GitHubRunner> runners) {
        this.runners = runners;
        return this;
    }

    public GitHubRunnerGroupRunners build() {
        return new GitHubRunnerGroupRunners(totalCount, runners);
    }
}
