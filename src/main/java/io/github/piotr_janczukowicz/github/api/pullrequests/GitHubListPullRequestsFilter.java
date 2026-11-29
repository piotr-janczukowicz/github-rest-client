package io.github.piotr_janczukowicz.github.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListPullRequestsFilter(
        @Nullable GitHubListPullRequestsState state,
        @Nullable String head,
        @Nullable String base,
        @Nullable GitHubListPullRequestsSort sort,
        @Nullable GitHubListPullRequestsDirection direction) {
    public static GitHubListPullRequestsFilter empty() {
        return GitHubListPullRequestsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("state", state, GitHubListPullRequestsState::value)
                .text("head", head)
                .text("base", base)
                .value("sort", sort, GitHubListPullRequestsSort::value)
                .value("direction", direction, GitHubListPullRequestsDirection::value)
                .build();
    }
}
