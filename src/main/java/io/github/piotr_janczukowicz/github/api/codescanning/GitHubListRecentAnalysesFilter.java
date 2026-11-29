package io.github.piotr_janczukowicz.github.api.codescanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListRecentAnalysesFilter(
        @Nullable String toolName,
        @Nullable String toolGuid,
        @Nullable Integer pr,
        @Nullable String ref,
        @Nullable String sarifId,
        @Nullable GitHubDirection direction,
        @Nullable GitHubListRecentAnalysesSort sort) {
    public static GitHubListRecentAnalysesFilter empty() {
        return GitHubListRecentAnalysesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("tool_name", toolName)
                .text("tool_guid", toolGuid)
                .value("pr", pr)
                .text("ref", ref)
                .text("sarif_id", sarifId)
                .value("direction", direction, GitHubDirection::value)
                .value("sort", sort, GitHubListRecentAnalysesSort::value)
                .build();
    }
}
