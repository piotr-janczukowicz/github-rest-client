package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTaskByRepoAndIdResponseOwnerBuilder {

    private Long id;

    private GitHubGetTaskByRepoAndIdResponseOwnerBuilder() {}

    public static GitHubGetTaskByRepoAndIdResponseOwnerBuilder builder() {
        return new GitHubGetTaskByRepoAndIdResponseOwnerBuilder();
    }

    public static GitHubGetTaskByRepoAndIdResponseOwnerBuilder builder(final GitHubGetTaskByRepoAndIdResponseOwner from) {
        return new GitHubGetTaskByRepoAndIdResponseOwnerBuilder()
                .id(from.id());
    }

    public GitHubGetTaskByRepoAndIdResponseOwnerBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseOwner build() {
        return new GitHubGetTaskByRepoAndIdResponseOwner(id);
    }
}
