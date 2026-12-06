package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestMinimalRepoBuilder {

    private long id;
    private String url;
    private String name;

    private GitHubPullRequestMinimalRepoBuilder() {}

    public static GitHubPullRequestMinimalRepoBuilder builder() {
        return new GitHubPullRequestMinimalRepoBuilder();
    }

    public static GitHubPullRequestMinimalRepoBuilder builder(final GitHubPullRequestMinimalRepo from) {
        return new GitHubPullRequestMinimalRepoBuilder()
                .id(from.id())
                .url(from.url())
                .name(from.name());
    }

    public GitHubPullRequestMinimalRepoBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubPullRequestMinimalRepoBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPullRequestMinimalRepoBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubPullRequestMinimalRepo build() {
        return new GitHubPullRequestMinimalRepo(id, url, name);
    }
}
