package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListRepoAutomationTasksTaskUserCollaboratorBuilder {

    private Long id;

    private GitHubListRepoAutomationTasksTaskUserCollaboratorBuilder() {}

    public static GitHubListRepoAutomationTasksTaskUserCollaboratorBuilder builder() {
        return new GitHubListRepoAutomationTasksTaskUserCollaboratorBuilder();
    }

    public static GitHubListRepoAutomationTasksTaskUserCollaboratorBuilder builder(final GitHubListRepoAutomationTasksTaskUserCollaborator from) {
        return new GitHubListRepoAutomationTasksTaskUserCollaboratorBuilder()
                .id(from.id());
    }

    public GitHubListRepoAutomationTasksTaskUserCollaboratorBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskUserCollaborator build() {
        return new GitHubListRepoAutomationTasksTaskUserCollaborator(id);
    }
}
