package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRunnerGroupsForEnterpriseBuilder {

    private int totalCount;
    private List<GitHubRunnerGroupsEnterprise> runnerGroups;

    private GitHubRunnerGroupsForEnterpriseBuilder() {}

    public static GitHubRunnerGroupsForEnterpriseBuilder builder() {
        return new GitHubRunnerGroupsForEnterpriseBuilder();
    }

    public static GitHubRunnerGroupsForEnterpriseBuilder builder(final GitHubRunnerGroupsForEnterprise from) {
        return new GitHubRunnerGroupsForEnterpriseBuilder()
                .totalCount(from.totalCount())
                .runnerGroups(from.runnerGroups());
    }

    public GitHubRunnerGroupsForEnterpriseBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubRunnerGroupsForEnterpriseBuilder runnerGroups(final List<GitHubRunnerGroupsEnterprise> runnerGroups) {
        this.runnerGroups = runnerGroups;
        return this;
    }

    public GitHubRunnerGroupsForEnterprise build() {
        return new GitHubRunnerGroupsForEnterprise(totalCount, runnerGroups);
    }
}
