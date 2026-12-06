package io.github.piotr_janczukowicz.github.api.dependabot;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubListDependabotAlertsForRepoFilter(
        @Nullable String classification,
        @Nullable String state,
        @Nullable String severity,
        @Nullable String ecosystem,
        @JsonProperty("package") @Nullable String packageValue,
        @Nullable String manifest,
        @Nullable String epssPercentage,

        @Nullable List<String> has,
        @Nullable String assignee,
        @Nullable GitHubDependabotAlertScope scope,
        @Nullable String relationship,
        @Nullable GitHubDependabotAlertSort sort,
        @Nullable GitHubDirection direction) {
    public GitHubListDependabotAlertsForRepoFilter {
        has = ListUtils.copy(has);
    }

    public static GitHubListDependabotAlertsForRepoFilter empty() {
        return GitHubListDependabotAlertsForRepoFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("classification", classification)
                .text("state", state)
                .text("severity", severity)
                .text("ecosystem", ecosystem)
                .text("package", packageValue)
                .text("manifest", manifest)
                .text("epss_percentage", epssPercentage)
                .list("has", has)
                .text("assignee", assignee)
                .value("scope", scope, GitHubDependabotAlertScope::value)
                .text("relationship", relationship)
                .value("sort", sort, GitHubDependabotAlertSort::value)
                .value("direction", direction, GitHubDirection::value)
                .build();
    }
}
