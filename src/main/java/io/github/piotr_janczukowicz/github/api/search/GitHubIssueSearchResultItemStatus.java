package io.github.piotr_janczukowicz.github.api.search;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubIssueSearchResultItemStatus(long id, String name, String category) {
    public GitHubIssueSearchResultItemStatus {
        requireNonNull(name, "name");
        requireNonNull(category, "category");
    }
}
