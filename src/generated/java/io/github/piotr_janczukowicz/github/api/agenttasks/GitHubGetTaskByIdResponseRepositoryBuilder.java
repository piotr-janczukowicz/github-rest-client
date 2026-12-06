package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTaskByIdResponseRepositoryBuilder {

    private Long id;

    private GitHubGetTaskByIdResponseRepositoryBuilder() {}

    public static GitHubGetTaskByIdResponseRepositoryBuilder builder() {
        return new GitHubGetTaskByIdResponseRepositoryBuilder();
    }

    public static GitHubGetTaskByIdResponseRepositoryBuilder builder(final GitHubGetTaskByIdResponseRepository from) {
        return new GitHubGetTaskByIdResponseRepositoryBuilder()
                .id(from.id());
    }

    public GitHubGetTaskByIdResponseRepositoryBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubGetTaskByIdResponseRepository build() {
        return new GitHubGetTaskByIdResponseRepository(id);
    }
}
