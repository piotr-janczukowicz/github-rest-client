package io.github.piotr_janczukowicz.github.api.search;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSearchIssuesFilter(
        String q,
        @Nullable GitHubIssueSearchSort sort,
        @Nullable GitHubSearchOrder order,
        @Nullable String advancedSearch,
        @Nullable GitHubIssueSearchQueryType searchType) {
    public GitHubSearchIssuesFilter {
        requireNotBlank(q, "q");
    }

    public static GitHubSearchIssuesFilter of(final String q) {
        return GitHubSearchIssuesFilterBuilder.builder().q(q).build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("q", q)
                .value("sort", sort, GitHubIssueSearchSort::value)
                .value("order", order, GitHubSearchOrder::value)
                .text("advanced_search", advancedSearch)
                .value("search_type", searchType, GitHubIssueSearchQueryType::value)
                .build();
    }
}
