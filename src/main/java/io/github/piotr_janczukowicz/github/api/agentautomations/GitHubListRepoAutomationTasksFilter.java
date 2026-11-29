package io.github.piotr_janczukowicz.github.api.agentautomations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubListRepoAutomationTasksFilter(
        @Nullable GitHubListRepoAutomationTasksSort sort,
        @Nullable GitHubListRepoAutomationTasksDirection direction,
        @Nullable String state,
        @Nullable Boolean isArchived) {
    public static GitHubListRepoAutomationTasksFilter empty() {
        return GitHubListRepoAutomationTasksFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("sort", sort, GitHubListRepoAutomationTasksSort::value)
                .value("direction", direction, GitHubListRepoAutomationTasksDirection::value)
                .text("state", state)
                .value("is_archived", isArchived)
                .build();
    }
}
