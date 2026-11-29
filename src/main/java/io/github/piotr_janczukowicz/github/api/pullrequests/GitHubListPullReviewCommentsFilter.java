package io.github.piotr_janczukowicz.github.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListPullReviewCommentsFilter(
        @Nullable GitHubListPullReviewCommentsSort sort,
        @Nullable GitHubListPullRequestsDirection direction,
        @Nullable Instant since) {
    public static GitHubListPullReviewCommentsFilter empty() {
        return GitHubListPullReviewCommentsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("sort", sort, GitHubListPullReviewCommentsSort::value)
                .value("direction", direction, GitHubListPullRequestsDirection::value)
                .value("since", since)
                .build();
    }
}
