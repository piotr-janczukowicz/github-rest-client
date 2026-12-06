package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListTasksTaskArtifactDataByIdBuilder {

    private long id;
    private String globalId;

    private GitHubListTasksTaskArtifactDataByIdBuilder() {}

    public static GitHubListTasksTaskArtifactDataByIdBuilder builder() {
        return new GitHubListTasksTaskArtifactDataByIdBuilder();
    }

    public static GitHubListTasksTaskArtifactDataByIdBuilder builder(final GitHubListTasksTaskArtifactDataById from) {
        return new GitHubListTasksTaskArtifactDataByIdBuilder()
                .id(from.id())
                .globalId(from.globalId());
    }

    public GitHubListTasksTaskArtifactDataByIdBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubListTasksTaskArtifactDataByIdBuilder globalId(final String globalId) {
        this.globalId = globalId;
        return this;
    }

    public GitHubListTasksTaskArtifactDataById build() {
        return new GitHubListTasksTaskArtifactDataById(id, globalId);
    }
}
