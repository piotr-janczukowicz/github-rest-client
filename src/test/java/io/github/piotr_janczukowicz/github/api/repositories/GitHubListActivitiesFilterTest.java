package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListActivitiesFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListActivitiesFilter filter = GitHubListActivitiesFilterBuilder.builder()
                .direction(GitHubDirection.ASC)
                .ref("ref")
                .actor("actor")
                .timePeriod(GitHubRepositoryActivityTimePeriod.DAY)
                .activityType(GitHubRepositoryActivityType.PUSH)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("direction", "asc"),
                        Map.entry("ref", "ref"),
                        Map.entry("actor", "actor"),
                        Map.entry("time_period", "day"),
                        Map.entry("activity_type", "push"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListActivitiesFilter filter = GitHubListActivitiesFilterBuilder.builder()
                .direction(GitHubDirection.ASC)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("direction", "asc"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListActivitiesFilter filter = GitHubListActivitiesFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
