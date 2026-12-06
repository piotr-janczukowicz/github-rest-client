package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubActionsHostedRunnersForEnterpriseBuilder {

    private int totalCount;
    private List<GitHubActionsHostedRunner> runners;

    private GitHubActionsHostedRunnersForEnterpriseBuilder() {}

    public static GitHubActionsHostedRunnersForEnterpriseBuilder builder() {
        return new GitHubActionsHostedRunnersForEnterpriseBuilder();
    }

    public static GitHubActionsHostedRunnersForEnterpriseBuilder builder(final GitHubActionsHostedRunnersForEnterprise from) {
        return new GitHubActionsHostedRunnersForEnterpriseBuilder()
                .totalCount(from.totalCount())
                .runners(from.runners());
    }

    public GitHubActionsHostedRunnersForEnterpriseBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubActionsHostedRunnersForEnterpriseBuilder runners(final List<GitHubActionsHostedRunner> runners) {
        this.runners = runners;
        return this;
    }

    public GitHubActionsHostedRunnersForEnterprise build() {
        return new GitHubActionsHostedRunnersForEnterprise(totalCount, runners);
    }
}
