package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListActivitiesFilter(
        @Nullable GitHubDirection direction,
        @Nullable String ref,
        @Nullable String actor,
        @Nullable GitHubRepositoryActivityTimePeriod timePeriod,
        @Nullable GitHubRepositoryActivityType activityType) {
    public static GitHubListActivitiesFilter empty() {
        return GitHubListActivitiesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("direction", direction, GitHubDirection::value)
                .text("ref", ref)
                .text("actor", actor)
                .value("time_period", timePeriod, GitHubRepositoryActivityTimePeriod::value)
                .value("activity_type", activityType, GitHubRepositoryActivityType::value)
                .build();
    }
}
