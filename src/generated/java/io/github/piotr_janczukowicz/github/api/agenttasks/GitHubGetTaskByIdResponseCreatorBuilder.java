package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTaskByIdResponseCreatorBuilder {

    private Long id;

    private GitHubGetTaskByIdResponseCreatorBuilder() {}

    public static GitHubGetTaskByIdResponseCreatorBuilder builder() {
        return new GitHubGetTaskByIdResponseCreatorBuilder();
    }

    public static GitHubGetTaskByIdResponseCreatorBuilder builder(final GitHubGetTaskByIdResponseCreator from) {
        return new GitHubGetTaskByIdResponseCreatorBuilder()
                .id(from.id());
    }

    public GitHubGetTaskByIdResponseCreatorBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubGetTaskByIdResponseCreator build() {
        return new GitHubGetTaskByIdResponseCreator(id);
    }
}
