package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubListRepositoriesForAuthenticatedUserFilter(
        @Nullable GitHubAuthenticatedUserReposVisibility visibility,
        @Nullable String affiliation,
        @Nullable GitHubAuthenticatedUserReposType type,
        @Nullable GitHubReposSort sort,
        @Nullable GitHubReposSortDirection direction,
        @Nullable Instant since,
        @Nullable Instant before) {
    public static GitHubListRepositoriesForAuthenticatedUserFilter empty() {
        return GitHubListRepositoriesForAuthenticatedUserFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("visibility", visibility, GitHubAuthenticatedUserReposVisibility::value)
                .text("affiliation", affiliation)
                .value("type", type, GitHubAuthenticatedUserReposType::value)
                .value("sort", sort, GitHubReposSort::value)
                .value("direction", direction, GitHubReposSortDirection::value)
                .value("since", since)
                .value("before", before)
                .build();
    }
}
