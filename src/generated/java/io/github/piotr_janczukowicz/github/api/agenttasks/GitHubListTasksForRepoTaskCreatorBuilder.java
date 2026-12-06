package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListTasksForRepoTaskCreatorBuilder {

    private Long id;

    private GitHubListTasksForRepoTaskCreatorBuilder() {}

    public static GitHubListTasksForRepoTaskCreatorBuilder builder() {
        return new GitHubListTasksForRepoTaskCreatorBuilder();
    }

    public static GitHubListTasksForRepoTaskCreatorBuilder builder(final GitHubListTasksForRepoTaskCreator from) {
        return new GitHubListTasksForRepoTaskCreatorBuilder()
                .id(from.id());
    }

    public GitHubListTasksForRepoTaskCreatorBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubListTasksForRepoTaskCreator build() {
        return new GitHubListTasksForRepoTaskCreator(id);
    }
}
