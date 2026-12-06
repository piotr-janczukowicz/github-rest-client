package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListTasksForRepoTaskArtifactDataByRefBuilder {

    private String headRef;
    private String baseRef;

    private GitHubListTasksForRepoTaskArtifactDataByRefBuilder() {}

    public static GitHubListTasksForRepoTaskArtifactDataByRefBuilder builder() {
        return new GitHubListTasksForRepoTaskArtifactDataByRefBuilder();
    }

    public static GitHubListTasksForRepoTaskArtifactDataByRefBuilder builder(final GitHubListTasksForRepoTaskArtifactDataByRef from) {
        return new GitHubListTasksForRepoTaskArtifactDataByRefBuilder()
                .headRef(from.headRef())
                .baseRef(from.baseRef());
    }

    public GitHubListTasksForRepoTaskArtifactDataByRefBuilder headRef(final String headRef) {
        this.headRef = headRef;
        return this;
    }

    public GitHubListTasksForRepoTaskArtifactDataByRefBuilder baseRef(final String baseRef) {
        this.baseRef = baseRef;
        return this;
    }

    public GitHubListTasksForRepoTaskArtifactDataByRef build() {
        return new GitHubListTasksForRepoTaskArtifactDataByRef(headRef, baseRef);
    }
}
