package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSnapshotDetectorBuilder {

    private String name;
    private String version;
    private String url;

    private GitHubSnapshotDetectorBuilder() {}

    public static GitHubSnapshotDetectorBuilder builder() {
        return new GitHubSnapshotDetectorBuilder();
    }

    public static GitHubSnapshotDetectorBuilder builder(final GitHubSnapshotDetector from) {
        return new GitHubSnapshotDetectorBuilder()
                .name(from.name())
                .version(from.version())
                .url(from.url());
    }

    public GitHubSnapshotDetectorBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubSnapshotDetectorBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitHubSnapshotDetectorBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubSnapshotDetector build() {
        return new GitHubSnapshotDetector(name, version, url);
    }
}
