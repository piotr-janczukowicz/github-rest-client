package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListForOrgFilter(
        @Nullable GitHubOrgReposListType type,
        @Nullable GitHubReposSort sort,
        @Nullable GitHubReposSortDirection direction) {
    public static GitHubListForOrgFilter empty() {
        return GitHubListForOrgFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("type", type, GitHubOrgReposListType::value)
                .value("sort", sort, GitHubReposSort::value)
                .value("direction", direction, GitHubReposSortDirection::value)
                .build();
    }
}
