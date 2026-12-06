package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRunnerGroupHostedRunnersBuilder {

    private int totalCount;
    private List<GitHubActionsHostedRunner> runners;

    private GitHubRunnerGroupHostedRunnersBuilder() {}

    public static GitHubRunnerGroupHostedRunnersBuilder builder() {
        return new GitHubRunnerGroupHostedRunnersBuilder();
    }

    public static GitHubRunnerGroupHostedRunnersBuilder builder(final GitHubRunnerGroupHostedRunners from) {
        return new GitHubRunnerGroupHostedRunnersBuilder()
                .totalCount(from.totalCount())
                .runners(from.runners());
    }

    public GitHubRunnerGroupHostedRunnersBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubRunnerGroupHostedRunnersBuilder runners(final List<GitHubActionsHostedRunner> runners) {
        this.runners = runners;
        return this;
    }

    public GitHubRunnerGroupHostedRunners build() {
        return new GitHubRunnerGroupHostedRunners(totalCount, runners);
    }
}
