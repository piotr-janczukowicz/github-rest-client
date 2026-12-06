package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListRepoAutomationTasksTaskArtifactDataByRefBuilder {

    private String headRef;
    private String baseRef;

    private GitHubListRepoAutomationTasksTaskArtifactDataByRefBuilder() {}

    public static GitHubListRepoAutomationTasksTaskArtifactDataByRefBuilder builder() {
        return new GitHubListRepoAutomationTasksTaskArtifactDataByRefBuilder();
    }

    public static GitHubListRepoAutomationTasksTaskArtifactDataByRefBuilder builder(final GitHubListRepoAutomationTasksTaskArtifactDataByRef from) {
        return new GitHubListRepoAutomationTasksTaskArtifactDataByRefBuilder()
                .headRef(from.headRef())
                .baseRef(from.baseRef());
    }

    public GitHubListRepoAutomationTasksTaskArtifactDataByRefBuilder headRef(final String headRef) {
        this.headRef = headRef;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskArtifactDataByRefBuilder baseRef(final String baseRef) {
        this.baseRef = baseRef;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskArtifactDataByRef build() {
        return new GitHubListRepoAutomationTasksTaskArtifactDataByRef(headRef, baseRef);
    }
}
