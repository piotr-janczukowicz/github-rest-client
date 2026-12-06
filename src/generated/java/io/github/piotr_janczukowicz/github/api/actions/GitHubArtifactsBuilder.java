package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubArtifactsBuilder {

    private int totalCount;
    private List<GitHubArtifact> artifacts;

    private GitHubArtifactsBuilder() {}

    public static GitHubArtifactsBuilder builder() {
        return new GitHubArtifactsBuilder();
    }

    public static GitHubArtifactsBuilder builder(final GitHubArtifacts from) {
        return new GitHubArtifactsBuilder()
                .totalCount(from.totalCount())
                .artifacts(from.artifacts());
    }

    public GitHubArtifactsBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubArtifactsBuilder artifacts(final List<GitHubArtifact> artifacts) {
        this.artifacts = artifacts;
        return this;
    }

    public GitHubArtifacts build() {
        return new GitHubArtifacts(totalCount, artifacts);
    }
}
