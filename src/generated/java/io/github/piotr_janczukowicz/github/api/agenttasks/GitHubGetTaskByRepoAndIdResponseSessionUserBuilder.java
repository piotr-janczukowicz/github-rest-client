package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTaskByRepoAndIdResponseSessionUserBuilder {

    private Long id;

    private GitHubGetTaskByRepoAndIdResponseSessionUserBuilder() {}

    public static GitHubGetTaskByRepoAndIdResponseSessionUserBuilder builder() {
        return new GitHubGetTaskByRepoAndIdResponseSessionUserBuilder();
    }

    public static GitHubGetTaskByRepoAndIdResponseSessionUserBuilder builder(final GitHubGetTaskByRepoAndIdResponseSessionUser from) {
        return new GitHubGetTaskByRepoAndIdResponseSessionUserBuilder()
                .id(from.id());
    }

    public GitHubGetTaskByRepoAndIdResponseSessionUserBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseSessionUser build() {
        return new GitHubGetTaskByRepoAndIdResponseSessionUser(id);
    }
}
