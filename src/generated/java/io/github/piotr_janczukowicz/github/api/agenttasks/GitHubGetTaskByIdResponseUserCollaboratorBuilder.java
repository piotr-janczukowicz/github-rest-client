package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTaskByIdResponseUserCollaboratorBuilder {

    private Long id;

    private GitHubGetTaskByIdResponseUserCollaboratorBuilder() {}

    public static GitHubGetTaskByIdResponseUserCollaboratorBuilder builder() {
        return new GitHubGetTaskByIdResponseUserCollaboratorBuilder();
    }

    public static GitHubGetTaskByIdResponseUserCollaboratorBuilder builder(final GitHubGetTaskByIdResponseUserCollaborator from) {
        return new GitHubGetTaskByIdResponseUserCollaboratorBuilder()
                .id(from.id());
    }

    public GitHubGetTaskByIdResponseUserCollaboratorBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubGetTaskByIdResponseUserCollaborator build() {
        return new GitHubGetTaskByIdResponseUserCollaborator(id);
    }
}
