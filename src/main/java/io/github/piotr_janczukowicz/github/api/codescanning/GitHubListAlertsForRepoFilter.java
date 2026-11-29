package io.github.piotr_janczukowicz.github.api.codescanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListAlertsForRepoFilter(
        @Nullable String toolName,
        @Nullable String toolGuid,
        @Nullable String ref,
        @Nullable Integer pr,
        @Nullable GitHubDirection direction,
        @Nullable GitHubListAlertsForRepoSort sort,
        @Nullable GitHubCodeScanningAlertStateQuery state,
        @Nullable GitHubCodeScanningAlertSeverity severity,
        @Nullable String assignees) {
    public static GitHubListAlertsForRepoFilter empty() {
        return GitHubListAlertsForRepoFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("tool_name", toolName)
                .text("tool_guid", toolGuid)
                .text("ref", ref)
                .value("pr", pr)
                .value("direction", direction, GitHubDirection::value)
                .value("sort", sort, GitHubListAlertsForRepoSort::value)
                .value("state", state, GitHubCodeScanningAlertStateQuery::value)
                .value("severity", severity, GitHubCodeScanningAlertSeverity::value)
                .text("assignees", assignees)
                .build();
    }
}
