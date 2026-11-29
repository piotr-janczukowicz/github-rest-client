package io.github.piotr_janczukowicz.github.api.issues;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListMilestonesFilter(
        @Nullable GitHubListIssuesState state,
        @Nullable GitHubListMilestonesSort sort,
        @Nullable GitHubDirection direction) {
    public static GitHubListMilestonesFilter empty() {
        return GitHubListMilestonesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("state", state, GitHubListIssuesState::value)
                .value("sort", sort, GitHubListMilestonesSort::value)
                .value("direction", direction, GitHubDirection::value)
                .build();
    }
}
