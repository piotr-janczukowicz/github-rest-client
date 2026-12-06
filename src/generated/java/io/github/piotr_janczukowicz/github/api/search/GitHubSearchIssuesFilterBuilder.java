package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSearchIssuesFilterBuilder {

    private String q;
    private GitHubIssueSearchSort sort;
    private GitHubSearchOrder order;
    private String advancedSearch;
    private GitHubIssueSearchQueryType searchType;

    private GitHubSearchIssuesFilterBuilder() {}

    public static GitHubSearchIssuesFilterBuilder builder() {
        return new GitHubSearchIssuesFilterBuilder();
    }

    public static GitHubSearchIssuesFilterBuilder builder(final GitHubSearchIssuesFilter from) {
        return new GitHubSearchIssuesFilterBuilder()
                .q(from.q())
                .sort(from.sort())
                .order(from.order())
                .advancedSearch(from.advancedSearch())
                .searchType(from.searchType());
    }

    public GitHubSearchIssuesFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public GitHubSearchIssuesFilterBuilder sort(final GitHubIssueSearchSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubSearchIssuesFilterBuilder order(final GitHubSearchOrder order) {
        this.order = order;
        return this;
    }

    public GitHubSearchIssuesFilterBuilder advancedSearch(final String advancedSearch) {
        this.advancedSearch = advancedSearch;
        return this;
    }

    public GitHubSearchIssuesFilterBuilder searchType(final GitHubIssueSearchQueryType searchType) {
        this.searchType = searchType;
        return this;
    }

    public GitHubSearchIssuesFilter build() {
        return new GitHubSearchIssuesFilter(q, sort, order, advancedSearch, searchType);
    }
}
