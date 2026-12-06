package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubActionsHostedRunnerPlatformsForEnterpriseBuilder {

    private int totalCount;
    private List<String> platforms;

    private GitHubActionsHostedRunnerPlatformsForEnterpriseBuilder() {}

    public static GitHubActionsHostedRunnerPlatformsForEnterpriseBuilder builder() {
        return new GitHubActionsHostedRunnerPlatformsForEnterpriseBuilder();
    }

    public static GitHubActionsHostedRunnerPlatformsForEnterpriseBuilder builder(final GitHubActionsHostedRunnerPlatformsForEnterprise from) {
        return new GitHubActionsHostedRunnerPlatformsForEnterpriseBuilder()
                .totalCount(from.totalCount())
                .platforms(from.platforms());
    }

    public GitHubActionsHostedRunnerPlatformsForEnterpriseBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubActionsHostedRunnerPlatformsForEnterpriseBuilder platforms(final List<String> platforms) {
        this.platforms = platforms;
        return this;
    }

    public GitHubActionsHostedRunnerPlatformsForEnterprise build() {
        return new GitHubActionsHostedRunnerPlatformsForEnterprise(totalCount, platforms);
    }
}
