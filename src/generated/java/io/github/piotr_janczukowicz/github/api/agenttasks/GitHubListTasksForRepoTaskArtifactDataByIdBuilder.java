package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListTasksForRepoTaskArtifactDataByIdBuilder {

    private long id;
    private String globalId;

    private GitHubListTasksForRepoTaskArtifactDataByIdBuilder() {}

    public static GitHubListTasksForRepoTaskArtifactDataByIdBuilder builder() {
        return new GitHubListTasksForRepoTaskArtifactDataByIdBuilder();
    }

    public static GitHubListTasksForRepoTaskArtifactDataByIdBuilder builder(final GitHubListTasksForRepoTaskArtifactDataById from) {
        return new GitHubListTasksForRepoTaskArtifactDataByIdBuilder()
                .id(from.id())
                .globalId(from.globalId());
    }

    public GitHubListTasksForRepoTaskArtifactDataByIdBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubListTasksForRepoTaskArtifactDataByIdBuilder globalId(final String globalId) {
        this.globalId = globalId;
        return this;
    }

    public GitHubListTasksForRepoTaskArtifactDataById build() {
        return new GitHubListTasksForRepoTaskArtifactDataById(id, globalId);
    }
}
