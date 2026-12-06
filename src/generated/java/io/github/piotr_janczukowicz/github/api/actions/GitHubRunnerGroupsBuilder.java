package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRunnerGroupsBuilder {

    private int totalCount;
    private List<GitHubRunnerGroupsOrg> runnerGroups;

    private GitHubRunnerGroupsBuilder() {}

    public static GitHubRunnerGroupsBuilder builder() {
        return new GitHubRunnerGroupsBuilder();
    }

    public static GitHubRunnerGroupsBuilder builder(final GitHubRunnerGroups from) {
        return new GitHubRunnerGroupsBuilder()
                .totalCount(from.totalCount())
                .runnerGroups(from.runnerGroups());
    }

    public GitHubRunnerGroupsBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubRunnerGroupsBuilder runnerGroups(final List<GitHubRunnerGroupsOrg> runnerGroups) {
        this.runnerGroups = runnerGroups;
        return this;
    }

    public GitHubRunnerGroups build() {
        return new GitHubRunnerGroups(totalCount, runnerGroups);
    }
}
