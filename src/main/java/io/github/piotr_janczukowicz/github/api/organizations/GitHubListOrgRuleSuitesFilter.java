package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteEvaluateStatus;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteListResult;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteTimePeriod;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListOrgRuleSuitesFilter(
        @Nullable String ref,
        @Nullable String repositoryName,
        @Nullable GitHubRuleSuiteTimePeriod timePeriod,
        @Nullable String actorName,
        @Nullable GitHubRuleSuiteListResult ruleSuiteResult,
        @Nullable GitHubRuleSuiteEvaluateStatus evaluateStatus) {
    public static GitHubListOrgRuleSuitesFilter empty() {
        return GitHubListOrgRuleSuitesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("ref", ref)
                .text("repository_name", repositoryName)
                .value("time_period", timePeriod, GitHubRuleSuiteTimePeriod::value)
                .text("actor_name", actorName)
                .value("rule_suite_result", ruleSuiteResult, GitHubRuleSuiteListResult::value)
                .value("evaluate_status", evaluateStatus, GitHubRuleSuiteEvaluateStatus::value)
                .build();
    }
}
