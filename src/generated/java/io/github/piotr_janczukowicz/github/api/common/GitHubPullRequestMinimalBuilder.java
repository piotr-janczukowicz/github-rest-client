package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestMinimalBuilder {

    private long id;
    private int number;
    private String url;
    private GitHubPullRequestMinimalRef head;
    private GitHubPullRequestMinimalRef base;

    private GitHubPullRequestMinimalBuilder() {}

    public static GitHubPullRequestMinimalBuilder builder() {
        return new GitHubPullRequestMinimalBuilder();
    }

    public static GitHubPullRequestMinimalBuilder builder(final GitHubPullRequestMinimal from) {
        return new GitHubPullRequestMinimalBuilder()
                .id(from.id())
                .number(from.number())
                .url(from.url())
                .head(from.head())
                .base(from.base());
    }

    public GitHubPullRequestMinimalBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubPullRequestMinimalBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubPullRequestMinimalBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPullRequestMinimalBuilder head(final GitHubPullRequestMinimalRef head) {
        this.head = head;
        return this;
    }

    public GitHubPullRequestMinimalBuilder base(final GitHubPullRequestMinimalRef base) {
        this.base = base;
        return this;
    }

    public GitHubPullRequestMinimal build() {
        return new GitHubPullRequestMinimal(id, number, url, head, base);
    }
}
