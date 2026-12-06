package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTaskByRepoAndIdResponseUserCollaboratorBuilder {

    private Long id;

    private GitHubGetTaskByRepoAndIdResponseUserCollaboratorBuilder() {}

    public static GitHubGetTaskByRepoAndIdResponseUserCollaboratorBuilder builder() {
        return new GitHubGetTaskByRepoAndIdResponseUserCollaboratorBuilder();
    }

    public static GitHubGetTaskByRepoAndIdResponseUserCollaboratorBuilder builder(final GitHubGetTaskByRepoAndIdResponseUserCollaborator from) {
        return new GitHubGetTaskByRepoAndIdResponseUserCollaboratorBuilder()
                .id(from.id());
    }

    public GitHubGetTaskByRepoAndIdResponseUserCollaboratorBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseUserCollaborator build() {
        return new GitHubGetTaskByRepoAndIdResponseUserCollaborator(id);
    }
}
