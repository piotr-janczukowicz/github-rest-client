package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListSelfHostedRunnerGroupsForOrgFilter(
        @Nullable String visibleToRepository) {
    public static GitHubListSelfHostedRunnerGroupsForOrgFilter empty() {
        return GitHubListSelfHostedRunnerGroupsForOrgFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("visible_to_repository", visibleToRepository)
                .build();
    }
}
