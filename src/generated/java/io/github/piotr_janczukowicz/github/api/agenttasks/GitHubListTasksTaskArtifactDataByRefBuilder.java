package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListTasksTaskArtifactDataByRefBuilder {

    private String headRef;
    private String baseRef;

    private GitHubListTasksTaskArtifactDataByRefBuilder() {}

    public static GitHubListTasksTaskArtifactDataByRefBuilder builder() {
        return new GitHubListTasksTaskArtifactDataByRefBuilder();
    }

    public static GitHubListTasksTaskArtifactDataByRefBuilder builder(final GitHubListTasksTaskArtifactDataByRef from) {
        return new GitHubListTasksTaskArtifactDataByRefBuilder()
                .headRef(from.headRef())
                .baseRef(from.baseRef());
    }

    public GitHubListTasksTaskArtifactDataByRefBuilder headRef(final String headRef) {
        this.headRef = headRef;
        return this;
    }

    public GitHubListTasksTaskArtifactDataByRefBuilder baseRef(final String baseRef) {
        this.baseRef = baseRef;
        return this;
    }

    public GitHubListTasksTaskArtifactDataByRef build() {
        return new GitHubListTasksTaskArtifactDataByRef(headRef, baseRef);
    }
}
