package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListTasksForRepoTaskUserCollaboratorBuilder {

    private Long id;

    private GitHubListTasksForRepoTaskUserCollaboratorBuilder() {}

    public static GitHubListTasksForRepoTaskUserCollaboratorBuilder builder() {
        return new GitHubListTasksForRepoTaskUserCollaboratorBuilder();
    }

    public static GitHubListTasksForRepoTaskUserCollaboratorBuilder builder(final GitHubListTasksForRepoTaskUserCollaborator from) {
        return new GitHubListTasksForRepoTaskUserCollaboratorBuilder()
                .id(from.id());
    }

    public GitHubListTasksForRepoTaskUserCollaboratorBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubListTasksForRepoTaskUserCollaborator build() {
        return new GitHubListTasksForRepoTaskUserCollaborator(id);
    }
}
