package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCommitSearchResultsBuilder {

    private int totalCount;
    private boolean incompleteResults;
    private List<GitHubCommitSearchResultItem> items;

    private GitHubCommitSearchResultsBuilder() {}

    public static GitHubCommitSearchResultsBuilder builder() {
        return new GitHubCommitSearchResultsBuilder();
    }

    public static GitHubCommitSearchResultsBuilder builder(final GitHubCommitSearchResults from) {
        return new GitHubCommitSearchResultsBuilder()
                .totalCount(from.totalCount())
                .incompleteResults(from.incompleteResults())
                .items(from.items());
    }

    public GitHubCommitSearchResultsBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubCommitSearchResultsBuilder incompleteResults(final boolean incompleteResults) {
        this.incompleteResults = incompleteResults;
        return this;
    }

    public GitHubCommitSearchResultsBuilder items(final List<GitHubCommitSearchResultItem> items) {
        this.items = items;
        return this;
    }

    public GitHubCommitSearchResults build() {
        return new GitHubCommitSearchResults(totalCount, incompleteResults, items);
    }
}
