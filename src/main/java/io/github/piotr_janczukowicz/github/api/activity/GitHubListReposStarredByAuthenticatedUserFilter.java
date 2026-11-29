package io.github.piotr_janczukowicz.github.api.activity;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListReposStarredByAuthenticatedUserFilter(
        @Nullable GitHubSortStarred sort, @Nullable GitHubDirection direction) {
    public static GitHubListReposStarredByAuthenticatedUserFilter empty() {
        return GitHubListReposStarredByAuthenticatedUserFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("sort", sort, GitHubSortStarred::value)
                .value("direction", direction, GitHubDirection::value)
                .build();
    }
}
