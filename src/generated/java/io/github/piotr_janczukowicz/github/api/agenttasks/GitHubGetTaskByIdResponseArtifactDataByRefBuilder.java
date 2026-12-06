package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTaskByIdResponseArtifactDataByRefBuilder {

    private String headRef;
    private String baseRef;

    private GitHubGetTaskByIdResponseArtifactDataByRefBuilder() {}

    public static GitHubGetTaskByIdResponseArtifactDataByRefBuilder builder() {
        return new GitHubGetTaskByIdResponseArtifactDataByRefBuilder();
    }

    public static GitHubGetTaskByIdResponseArtifactDataByRefBuilder builder(final GitHubGetTaskByIdResponseArtifactDataByRef from) {
        return new GitHubGetTaskByIdResponseArtifactDataByRefBuilder()
                .headRef(from.headRef())
                .baseRef(from.baseRef());
    }

    public GitHubGetTaskByIdResponseArtifactDataByRefBuilder headRef(final String headRef) {
        this.headRef = headRef;
        return this;
    }

    public GitHubGetTaskByIdResponseArtifactDataByRefBuilder baseRef(final String baseRef) {
        this.baseRef = baseRef;
        return this;
    }

    public GitHubGetTaskByIdResponseArtifactDataByRef build() {
        return new GitHubGetTaskByIdResponseArtifactDataByRef(headRef, baseRef);
    }
}
