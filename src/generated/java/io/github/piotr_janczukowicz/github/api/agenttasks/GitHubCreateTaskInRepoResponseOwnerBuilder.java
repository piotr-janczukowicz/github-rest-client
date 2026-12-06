package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateTaskInRepoResponseOwnerBuilder {

    private Long id;

    private GitHubCreateTaskInRepoResponseOwnerBuilder() {}

    public static GitHubCreateTaskInRepoResponseOwnerBuilder builder() {
        return new GitHubCreateTaskInRepoResponseOwnerBuilder();
    }

    public static GitHubCreateTaskInRepoResponseOwnerBuilder builder(final GitHubCreateTaskInRepoResponseOwner from) {
        return new GitHubCreateTaskInRepoResponseOwnerBuilder()
                .id(from.id());
    }

    public GitHubCreateTaskInRepoResponseOwnerBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubCreateTaskInRepoResponseOwner build() {
        return new GitHubCreateTaskInRepoResponseOwner(id);
    }
}
