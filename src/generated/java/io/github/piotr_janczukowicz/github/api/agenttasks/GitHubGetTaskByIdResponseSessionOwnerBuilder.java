package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTaskByIdResponseSessionOwnerBuilder {

    private Long id;

    private GitHubGetTaskByIdResponseSessionOwnerBuilder() {}

    public static GitHubGetTaskByIdResponseSessionOwnerBuilder builder() {
        return new GitHubGetTaskByIdResponseSessionOwnerBuilder();
    }

    public static GitHubGetTaskByIdResponseSessionOwnerBuilder builder(final GitHubGetTaskByIdResponseSessionOwner from) {
        return new GitHubGetTaskByIdResponseSessionOwnerBuilder()
                .id(from.id());
    }

    public GitHubGetTaskByIdResponseSessionOwnerBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubGetTaskByIdResponseSessionOwner build() {
        return new GitHubGetTaskByIdResponseSessionOwner(id);
    }
}
