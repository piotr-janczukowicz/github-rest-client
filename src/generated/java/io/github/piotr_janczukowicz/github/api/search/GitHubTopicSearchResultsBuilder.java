package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubTopicSearchResultsBuilder {

    private int totalCount;
    private boolean incompleteResults;
    private List<GitHubTopicSearchResultItem> items;

    private GitHubTopicSearchResultsBuilder() {}

    public static GitHubTopicSearchResultsBuilder builder() {
        return new GitHubTopicSearchResultsBuilder();
    }

    public static GitHubTopicSearchResultsBuilder builder(final GitHubTopicSearchResults from) {
        return new GitHubTopicSearchResultsBuilder()
                .totalCount(from.totalCount())
                .incompleteResults(from.incompleteResults())
                .items(from.items());
    }

    public GitHubTopicSearchResultsBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubTopicSearchResultsBuilder incompleteResults(final boolean incompleteResults) {
        this.incompleteResults = incompleteResults;
        return this;
    }

    public GitHubTopicSearchResultsBuilder items(final List<GitHubTopicSearchResultItem> items) {
        this.items = items;
        return this;
    }

    public GitHubTopicSearchResults build() {
        return new GitHubTopicSearchResults(totalCount, incompleteResults, items);
    }
}
