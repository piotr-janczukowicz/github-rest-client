package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManifestFileBuilder {

    private String sourceLocation;

    private GitHubManifestFileBuilder() {}

    public static GitHubManifestFileBuilder builder() {
        return new GitHubManifestFileBuilder();
    }

    public static GitHubManifestFileBuilder builder(final GitHubManifestFile from) {
        return new GitHubManifestFileBuilder()
                .sourceLocation(from.sourceLocation());
    }

    public GitHubManifestFileBuilder sourceLocation(final String sourceLocation) {
        this.sourceLocation = sourceLocation;
        return this;
    }

    public GitHubManifestFile build() {
        return new GitHubManifestFile(sourceLocation);
    }
}
