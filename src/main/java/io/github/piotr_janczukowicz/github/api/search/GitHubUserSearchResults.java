package io.github.piotr_janczukowicz.github.api.search;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubUserSearchResults(
        int totalCount, boolean incompleteResults, List<GitHubUserSearchResultItem> items) {
    public GitHubUserSearchResults {
        requireNonNull(items, "items");
    }
}
