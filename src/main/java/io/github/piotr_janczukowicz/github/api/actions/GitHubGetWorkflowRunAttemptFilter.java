package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubGetWorkflowRunAttemptFilter(@Nullable Boolean excludePullRequests) {
    public static GitHubGetWorkflowRunAttemptFilter empty() {
        return GitHubGetWorkflowRunAttemptFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("exclude_pull_requests", excludePullRequests)
                .build();
    }
}
