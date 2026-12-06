package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListTasksForRepoTaskOwnerBuilder {

    private Long id;

    private GitHubListTasksForRepoTaskOwnerBuilder() {}

    public static GitHubListTasksForRepoTaskOwnerBuilder builder() {
        return new GitHubListTasksForRepoTaskOwnerBuilder();
    }

    public static GitHubListTasksForRepoTaskOwnerBuilder builder(final GitHubListTasksForRepoTaskOwner from) {
        return new GitHubListTasksForRepoTaskOwnerBuilder()
                .id(from.id());
    }

    public GitHubListTasksForRepoTaskOwnerBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubListTasksForRepoTaskOwner build() {
        return new GitHubListTasksForRepoTaskOwner(id);
    }
}
