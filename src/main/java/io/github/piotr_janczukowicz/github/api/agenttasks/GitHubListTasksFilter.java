package io.github.piotr_janczukowicz.github.api.agenttasks;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubListTasksFilter(
        @Nullable GitHubListTasksSort sort,
        @Nullable GitHubListTasksDirection direction,
        @Nullable String state,
        @Nullable Boolean isArchived,
        @Nullable Instant since) {
    public static GitHubListTasksFilter empty() {
        return GitHubListTasksFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("sort", sort, GitHubListTasksSort::value)
                .value("direction", direction, GitHubListTasksDirection::value)
                .text("state", state)
                .value("is_archived", isArchived)
                .value("since", since)
                .build();
    }
}
