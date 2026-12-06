package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSearchReposFilterBuilder {

    private String q;
    private GitHubRepoSearchSort sort;
    private GitHubSearchOrder order;

    private GitHubSearchReposFilterBuilder() {}

    public static GitHubSearchReposFilterBuilder builder() {
        return new GitHubSearchReposFilterBuilder();
    }

    public static GitHubSearchReposFilterBuilder builder(final GitHubSearchReposFilter from) {
        return new GitHubSearchReposFilterBuilder()
                .q(from.q())
                .sort(from.sort())
                .order(from.order());
    }

    public GitHubSearchReposFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public GitHubSearchReposFilterBuilder sort(final GitHubRepoSearchSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubSearchReposFilterBuilder order(final GitHubSearchOrder order) {
        this.order = order;
        return this;
    }

    public GitHubSearchReposFilter build() {
        return new GitHubSearchReposFilter(q, sort, order);
    }
}
