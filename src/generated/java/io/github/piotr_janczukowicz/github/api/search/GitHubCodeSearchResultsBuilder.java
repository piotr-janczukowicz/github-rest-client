package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCodeSearchResultsBuilder {

    private int totalCount;
    private boolean incompleteResults;
    private List<GitHubCodeSearchResultItem> items;

    private GitHubCodeSearchResultsBuilder() {}

    public static GitHubCodeSearchResultsBuilder builder() {
        return new GitHubCodeSearchResultsBuilder();
    }

    public static GitHubCodeSearchResultsBuilder builder(final GitHubCodeSearchResults from) {
        return new GitHubCodeSearchResultsBuilder()
                .totalCount(from.totalCount())
                .incompleteResults(from.incompleteResults())
                .items(from.items());
    }

    public GitHubCodeSearchResultsBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubCodeSearchResultsBuilder incompleteResults(final boolean incompleteResults) {
        this.incompleteResults = incompleteResults;
        return this;
    }

    public GitHubCodeSearchResultsBuilder items(final List<GitHubCodeSearchResultItem> items) {
        this.items = items;
        return this;
    }

    public GitHubCodeSearchResults build() {
        return new GitHubCodeSearchResults(totalCount, incompleteResults, items);
    }
}
