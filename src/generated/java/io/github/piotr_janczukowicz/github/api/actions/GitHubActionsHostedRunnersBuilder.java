package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubActionsHostedRunnersBuilder {

    private int totalCount;
    private List<GitHubActionsHostedRunner> runners;

    private GitHubActionsHostedRunnersBuilder() {}

    public static GitHubActionsHostedRunnersBuilder builder() {
        return new GitHubActionsHostedRunnersBuilder();
    }

    public static GitHubActionsHostedRunnersBuilder builder(final GitHubActionsHostedRunners from) {
        return new GitHubActionsHostedRunnersBuilder()
                .totalCount(from.totalCount())
                .runners(from.runners());
    }

    public GitHubActionsHostedRunnersBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubActionsHostedRunnersBuilder runners(final List<GitHubActionsHostedRunner> runners) {
        this.runners = runners;
        return this;
    }

    public GitHubActionsHostedRunners build() {
        return new GitHubActionsHostedRunners(totalCount, runners);
    }
}
