package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSearchCommitsFilterBuilder {

    private String q;
    private GitHubCommitSearchSort sort;
    private GitHubSearchOrder order;

    private GitHubSearchCommitsFilterBuilder() {}

    public static GitHubSearchCommitsFilterBuilder builder() {
        return new GitHubSearchCommitsFilterBuilder();
    }

    public static GitHubSearchCommitsFilterBuilder builder(final GitHubSearchCommitsFilter from) {
        return new GitHubSearchCommitsFilterBuilder()
                .q(from.q())
                .sort(from.sort())
                .order(from.order());
    }

    public GitHubSearchCommitsFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public GitHubSearchCommitsFilterBuilder sort(final GitHubCommitSearchSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubSearchCommitsFilterBuilder order(final GitHubSearchOrder order) {
        this.order = order;
        return this;
    }

    public GitHubSearchCommitsFilter build() {
        return new GitHubSearchCommitsFilter(q, sort, order);
    }
}
