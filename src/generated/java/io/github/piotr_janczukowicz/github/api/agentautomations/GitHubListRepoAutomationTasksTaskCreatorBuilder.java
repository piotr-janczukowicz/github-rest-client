package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListRepoAutomationTasksTaskCreatorBuilder {

    private Long id;

    private GitHubListRepoAutomationTasksTaskCreatorBuilder() {}

    public static GitHubListRepoAutomationTasksTaskCreatorBuilder builder() {
        return new GitHubListRepoAutomationTasksTaskCreatorBuilder();
    }

    public static GitHubListRepoAutomationTasksTaskCreatorBuilder builder(final GitHubListRepoAutomationTasksTaskCreator from) {
        return new GitHubListRepoAutomationTasksTaskCreatorBuilder()
                .id(from.id());
    }

    public GitHubListRepoAutomationTasksTaskCreatorBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskCreator build() {
        return new GitHubListRepoAutomationTasksTaskCreator(id);
    }
}
