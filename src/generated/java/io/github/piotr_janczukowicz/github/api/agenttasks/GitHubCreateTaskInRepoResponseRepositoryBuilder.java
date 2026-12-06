package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateTaskInRepoResponseRepositoryBuilder {

    private Long id;

    private GitHubCreateTaskInRepoResponseRepositoryBuilder() {}

    public static GitHubCreateTaskInRepoResponseRepositoryBuilder builder() {
        return new GitHubCreateTaskInRepoResponseRepositoryBuilder();
    }

    public static GitHubCreateTaskInRepoResponseRepositoryBuilder builder(final GitHubCreateTaskInRepoResponseRepository from) {
        return new GitHubCreateTaskInRepoResponseRepositoryBuilder()
                .id(from.id());
    }

    public GitHubCreateTaskInRepoResponseRepositoryBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubCreateTaskInRepoResponseRepository build() {
        return new GitHubCreateTaskInRepoResponseRepository(id);
    }
}
