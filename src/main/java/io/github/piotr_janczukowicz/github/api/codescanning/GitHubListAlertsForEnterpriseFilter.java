package io.github.piotr_janczukowicz.github.api.codescanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubListAlertsForEnterpriseFilter(
        @Nullable String toolName,
        @Nullable String toolGuid,
        @Nullable GitHubDirection direction,
        @Nullable GitHubCodeScanningAlertStateQuery state,
        @Nullable GitHubListAlertsForEnterpriseSort sort,
        @Nullable String assignees) {
    public static GitHubListAlertsForEnterpriseFilter empty() {
        return GitHubListAlertsForEnterpriseFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("tool_name", toolName)
                .text("tool_guid", toolGuid)
                .value("direction", direction, GitHubDirection::value)
                .value("state", state, GitHubCodeScanningAlertStateQuery::value)
                .value("sort", sort, GitHubListAlertsForEnterpriseSort::value)
                .text("assignees", assignees)
                .build();
    }
}
