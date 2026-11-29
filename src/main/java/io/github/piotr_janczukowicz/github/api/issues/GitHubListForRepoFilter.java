package io.github.piotr_janczukowicz.github.api.issues;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListForRepoFilter(
        @Nullable String milestone,
        @Nullable GitHubListIssuesState state,
        @Nullable String assignee,
        @Nullable String type,
        @Nullable String creator,
        @Nullable String mentioned,
        @Nullable String issueFieldValues,
        @Nullable String labels,
        @Nullable GitHubListIssuesSort sort,
        @Nullable GitHubDirection direction,
        @Nullable Instant since) {
    public static GitHubListForRepoFilter empty() {
        return GitHubListForRepoFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("milestone", milestone)
                .value("state", state, GitHubListIssuesState::value)
                .text("assignee", assignee)
                .text("type", type)
                .text("creator", creator)
                .text("mentioned", mentioned)
                .text("issue_field_values", issueFieldValues)
                .text("labels", labels)
                .value("sort", sort, GitHubListIssuesSort::value)
                .value("direction", direction, GitHubDirection::value)
                .value("since", since)
                .build();
    }
}
