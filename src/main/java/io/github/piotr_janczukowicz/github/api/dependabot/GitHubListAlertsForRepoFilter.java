package io.github.piotr_janczukowicz.github.api.dependabot;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListAlertsForRepoFilter(
        @Nullable String classification,
        @Nullable String state,
        @Nullable String severity,
        @Nullable String ecosystem,
        @JsonProperty("package") @Nullable String packages,
        @Nullable String manifest,
        @Nullable String epssPercentage,
        @Nullable List<String> has,
        @Nullable String assignee,
        @Nullable GitHubDependabotAlertScope scope,
        @Nullable String relationship,
        @Nullable GitHubDependabotAlertSort sort,
        @Nullable GitHubDirection direction) {
    public GitHubListAlertsForRepoFilter {
        has = ListUtils.copy(has);
    }

    public static GitHubListAlertsForRepoFilter empty() {
        return GitHubListAlertsForRepoFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("classification", classification)
                .text("state", state)
                .text("severity", severity)
                .text("ecosystem", ecosystem)
                .text("package", packages)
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
