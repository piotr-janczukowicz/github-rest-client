package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTaskByIdResponseSessionRepositoryBuilder {

    private Long id;

    private GitHubGetTaskByIdResponseSessionRepositoryBuilder() {}

    public static GitHubGetTaskByIdResponseSessionRepositoryBuilder builder() {
        return new GitHubGetTaskByIdResponseSessionRepositoryBuilder();
    }

    public static GitHubGetTaskByIdResponseSessionRepositoryBuilder builder(final GitHubGetTaskByIdResponseSessionRepository from) {
        return new GitHubGetTaskByIdResponseSessionRepositoryBuilder()
                .id(from.id());
    }

    public GitHubGetTaskByIdResponseSessionRepositoryBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubGetTaskByIdResponseSessionRepository build() {
        return new GitHubGetTaskByIdResponseSessionRepository(id);
    }
}
