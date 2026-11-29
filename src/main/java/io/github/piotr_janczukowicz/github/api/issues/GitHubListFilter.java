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
public record GitHubListFilter(
        @Nullable GitHubListIssuesFilterKind filter,
        @Nullable GitHubListIssuesState state,
        @Nullable String labels,
        @Nullable GitHubListIssuesSort sort,
        @Nullable GitHubDirection direction,
        @Nullable Instant since,
        @Nullable Boolean collab,
        @Nullable Boolean orgs,
        @Nullable Boolean owned,
        @Nullable Boolean pulls) {
    public static GitHubListFilter empty() {
        return GitHubListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("filter", filter, GitHubListIssuesFilterKind::value)
                .value("state", state, GitHubListIssuesState::value)
                .text("labels", labels)
                .value("sort", sort, GitHubListIssuesSort::value)
                .value("direction", direction, GitHubDirection::value)
                .value("since", since)
                .value("collab", collab)
                .value("orgs", orgs)
                .value("owned", owned)
                .value("pulls", pulls)
                .build();
    }
}
