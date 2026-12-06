package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateTaskInRepoResponseArtifactDataByRefBuilder {

    private String headRef;
    private String baseRef;

    private GitHubCreateTaskInRepoResponseArtifactDataByRefBuilder() {}

    public static GitHubCreateTaskInRepoResponseArtifactDataByRefBuilder builder() {
        return new GitHubCreateTaskInRepoResponseArtifactDataByRefBuilder();
    }

    public static GitHubCreateTaskInRepoResponseArtifactDataByRefBuilder builder(final GitHubCreateTaskInRepoResponseArtifactDataByRef from) {
        return new GitHubCreateTaskInRepoResponseArtifactDataByRefBuilder()
                .headRef(from.headRef())
                .baseRef(from.baseRef());
    }

    public GitHubCreateTaskInRepoResponseArtifactDataByRefBuilder headRef(final String headRef) {
        this.headRef = headRef;
        return this;
    }

    public GitHubCreateTaskInRepoResponseArtifactDataByRefBuilder baseRef(final String baseRef) {
        this.baseRef = baseRef;
        return this;
    }

    public GitHubCreateTaskInRepoResponseArtifactDataByRef build() {
        return new GitHubCreateTaskInRepoResponseArtifactDataByRef(headRef, baseRef);
    }
}
