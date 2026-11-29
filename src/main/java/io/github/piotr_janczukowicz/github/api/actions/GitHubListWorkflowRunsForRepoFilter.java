package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListWorkflowRunsForRepoFilter(
        @Nullable String actor,
        @Nullable String branch,
        @Nullable String event,
        @Nullable GitHubWorkflowRunStatus status,
        @Nullable Instant created,
        @Nullable Boolean excludePullRequests,
        @Nullable Long checkSuiteId,
        @Nullable String headSha) {
    public static GitHubListWorkflowRunsForRepoFilter empty() {
        return GitHubListWorkflowRunsForRepoFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("actor", actor)
                .text("branch", branch)
                .text("event", event)
                .value("status", status, GitHubWorkflowRunStatus::value)
                .value("created", created)
                .value("exclude_pull_requests", excludePullRequests)
                .value("check_suite_id", checkSuiteId)
                .text("head_sha", headSha)
                .build();
    }
}
