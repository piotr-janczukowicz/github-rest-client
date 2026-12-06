package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubListActionsCachesFilter(
        @Nullable String ref,
        @Nullable String key,
        @Nullable GitHubActionsCacheListSort sort,
        @Nullable GitHubDirection direction) {
    public static GitHubListActionsCachesFilter empty() {
        return GitHubListActionsCachesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("ref", ref)
                .text("key", key)
                .value("sort", sort, GitHubActionsCacheListSort::value)
                .value("direction", direction, GitHubDirection::value)
                .build();
    }
}
