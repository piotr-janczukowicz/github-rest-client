package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListForUserFilter(
        @Nullable GitHubUserReposListType type,
        @Nullable GitHubReposSort sort,
        @Nullable GitHubReposSortDirection direction) {
    public static GitHubListForUserFilter empty() {
        return GitHubListForUserFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("type", type, GitHubUserReposListType::value)
                .value("sort", sort, GitHubReposSort::value)
                .value("direction", direction, GitHubReposSortDirection::value)
                .build();
    }
}
