package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListRepoAutomationTasksTaskRepositoryBuilder {

    private Long id;

    private GitHubListRepoAutomationTasksTaskRepositoryBuilder() {}

    public static GitHubListRepoAutomationTasksTaskRepositoryBuilder builder() {
        return new GitHubListRepoAutomationTasksTaskRepositoryBuilder();
    }

    public static GitHubListRepoAutomationTasksTaskRepositoryBuilder builder(final GitHubListRepoAutomationTasksTaskRepository from) {
        return new GitHubListRepoAutomationTasksTaskRepositoryBuilder()
                .id(from.id());
    }

    public GitHubListRepoAutomationTasksTaskRepositoryBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskRepository build() {
        return new GitHubListRepoAutomationTasksTaskRepository(id);
    }
}
