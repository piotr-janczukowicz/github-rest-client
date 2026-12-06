package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestStackBuilder {

    private GitHubPullRequestStackBase base;
    private Long size;
    private Integer position;
    private Long id;
    private Integer number;

    private GitHubPullRequestStackBuilder() {}

    public static GitHubPullRequestStackBuilder builder() {
        return new GitHubPullRequestStackBuilder();
    }

    public static GitHubPullRequestStackBuilder builder(final GitHubPullRequestStack from) {
        return new GitHubPullRequestStackBuilder()
                .base(from.base())
                .size(from.size())
                .position(from.position())
                .id(from.id())
                .number(from.number());
    }

    public GitHubPullRequestStackBuilder base(final GitHubPullRequestStackBase base) {
        this.base = base;
        return this;
    }

    public GitHubPullRequestStackBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitHubPullRequestStackBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitHubPullRequestStackBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubPullRequestStackBuilder number(final Integer number) {
        this.number = number;
        return this;
    }

    public GitHubPullRequestStack build() {
        return new GitHubPullRequestStack(base, size, position, id, number);
    }
}
