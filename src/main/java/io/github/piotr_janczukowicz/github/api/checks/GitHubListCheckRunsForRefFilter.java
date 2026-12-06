package io.github.piotr_janczukowicz.github.api.checks;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubListCheckRunsForRefFilter(
        @Nullable String checkName,
        @Nullable GitHubCheckRunQueryStatus status,
        @Nullable GitHubCheckRunFilterMode filter,
        @Nullable Long appId) {
    public static GitHubListCheckRunsForRefFilter empty() {
        return GitHubListCheckRunsForRefFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("check_name", checkName)
                .value("status", status, GitHubCheckRunQueryStatus::value)
                .value("filter", filter, GitHubCheckRunFilterMode::value)
                .value("app_id", appId)
                .build();
    }
}
