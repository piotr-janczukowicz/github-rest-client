package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListPullRequestsFilterBuilder {

    private GitHubListPullRequestsState state;
    private String head;
    private String base;
    private GitHubListPullRequestsSort sort;
    private GitHubListPullRequestsDirection direction;

    private GitHubListPullRequestsFilterBuilder() {}

    public static GitHubListPullRequestsFilterBuilder builder() {
        return new GitHubListPullRequestsFilterBuilder();
    }

    public static GitHubListPullRequestsFilterBuilder builder(final GitHubListPullRequestsFilter from) {
        return new GitHubListPullRequestsFilterBuilder()
                .state(from.state())
                .head(from.head())
                .base(from.base())
                .sort(from.sort())
                .direction(from.direction());
    }

    public GitHubListPullRequestsFilterBuilder state(final GitHubListPullRequestsState state) {
        this.state = state;
        return this;
    }

    public GitHubListPullRequestsFilterBuilder head(final String head) {
        this.head = head;
        return this;
    }

    public GitHubListPullRequestsFilterBuilder base(final String base) {
        this.base = base;
        return this;
    }

    public GitHubListPullRequestsFilterBuilder sort(final GitHubListPullRequestsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListPullRequestsFilterBuilder direction(final GitHubListPullRequestsDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListPullRequestsFilter build() {
        return new GitHubListPullRequestsFilter(state, head, base, sort, direction);
    }
}
