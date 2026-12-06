package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTaskByRepoAndIdResponseSessionUsageBuilder {

    private GitHubGetTaskByRepoAndIdResponseSessionUsageType type;
    private double amount;

    private GitHubGetTaskByRepoAndIdResponseSessionUsageBuilder() {}

    public static GitHubGetTaskByRepoAndIdResponseSessionUsageBuilder builder() {
        return new GitHubGetTaskByRepoAndIdResponseSessionUsageBuilder();
    }

    public static GitHubGetTaskByRepoAndIdResponseSessionUsageBuilder builder(final GitHubGetTaskByRepoAndIdResponseSessionUsage from) {
        return new GitHubGetTaskByRepoAndIdResponseSessionUsageBuilder()
                .type(from.type())
                .amount(from.amount());
    }

    public GitHubGetTaskByRepoAndIdResponseSessionUsageBuilder type(final GitHubGetTaskByRepoAndIdResponseSessionUsageType type) {
        this.type = type;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseSessionUsageBuilder amount(final double amount) {
        this.amount = amount;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseSessionUsage build() {
        return new GitHubGetTaskByRepoAndIdResponseSessionUsage(type, amount);
    }
}
