package io.github.piotr_janczukowicz.github.api.agenttasks;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubListTasksForRepoFilter(
        @Nullable GitHubListTasksForRepoSort sort,
        @Nullable GitHubListTasksForRepoDirection direction,
        @Nullable String state,
        @Nullable Boolean isArchived,
        @Nullable Instant since,
        @Nullable List<Long> creatorId) {
    public GitHubListTasksForRepoFilter {
        creatorId = ListUtils.copy(creatorId);
    }

    public static GitHubListTasksForRepoFilter empty() {
        return GitHubListTasksForRepoFilterBuilder.builder().build();
    }

    public Map<String, List<String>> toQueryValues() {
        return QueryParameters.builder()
                .value("sort", sort, GitHubListTasksForRepoSort::value)
                .value("direction", direction, GitHubListTasksForRepoDirection::value)
                .text("state", state)
                .value("is_archived", isArchived)
                .value("since", since)
                .repeated("creator_id", creatorId)
                .buildValues();
    }
}
