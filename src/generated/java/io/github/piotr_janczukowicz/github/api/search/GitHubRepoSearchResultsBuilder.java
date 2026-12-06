package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepoSearchResultsBuilder {

    private int totalCount;
    private boolean incompleteResults;
    private List<GitHubRepoSearchResultItem> items;

    private GitHubRepoSearchResultsBuilder() {}

    public static GitHubRepoSearchResultsBuilder builder() {
        return new GitHubRepoSearchResultsBuilder();
    }

    public static GitHubRepoSearchResultsBuilder builder(final GitHubRepoSearchResults from) {
        return new GitHubRepoSearchResultsBuilder()
                .totalCount(from.totalCount())
                .incompleteResults(from.incompleteResults())
                .items(from.items());
    }

    public GitHubRepoSearchResultsBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubRepoSearchResultsBuilder incompleteResults(final boolean incompleteResults) {
        this.incompleteResults = incompleteResults;
        return this;
    }

    public GitHubRepoSearchResultsBuilder items(final List<GitHubRepoSearchResultItem> items) {
        this.items = items;
        return this;
    }

    public GitHubRepoSearchResults build() {
        return new GitHubRepoSearchResults(totalCount, incompleteResults, items);
    }
}
