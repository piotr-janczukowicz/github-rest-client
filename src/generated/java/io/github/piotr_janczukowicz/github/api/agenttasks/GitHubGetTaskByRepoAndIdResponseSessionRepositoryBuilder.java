package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTaskByRepoAndIdResponseSessionRepositoryBuilder {

    private Long id;

    private GitHubGetTaskByRepoAndIdResponseSessionRepositoryBuilder() {}

    public static GitHubGetTaskByRepoAndIdResponseSessionRepositoryBuilder builder() {
        return new GitHubGetTaskByRepoAndIdResponseSessionRepositoryBuilder();
    }

    public static GitHubGetTaskByRepoAndIdResponseSessionRepositoryBuilder builder(final GitHubGetTaskByRepoAndIdResponseSessionRepository from) {
        return new GitHubGetTaskByRepoAndIdResponseSessionRepositoryBuilder()
                .id(from.id());
    }

    public GitHubGetTaskByRepoAndIdResponseSessionRepositoryBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseSessionRepository build() {
        return new GitHubGetTaskByRepoAndIdResponseSessionRepository(id);
    }
}
