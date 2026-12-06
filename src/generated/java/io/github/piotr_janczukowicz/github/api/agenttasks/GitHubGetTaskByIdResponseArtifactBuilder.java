package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTaskByIdResponseArtifactBuilder {

    private GitHubGetTaskByIdResponseArtifactProvider provider;
    private GitHubGetTaskByIdResponseArtifactType type;
    private GitHubGetTaskByIdResponseArtifactData data;

    private GitHubGetTaskByIdResponseArtifactBuilder() {}

    public static GitHubGetTaskByIdResponseArtifactBuilder builder() {
        return new GitHubGetTaskByIdResponseArtifactBuilder();
    }

    public static GitHubGetTaskByIdResponseArtifactBuilder builder(final GitHubGetTaskByIdResponseArtifact from) {
        return new GitHubGetTaskByIdResponseArtifactBuilder()
                .provider(from.provider())
                .type(from.type())
                .data(from.data());
    }

    public GitHubGetTaskByIdResponseArtifactBuilder provider(final GitHubGetTaskByIdResponseArtifactProvider provider) {
        this.provider = provider;
        return this;
    }

    public GitHubGetTaskByIdResponseArtifactBuilder type(final GitHubGetTaskByIdResponseArtifactType type) {
        this.type = type;
        return this;
    }

    public GitHubGetTaskByIdResponseArtifactBuilder data(final GitHubGetTaskByIdResponseArtifactData data) {
        this.data = data;
        return this;
    }

    public GitHubGetTaskByIdResponseArtifact build() {
        return new GitHubGetTaskByIdResponseArtifact(provider, type, data);
    }
}
