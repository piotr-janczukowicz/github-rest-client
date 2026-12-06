package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListTasksForRepoTaskArtifactBuilder {

    private GitHubListTasksForRepoTaskArtifactProvider provider;
    private GitHubListTasksForRepoTaskArtifactType type;
    private GitHubListTasksForRepoTaskArtifactData data;

    private GitHubListTasksForRepoTaskArtifactBuilder() {}

    public static GitHubListTasksForRepoTaskArtifactBuilder builder() {
        return new GitHubListTasksForRepoTaskArtifactBuilder();
    }

    public static GitHubListTasksForRepoTaskArtifactBuilder builder(final GitHubListTasksForRepoTaskArtifact from) {
        return new GitHubListTasksForRepoTaskArtifactBuilder()
                .provider(from.provider())
                .type(from.type())
                .data(from.data());
    }

    public GitHubListTasksForRepoTaskArtifactBuilder provider(final GitHubListTasksForRepoTaskArtifactProvider provider) {
        this.provider = provider;
        return this;
    }

    public GitHubListTasksForRepoTaskArtifactBuilder type(final GitHubListTasksForRepoTaskArtifactType type) {
        this.type = type;
        return this;
    }

    public GitHubListTasksForRepoTaskArtifactBuilder data(final GitHubListTasksForRepoTaskArtifactData data) {
        this.data = data;
        return this;
    }

    public GitHubListTasksForRepoTaskArtifact build() {
        return new GitHubListTasksForRepoTaskArtifact(provider, type, data);
    }
}
