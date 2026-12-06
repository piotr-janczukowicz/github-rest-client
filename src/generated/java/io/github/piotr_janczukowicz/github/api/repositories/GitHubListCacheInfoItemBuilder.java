package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListCacheInfoItemBuilder {

    private String host;
    private String location;
    private GitHubListCacheInfoItemGit git;

    private GitHubListCacheInfoItemBuilder() {}

    public static GitHubListCacheInfoItemBuilder builder() {
        return new GitHubListCacheInfoItemBuilder();
    }

    public static GitHubListCacheInfoItemBuilder builder(final GitHubListCacheInfoItem from) {
        return new GitHubListCacheInfoItemBuilder()
                .host(from.host())
                .location(from.location())
                .git(from.git());
    }

    public GitHubListCacheInfoItemBuilder host(final String host) {
        this.host = host;
        return this;
    }

    public GitHubListCacheInfoItemBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitHubListCacheInfoItemBuilder git(final GitHubListCacheInfoItemGit git) {
        this.git = git;
        return this;
    }

    public GitHubListCacheInfoItem build() {
        return new GitHubListCacheInfoItem(host, location, git);
    }
}
