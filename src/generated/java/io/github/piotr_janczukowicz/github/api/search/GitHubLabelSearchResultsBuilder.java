package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubLabelSearchResultsBuilder {

    private int totalCount;
    private boolean incompleteResults;
    private List<GitHubLabelSearchResultItem> items;

    private GitHubLabelSearchResultsBuilder() {}

    public static GitHubLabelSearchResultsBuilder builder() {
        return new GitHubLabelSearchResultsBuilder();
    }

    public static GitHubLabelSearchResultsBuilder builder(final GitHubLabelSearchResults from) {
        return new GitHubLabelSearchResultsBuilder()
                .totalCount(from.totalCount())
                .incompleteResults(from.incompleteResults())
                .items(from.items());
    }

    public GitHubLabelSearchResultsBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubLabelSearchResultsBuilder incompleteResults(final boolean incompleteResults) {
        this.incompleteResults = incompleteResults;
        return this;
    }

    public GitHubLabelSearchResultsBuilder items(final List<GitHubLabelSearchResultItem> items) {
        this.items = items;
        return this;
    }

    public GitHubLabelSearchResults build() {
        return new GitHubLabelSearchResults(totalCount, incompleteResults, items);
    }
}
