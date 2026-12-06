package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTaskByRepoAndIdResponseArtifactBuilder {

    private GitHubGetTaskByRepoAndIdResponseArtifactProvider provider;
    private GitHubGetTaskByRepoAndIdResponseArtifactType type;
    private GitHubGetTaskByRepoAndIdResponseArtifactData data;

    private GitHubGetTaskByRepoAndIdResponseArtifactBuilder() {}

    public static GitHubGetTaskByRepoAndIdResponseArtifactBuilder builder() {
        return new GitHubGetTaskByRepoAndIdResponseArtifactBuilder();
    }

    public static GitHubGetTaskByRepoAndIdResponseArtifactBuilder builder(final GitHubGetTaskByRepoAndIdResponseArtifact from) {
        return new GitHubGetTaskByRepoAndIdResponseArtifactBuilder()
                .provider(from.provider())
                .type(from.type())
                .data(from.data());
    }

    public GitHubGetTaskByRepoAndIdResponseArtifactBuilder provider(final GitHubGetTaskByRepoAndIdResponseArtifactProvider provider) {
        this.provider = provider;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseArtifactBuilder type(final GitHubGetTaskByRepoAndIdResponseArtifactType type) {
        this.type = type;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseArtifactBuilder data(final GitHubGetTaskByRepoAndIdResponseArtifactData data) {
        this.data = data;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseArtifact build() {
        return new GitHubGetTaskByRepoAndIdResponseArtifact(provider, type, data);
    }
}
