package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListTasksTaskUserCollaboratorBuilder {

    private Long id;

    private GitHubListTasksTaskUserCollaboratorBuilder() {}

    public static GitHubListTasksTaskUserCollaboratorBuilder builder() {
        return new GitHubListTasksTaskUserCollaboratorBuilder();
    }

    public static GitHubListTasksTaskUserCollaboratorBuilder builder(final GitHubListTasksTaskUserCollaborator from) {
        return new GitHubListTasksTaskUserCollaboratorBuilder()
                .id(from.id());
    }

    public GitHubListTasksTaskUserCollaboratorBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubListTasksTaskUserCollaborator build() {
        return new GitHubListTasksTaskUserCollaborator(id);
    }
}
