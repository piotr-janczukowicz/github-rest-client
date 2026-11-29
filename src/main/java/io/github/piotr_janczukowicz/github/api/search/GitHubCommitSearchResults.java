package io.github.piotr_janczukowicz.github.api.search;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCommitSearchResults(
        int totalCount, boolean incompleteResults, List<GitHubCommitSearchResultItem> items) {
    public GitHubCommitSearchResults {
        requireNonNull(items, "items");
    }
}
