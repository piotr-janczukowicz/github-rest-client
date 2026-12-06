package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateTaskInRepoResponseCreatorBuilder {

    private Long id;

    private GitHubCreateTaskInRepoResponseCreatorBuilder() {}

    public static GitHubCreateTaskInRepoResponseCreatorBuilder builder() {
        return new GitHubCreateTaskInRepoResponseCreatorBuilder();
    }

    public static GitHubCreateTaskInRepoResponseCreatorBuilder builder(final GitHubCreateTaskInRepoResponseCreator from) {
        return new GitHubCreateTaskInRepoResponseCreatorBuilder()
                .id(from.id());
    }

    public GitHubCreateTaskInRepoResponseCreatorBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubCreateTaskInRepoResponseCreator build() {
        return new GitHubCreateTaskInRepoResponseCreator(id);
    }
}
