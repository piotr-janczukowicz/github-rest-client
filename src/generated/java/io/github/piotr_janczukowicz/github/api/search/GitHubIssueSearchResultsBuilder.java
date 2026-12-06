package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubIssueSearchResultsBuilder {

    private int totalCount;
    private boolean incompleteResults;
    private List<GitHubIssueSearchResultItem> items;
    private GitHubIssueSearchResultsSearchType searchType;
    private List<GitHubIssueSearchResultsLexicalFallbackReason> lexicalFallbackReason;

    private GitHubIssueSearchResultsBuilder() {}

    public static GitHubIssueSearchResultsBuilder builder() {
        return new GitHubIssueSearchResultsBuilder();
    }

    public static GitHubIssueSearchResultsBuilder builder(final GitHubIssueSearchResults from) {
        return new GitHubIssueSearchResultsBuilder()
                .totalCount(from.totalCount())
                .incompleteResults(from.incompleteResults())
                .items(from.items())
                .searchType(from.searchType())
                .lexicalFallbackReason(from.lexicalFallbackReason());
    }

    public GitHubIssueSearchResultsBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubIssueSearchResultsBuilder incompleteResults(final boolean incompleteResults) {
        this.incompleteResults = incompleteResults;
        return this;
    }

    public GitHubIssueSearchResultsBuilder items(final List<GitHubIssueSearchResultItem> items) {
        this.items = items;
        return this;
    }

    public GitHubIssueSearchResultsBuilder searchType(final GitHubIssueSearchResultsSearchType searchType) {
        this.searchType = searchType;
        return this;
    }

    public GitHubIssueSearchResultsBuilder lexicalFallbackReason(final List<GitHubIssueSearchResultsLexicalFallbackReason> lexicalFallbackReason) {
        this.lexicalFallbackReason = lexicalFallbackReason;
        return this;
    }

    public GitHubIssueSearchResults build() {
        return new GitHubIssueSearchResults(totalCount, incompleteResults, items, searchType, lexicalFallbackReason);
    }
}
