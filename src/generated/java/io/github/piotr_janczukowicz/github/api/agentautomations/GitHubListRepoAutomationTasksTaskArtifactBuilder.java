package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListRepoAutomationTasksTaskArtifactBuilder {

    private GitHubListRepoAutomationTasksTaskArtifactProvider provider;
    private GitHubListRepoAutomationTasksTaskArtifactType type;
    private GitHubListRepoAutomationTasksTaskArtifactData data;

    private GitHubListRepoAutomationTasksTaskArtifactBuilder() {}

    public static GitHubListRepoAutomationTasksTaskArtifactBuilder builder() {
        return new GitHubListRepoAutomationTasksTaskArtifactBuilder();
    }

    public static GitHubListRepoAutomationTasksTaskArtifactBuilder builder(final GitHubListRepoAutomationTasksTaskArtifact from) {
        return new GitHubListRepoAutomationTasksTaskArtifactBuilder()
                .provider(from.provider())
                .type(from.type())
                .data(from.data());
    }

    public GitHubListRepoAutomationTasksTaskArtifactBuilder provider(final GitHubListRepoAutomationTasksTaskArtifactProvider provider) {
        this.provider = provider;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskArtifactBuilder type(final GitHubListRepoAutomationTasksTaskArtifactType type) {
        this.type = type;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskArtifactBuilder data(final GitHubListRepoAutomationTasksTaskArtifactData data) {
        this.data = data;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskArtifact build() {
        return new GitHubListRepoAutomationTasksTaskArtifact(provider, type, data);
    }
}
