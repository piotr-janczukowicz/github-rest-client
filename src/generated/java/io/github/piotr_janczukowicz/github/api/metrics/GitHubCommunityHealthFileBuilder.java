package io.github.piotr_janczukowicz.github.api.metrics;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCommunityHealthFileBuilder {

    private String url;
    private String htmlUrl;

    private GitHubCommunityHealthFileBuilder() {}

    public static GitHubCommunityHealthFileBuilder builder() {
        return new GitHubCommunityHealthFileBuilder();
    }

    public static GitHubCommunityHealthFileBuilder builder(final GitHubCommunityHealthFile from) {
        return new GitHubCommunityHealthFileBuilder()
                .url(from.url())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubCommunityHealthFileBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCommunityHealthFileBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCommunityHealthFile build() {
        return new GitHubCommunityHealthFile(url, htmlUrl);
    }
}
