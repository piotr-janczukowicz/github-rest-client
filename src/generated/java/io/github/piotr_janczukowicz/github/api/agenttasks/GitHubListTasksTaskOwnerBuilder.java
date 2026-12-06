package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListTasksTaskOwnerBuilder {

    private Long id;

    private GitHubListTasksTaskOwnerBuilder() {}

    public static GitHubListTasksTaskOwnerBuilder builder() {
        return new GitHubListTasksTaskOwnerBuilder();
    }

    public static GitHubListTasksTaskOwnerBuilder builder(final GitHubListTasksTaskOwner from) {
        return new GitHubListTasksTaskOwnerBuilder()
                .id(from.id());
    }

    public GitHubListTasksTaskOwnerBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubListTasksTaskOwner build() {
        return new GitHubListTasksTaskOwner(id);
    }
}
