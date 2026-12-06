package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSearchCodeFilterBuilder {

    private String q;
    private GitHubCodeSearchSort sort;
    private GitHubSearchOrder order;

    private GitHubSearchCodeFilterBuilder() {}

    public static GitHubSearchCodeFilterBuilder builder() {
        return new GitHubSearchCodeFilterBuilder();
    }

    public static GitHubSearchCodeFilterBuilder builder(final GitHubSearchCodeFilter from) {
        return new GitHubSearchCodeFilterBuilder()
                .q(from.q())
                .sort(from.sort())
                .order(from.order());
    }

    public GitHubSearchCodeFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public GitHubSearchCodeFilterBuilder sort(final GitHubCodeSearchSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubSearchCodeFilterBuilder order(final GitHubSearchOrder order) {
        this.order = order;
        return this;
    }

    public GitHubSearchCodeFilter build() {
        return new GitHubSearchCodeFilter(q, sort, order);
    }
}
