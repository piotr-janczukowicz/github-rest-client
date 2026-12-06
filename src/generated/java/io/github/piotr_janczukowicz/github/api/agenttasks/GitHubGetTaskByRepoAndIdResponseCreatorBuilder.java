package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTaskByRepoAndIdResponseCreatorBuilder {

    private Long id;

    private GitHubGetTaskByRepoAndIdResponseCreatorBuilder() {}

    public static GitHubGetTaskByRepoAndIdResponseCreatorBuilder builder() {
        return new GitHubGetTaskByRepoAndIdResponseCreatorBuilder();
    }

    public static GitHubGetTaskByRepoAndIdResponseCreatorBuilder builder(final GitHubGetTaskByRepoAndIdResponseCreator from) {
        return new GitHubGetTaskByRepoAndIdResponseCreatorBuilder()
                .id(from.id());
    }

    public GitHubGetTaskByRepoAndIdResponseCreatorBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseCreator build() {
        return new GitHubGetTaskByRepoAndIdResponseCreator(id);
    }
}
