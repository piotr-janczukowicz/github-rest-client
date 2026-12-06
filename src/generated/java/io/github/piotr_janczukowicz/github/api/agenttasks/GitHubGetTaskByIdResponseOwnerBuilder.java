package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTaskByIdResponseOwnerBuilder {

    private Long id;

    private GitHubGetTaskByIdResponseOwnerBuilder() {}

    public static GitHubGetTaskByIdResponseOwnerBuilder builder() {
        return new GitHubGetTaskByIdResponseOwnerBuilder();
    }

    public static GitHubGetTaskByIdResponseOwnerBuilder builder(final GitHubGetTaskByIdResponseOwner from) {
        return new GitHubGetTaskByIdResponseOwnerBuilder()
                .id(from.id());
    }

    public GitHubGetTaskByIdResponseOwnerBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubGetTaskByIdResponseOwner build() {
        return new GitHubGetTaskByIdResponseOwner(id);
    }
}
