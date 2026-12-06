package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSnapshotJobBuilder {

    private String id;
    private String correlator;
    private String htmlUrl;

    private GitHubSnapshotJobBuilder() {}

    public static GitHubSnapshotJobBuilder builder() {
        return new GitHubSnapshotJobBuilder();
    }

    public static GitHubSnapshotJobBuilder builder(final GitHubSnapshotJob from) {
        return new GitHubSnapshotJobBuilder()
                .id(from.id())
                .correlator(from.correlator())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubSnapshotJobBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubSnapshotJobBuilder correlator(final String correlator) {
        this.correlator = correlator;
        return this;
    }

    public GitHubSnapshotJobBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubSnapshotJob build() {
        return new GitHubSnapshotJob(id, correlator, htmlUrl);
    }
}
