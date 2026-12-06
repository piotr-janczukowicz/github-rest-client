package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListRepoAutomationTasksTaskArtifactDataByIdBuilder {

    private long id;
    private String globalId;

    private GitHubListRepoAutomationTasksTaskArtifactDataByIdBuilder() {}

    public static GitHubListRepoAutomationTasksTaskArtifactDataByIdBuilder builder() {
        return new GitHubListRepoAutomationTasksTaskArtifactDataByIdBuilder();
    }

    public static GitHubListRepoAutomationTasksTaskArtifactDataByIdBuilder builder(final GitHubListRepoAutomationTasksTaskArtifactDataById from) {
        return new GitHubListRepoAutomationTasksTaskArtifactDataByIdBuilder()
                .id(from.id())
                .globalId(from.globalId());
    }

    public GitHubListRepoAutomationTasksTaskArtifactDataByIdBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskArtifactDataByIdBuilder globalId(final String globalId) {
        this.globalId = globalId;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskArtifactDataById build() {
        return new GitHubListRepoAutomationTasksTaskArtifactDataById(id, globalId);
    }
}
