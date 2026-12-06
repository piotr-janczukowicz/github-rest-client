package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateTaskInRepoResponseArtifactBuilder {

    private GitHubCreateTaskInRepoResponseArtifactProvider provider;
    private GitHubCreateTaskInRepoResponseArtifactType type;
    private GitHubCreateTaskInRepoResponseArtifactData data;

    private GitHubCreateTaskInRepoResponseArtifactBuilder() {}

    public static GitHubCreateTaskInRepoResponseArtifactBuilder builder() {
        return new GitHubCreateTaskInRepoResponseArtifactBuilder();
    }

    public static GitHubCreateTaskInRepoResponseArtifactBuilder builder(final GitHubCreateTaskInRepoResponseArtifact from) {
        return new GitHubCreateTaskInRepoResponseArtifactBuilder()
                .provider(from.provider())
                .type(from.type())
                .data(from.data());
    }

    public GitHubCreateTaskInRepoResponseArtifactBuilder provider(final GitHubCreateTaskInRepoResponseArtifactProvider provider) {
        this.provider = provider;
        return this;
    }

    public GitHubCreateTaskInRepoResponseArtifactBuilder type(final GitHubCreateTaskInRepoResponseArtifactType type) {
        this.type = type;
        return this;
    }

    public GitHubCreateTaskInRepoResponseArtifactBuilder data(final GitHubCreateTaskInRepoResponseArtifactData data) {
        this.data = data;
        return this;
    }

    public GitHubCreateTaskInRepoResponseArtifact build() {
        return new GitHubCreateTaskInRepoResponseArtifact(provider, type, data);
    }
}
