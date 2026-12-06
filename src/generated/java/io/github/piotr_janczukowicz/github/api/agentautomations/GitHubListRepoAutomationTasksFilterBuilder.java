package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListRepoAutomationTasksFilterBuilder {

    private GitHubListRepoAutomationTasksSort sort;
    private GitHubListRepoAutomationTasksDirection direction;
    private String state;
    private Boolean isArchived;

    private GitHubListRepoAutomationTasksFilterBuilder() {}

    public static GitHubListRepoAutomationTasksFilterBuilder builder() {
        return new GitHubListRepoAutomationTasksFilterBuilder();
    }

    public static GitHubListRepoAutomationTasksFilterBuilder builder(final GitHubListRepoAutomationTasksFilter from) {
        return new GitHubListRepoAutomationTasksFilterBuilder()
                .sort(from.sort())
                .direction(from.direction())
                .state(from.state())
                .isArchived(from.isArchived());
    }

    public GitHubListRepoAutomationTasksFilterBuilder sort(final GitHubListRepoAutomationTasksSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListRepoAutomationTasksFilterBuilder direction(final GitHubListRepoAutomationTasksDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListRepoAutomationTasksFilterBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubListRepoAutomationTasksFilterBuilder isArchived(final Boolean isArchived) {
        this.isArchived = isArchived;
        return this;
    }

    public GitHubListRepoAutomationTasksFilter build() {
        return new GitHubListRepoAutomationTasksFilter(sort, direction, state, isArchived);
    }
}
