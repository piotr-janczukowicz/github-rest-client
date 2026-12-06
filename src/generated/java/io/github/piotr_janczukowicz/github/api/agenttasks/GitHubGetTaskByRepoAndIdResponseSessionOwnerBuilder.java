package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTaskByRepoAndIdResponseSessionOwnerBuilder {

    private Long id;

    private GitHubGetTaskByRepoAndIdResponseSessionOwnerBuilder() {}

    public static GitHubGetTaskByRepoAndIdResponseSessionOwnerBuilder builder() {
        return new GitHubGetTaskByRepoAndIdResponseSessionOwnerBuilder();
    }

    public static GitHubGetTaskByRepoAndIdResponseSessionOwnerBuilder builder(final GitHubGetTaskByRepoAndIdResponseSessionOwner from) {
        return new GitHubGetTaskByRepoAndIdResponseSessionOwnerBuilder()
                .id(from.id());
    }

    public GitHubGetTaskByRepoAndIdResponseSessionOwnerBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseSessionOwner build() {
        return new GitHubGetTaskByRepoAndIdResponseSessionOwner(id);
    }
}
