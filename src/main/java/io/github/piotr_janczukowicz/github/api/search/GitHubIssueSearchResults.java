package io.github.piotr_janczukowicz.github.api.search;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubIssueSearchResults(
        int totalCount,
        boolean incompleteResults,
        List<GitHubIssueSearchResultItem> items,
        GitHubIssueSearchResultsSearchType searchType,
        @Nullable List<GitHubIssueSearchResultsLexicalFallbackReason> lexicalFallbackReason) {
    public GitHubIssueSearchResults {
        requireNonNull(items, "items");
        requireNonNull(searchType, "searchType");
    }
}
