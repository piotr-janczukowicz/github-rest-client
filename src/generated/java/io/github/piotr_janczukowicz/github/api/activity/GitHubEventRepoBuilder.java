package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEventRepoBuilder {

    private long id;
    private String name;
    private String url;

    private GitHubEventRepoBuilder() {}

    public static GitHubEventRepoBuilder builder() {
        return new GitHubEventRepoBuilder();
    }

    public static GitHubEventRepoBuilder builder(final GitHubEventRepo from) {
        return new GitHubEventRepoBuilder()
                .id(from.id())
                .name(from.name())
                .url(from.url());
    }

    public GitHubEventRepoBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubEventRepoBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubEventRepoBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubEventRepo build() {
        return new GitHubEventRepo(id, name, url);
    }
}
