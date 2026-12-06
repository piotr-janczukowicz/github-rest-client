package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListTasksTaskRepositoryBuilder {

    private Long id;

    private GitHubListTasksTaskRepositoryBuilder() {}

    public static GitHubListTasksTaskRepositoryBuilder builder() {
        return new GitHubListTasksTaskRepositoryBuilder();
    }

    public static GitHubListTasksTaskRepositoryBuilder builder(final GitHubListTasksTaskRepository from) {
        return new GitHubListTasksTaskRepositoryBuilder()
                .id(from.id());
    }

    public GitHubListTasksTaskRepositoryBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubListTasksTaskRepository build() {
        return new GitHubListTasksTaskRepository(id);
    }
}
