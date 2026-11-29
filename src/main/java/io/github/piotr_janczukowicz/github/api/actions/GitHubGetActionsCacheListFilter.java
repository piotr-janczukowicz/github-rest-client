package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubGetActionsCacheListFilter(
        @Nullable String ref,
        @Nullable String key,
        @Nullable GitHubActionsCacheListSort sort,
        @Nullable GitHubDirection direction) {
    public static GitHubGetActionsCacheListFilter empty() {
        return GitHubGetActionsCacheListFilterBuilder.builder().build();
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
