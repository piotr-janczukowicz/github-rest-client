package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListArtifactsForRepoFilterBuilder {

    private String name;

    private GitHubListArtifactsForRepoFilterBuilder() {}

    public static GitHubListArtifactsForRepoFilterBuilder builder() {
        return new GitHubListArtifactsForRepoFilterBuilder();
    }

    public static GitHubListArtifactsForRepoFilterBuilder builder(final GitHubListArtifactsForRepoFilter from) {
        return new GitHubListArtifactsForRepoFilterBuilder()
                .name(from.name());
    }

    public GitHubListArtifactsForRepoFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubListArtifactsForRepoFilter build() {
        return new GitHubListArtifactsForRepoFilter(name);
    }
}
