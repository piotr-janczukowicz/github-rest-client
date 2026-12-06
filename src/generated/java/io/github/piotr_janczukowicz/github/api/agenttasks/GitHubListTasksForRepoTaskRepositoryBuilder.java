package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListTasksForRepoTaskRepositoryBuilder {

    private Long id;

    private GitHubListTasksForRepoTaskRepositoryBuilder() {}

    public static GitHubListTasksForRepoTaskRepositoryBuilder builder() {
        return new GitHubListTasksForRepoTaskRepositoryBuilder();
    }

    public static GitHubListTasksForRepoTaskRepositoryBuilder builder(final GitHubListTasksForRepoTaskRepository from) {
        return new GitHubListTasksForRepoTaskRepositoryBuilder()
                .id(from.id());
    }

    public GitHubListTasksForRepoTaskRepositoryBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubListTasksForRepoTaskRepository build() {
        return new GitHubListTasksForRepoTaskRepository(id);
    }
}
