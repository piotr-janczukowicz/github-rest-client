package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateTaskInRepoResponseUserCollaboratorBuilder {

    private Long id;

    private GitHubCreateTaskInRepoResponseUserCollaboratorBuilder() {}

    public static GitHubCreateTaskInRepoResponseUserCollaboratorBuilder builder() {
        return new GitHubCreateTaskInRepoResponseUserCollaboratorBuilder();
    }

    public static GitHubCreateTaskInRepoResponseUserCollaboratorBuilder builder(final GitHubCreateTaskInRepoResponseUserCollaborator from) {
        return new GitHubCreateTaskInRepoResponseUserCollaboratorBuilder()
                .id(from.id());
    }

    public GitHubCreateTaskInRepoResponseUserCollaboratorBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubCreateTaskInRepoResponseUserCollaborator build() {
        return new GitHubCreateTaskInRepoResponseUserCollaborator(id);
    }
}
