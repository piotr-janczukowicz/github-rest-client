package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListTasksTaskArtifactBuilder {

    private GitHubListTasksTaskArtifactProvider provider;
    private GitHubListTasksTaskArtifactType type;
    private GitHubListTasksTaskArtifactData data;

    private GitHubListTasksTaskArtifactBuilder() {}

    public static GitHubListTasksTaskArtifactBuilder builder() {
        return new GitHubListTasksTaskArtifactBuilder();
    }

    public static GitHubListTasksTaskArtifactBuilder builder(final GitHubListTasksTaskArtifact from) {
        return new GitHubListTasksTaskArtifactBuilder()
                .provider(from.provider())
                .type(from.type())
                .data(from.data());
    }

    public GitHubListTasksTaskArtifactBuilder provider(final GitHubListTasksTaskArtifactProvider provider) {
        this.provider = provider;
        return this;
    }

    public GitHubListTasksTaskArtifactBuilder type(final GitHubListTasksTaskArtifactType type) {
        this.type = type;
        return this;
    }

    public GitHubListTasksTaskArtifactBuilder data(final GitHubListTasksTaskArtifactData data) {
        this.data = data;
        return this;
    }

    public GitHubListTasksTaskArtifact build() {
        return new GitHubListTasksTaskArtifact(provider, type, data);
    }
}
