package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListRepoAutomationTasksTaskOwnerBuilder {

    private Long id;

    private GitHubListRepoAutomationTasksTaskOwnerBuilder() {}

    public static GitHubListRepoAutomationTasksTaskOwnerBuilder builder() {
        return new GitHubListRepoAutomationTasksTaskOwnerBuilder();
    }

    public static GitHubListRepoAutomationTasksTaskOwnerBuilder builder(final GitHubListRepoAutomationTasksTaskOwner from) {
        return new GitHubListRepoAutomationTasksTaskOwnerBuilder()
                .id(from.id());
    }

    public GitHubListRepoAutomationTasksTaskOwnerBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskOwner build() {
        return new GitHubListRepoAutomationTasksTaskOwner(id);
    }
}
