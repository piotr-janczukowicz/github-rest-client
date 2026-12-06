package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTaskByIdResponseSessionUserBuilder {

    private Long id;

    private GitHubGetTaskByIdResponseSessionUserBuilder() {}

    public static GitHubGetTaskByIdResponseSessionUserBuilder builder() {
        return new GitHubGetTaskByIdResponseSessionUserBuilder();
    }

    public static GitHubGetTaskByIdResponseSessionUserBuilder builder(final GitHubGetTaskByIdResponseSessionUser from) {
        return new GitHubGetTaskByIdResponseSessionUserBuilder()
                .id(from.id());
    }

    public GitHubGetTaskByIdResponseSessionUserBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubGetTaskByIdResponseSessionUser build() {
        return new GitHubGetTaskByIdResponseSessionUser(id);
    }
}
