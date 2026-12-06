package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTaskByRepoAndIdResponseArtifactDataByRefBuilder {

    private String headRef;
    private String baseRef;

    private GitHubGetTaskByRepoAndIdResponseArtifactDataByRefBuilder() {}

    public static GitHubGetTaskByRepoAndIdResponseArtifactDataByRefBuilder builder() {
        return new GitHubGetTaskByRepoAndIdResponseArtifactDataByRefBuilder();
    }

    public static GitHubGetTaskByRepoAndIdResponseArtifactDataByRefBuilder builder(final GitHubGetTaskByRepoAndIdResponseArtifactDataByRef from) {
        return new GitHubGetTaskByRepoAndIdResponseArtifactDataByRefBuilder()
                .headRef(from.headRef())
                .baseRef(from.baseRef());
    }

    public GitHubGetTaskByRepoAndIdResponseArtifactDataByRefBuilder headRef(final String headRef) {
        this.headRef = headRef;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseArtifactDataByRefBuilder baseRef(final String baseRef) {
        this.baseRef = baseRef;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseArtifactDataByRef build() {
        return new GitHubGetTaskByRepoAndIdResponseArtifactDataByRef(headRef, baseRef);
    }
}
