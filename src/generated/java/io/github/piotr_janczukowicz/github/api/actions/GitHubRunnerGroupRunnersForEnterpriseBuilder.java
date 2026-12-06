package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRunnerGroupRunnersForEnterpriseBuilder {

    private int totalCount;
    private List<GitHubRunner> runners;

    private GitHubRunnerGroupRunnersForEnterpriseBuilder() {}

    public static GitHubRunnerGroupRunnersForEnterpriseBuilder builder() {
        return new GitHubRunnerGroupRunnersForEnterpriseBuilder();
    }

    public static GitHubRunnerGroupRunnersForEnterpriseBuilder builder(final GitHubRunnerGroupRunnersForEnterprise from) {
        return new GitHubRunnerGroupRunnersForEnterpriseBuilder()
                .totalCount(from.totalCount())
                .runners(from.runners());
    }

    public GitHubRunnerGroupRunnersForEnterpriseBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubRunnerGroupRunnersForEnterpriseBuilder runners(final List<GitHubRunner> runners) {
        this.runners = runners;
        return this;
    }

    public GitHubRunnerGroupRunnersForEnterprise build() {
        return new GitHubRunnerGroupRunnersForEnterprise(totalCount, runners);
    }
}
