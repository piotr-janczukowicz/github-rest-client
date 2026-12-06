package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUserSearchResultsBuilder {

    private int totalCount;
    private boolean incompleteResults;
    private List<GitHubUserSearchResultItem> items;

    private GitHubUserSearchResultsBuilder() {}

    public static GitHubUserSearchResultsBuilder builder() {
        return new GitHubUserSearchResultsBuilder();
    }

    public static GitHubUserSearchResultsBuilder builder(final GitHubUserSearchResults from) {
        return new GitHubUserSearchResultsBuilder()
                .totalCount(from.totalCount())
                .incompleteResults(from.incompleteResults())
                .items(from.items());
    }

    public GitHubUserSearchResultsBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubUserSearchResultsBuilder incompleteResults(final boolean incompleteResults) {
        this.incompleteResults = incompleteResults;
        return this;
    }

    public GitHubUserSearchResultsBuilder items(final List<GitHubUserSearchResultItem> items) {
        this.items = items;
        return this;
    }

    public GitHubUserSearchResults build() {
        return new GitHubUserSearchResults(totalCount, incompleteResults, items);
    }
}
