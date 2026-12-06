package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListTasksTaskCreatorBuilder {

    private Long id;

    private GitHubListTasksTaskCreatorBuilder() {}

    public static GitHubListTasksTaskCreatorBuilder builder() {
        return new GitHubListTasksTaskCreatorBuilder();
    }

    public static GitHubListTasksTaskCreatorBuilder builder(final GitHubListTasksTaskCreator from) {
        return new GitHubListTasksTaskCreatorBuilder()
                .id(from.id());
    }

    public GitHubListTasksTaskCreatorBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubListTasksTaskCreator build() {
        return new GitHubListTasksTaskCreator(id);
    }
}
