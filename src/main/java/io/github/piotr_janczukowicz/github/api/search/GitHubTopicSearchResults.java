package io.github.piotr_janczukowicz.github.api.search;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubTopicSearchResults(
        int totalCount, boolean incompleteResults, List<GitHubTopicSearchResultItem> items) {
    public GitHubTopicSearchResults {
        requireNonNull(items, "items");
    }
}
