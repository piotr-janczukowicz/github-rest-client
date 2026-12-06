package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTaskByRepoAndIdResponseRepositoryBuilder {

    private Long id;

    private GitHubGetTaskByRepoAndIdResponseRepositoryBuilder() {}

    public static GitHubGetTaskByRepoAndIdResponseRepositoryBuilder builder() {
        return new GitHubGetTaskByRepoAndIdResponseRepositoryBuilder();
    }

    public static GitHubGetTaskByRepoAndIdResponseRepositoryBuilder builder(final GitHubGetTaskByRepoAndIdResponseRepository from) {
        return new GitHubGetTaskByRepoAndIdResponseRepositoryBuilder()
                .id(from.id());
    }

    public GitHubGetTaskByRepoAndIdResponseRepositoryBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseRepository build() {
        return new GitHubGetTaskByRepoAndIdResponseRepository(id);
    }
}
