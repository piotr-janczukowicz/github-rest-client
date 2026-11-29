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
public record GitHubListCommentsForRepoFilter(
        @Nullable GitHubListCommentsForRepoSort sort,
        @Nullable GitHubDirection direction,
        @Nullable Instant since) {
    public static GitHubListCommentsForRepoFilter empty() {
        return GitHubListCommentsForRepoFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("sort", sort, GitHubListCommentsForRepoSort::value)
                .value("direction", direction, GitHubDirection::value)
                .value("since", since)
                .build();
    }
}
