package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSearchUsersFilterBuilder {

    private String q;
    private GitHubUserSearchSort sort;
    private GitHubSearchOrder order;

    private GitHubSearchUsersFilterBuilder() {}

    public static GitHubSearchUsersFilterBuilder builder() {
        return new GitHubSearchUsersFilterBuilder();
    }

    public static GitHubSearchUsersFilterBuilder builder(final GitHubSearchUsersFilter from) {
        return new GitHubSearchUsersFilterBuilder()
                .q(from.q())
                .sort(from.sort())
                .order(from.order());
    }

    public GitHubSearchUsersFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public GitHubSearchUsersFilterBuilder sort(final GitHubUserSearchSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubSearchUsersFilterBuilder order(final GitHubSearchOrder order) {
        this.order = order;
        return this;
    }

    public GitHubSearchUsersFilter build() {
        return new GitHubSearchUsersFilter(q, sort, order);
    }
}
