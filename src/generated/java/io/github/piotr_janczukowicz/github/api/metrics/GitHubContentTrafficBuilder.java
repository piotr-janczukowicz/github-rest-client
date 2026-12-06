package io.github.piotr_janczukowicz.github.api.metrics;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubContentTrafficBuilder {

    private String path;
    private String title;
    private int count;
    private int uniques;

    private GitHubContentTrafficBuilder() {}

    public static GitHubContentTrafficBuilder builder() {
        return new GitHubContentTrafficBuilder();
    }

    public static GitHubContentTrafficBuilder builder(final GitHubContentTraffic from) {
        return new GitHubContentTrafficBuilder()
                .path(from.path())
                .title(from.title())
                .count(from.count())
                .uniques(from.uniques());
    }

    public GitHubContentTrafficBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubContentTrafficBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubContentTrafficBuilder count(final int count) {
        this.count = count;
        return this;
    }

    public GitHubContentTrafficBuilder uniques(final int uniques) {
        this.uniques = uniques;
        return this;
    }

    public GitHubContentTraffic build() {
        return new GitHubContentTraffic(path, title, count, uniques);
    }
}
