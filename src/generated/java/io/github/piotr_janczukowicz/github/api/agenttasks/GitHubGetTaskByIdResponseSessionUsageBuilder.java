package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTaskByIdResponseSessionUsageBuilder {

    private GitHubGetTaskByIdResponseSessionUsageType type;
    private double amount;

    private GitHubGetTaskByIdResponseSessionUsageBuilder() {}

    public static GitHubGetTaskByIdResponseSessionUsageBuilder builder() {
        return new GitHubGetTaskByIdResponseSessionUsageBuilder();
    }

    public static GitHubGetTaskByIdResponseSessionUsageBuilder builder(final GitHubGetTaskByIdResponseSessionUsage from) {
        return new GitHubGetTaskByIdResponseSessionUsageBuilder()
                .type(from.type())
                .amount(from.amount());
    }

    public GitHubGetTaskByIdResponseSessionUsageBuilder type(final GitHubGetTaskByIdResponseSessionUsageType type) {
        this.type = type;
        return this;
    }

    public GitHubGetTaskByIdResponseSessionUsageBuilder amount(final double amount) {
        this.amount = amount;
        return this;
    }

    public GitHubGetTaskByIdResponseSessionUsage build() {
        return new GitHubGetTaskByIdResponseSessionUsage(type, amount);
    }
}
