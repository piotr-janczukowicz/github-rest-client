package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateTaskInRepoResponseArtifactDataByIdBuilder {

    private long id;
    private String globalId;

    private GitHubCreateTaskInRepoResponseArtifactDataByIdBuilder() {}

    public static GitHubCreateTaskInRepoResponseArtifactDataByIdBuilder builder() {
        return new GitHubCreateTaskInRepoResponseArtifactDataByIdBuilder();
    }

    public static GitHubCreateTaskInRepoResponseArtifactDataByIdBuilder builder(final GitHubCreateTaskInRepoResponseArtifactDataById from) {
        return new GitHubCreateTaskInRepoResponseArtifactDataByIdBuilder()
                .id(from.id())
                .globalId(from.globalId());
    }

    public GitHubCreateTaskInRepoResponseArtifactDataByIdBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubCreateTaskInRepoResponseArtifactDataByIdBuilder globalId(final String globalId) {
        this.globalId = globalId;
        return this;
    }

    public GitHubCreateTaskInRepoResponseArtifactDataById build() {
        return new GitHubCreateTaskInRepoResponseArtifactDataById(id, globalId);
    }
}
