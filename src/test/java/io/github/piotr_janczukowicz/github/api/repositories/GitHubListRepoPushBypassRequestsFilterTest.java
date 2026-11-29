package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteTimePeriod;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListRepoPushBypassRequestsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListRepoPushBypassRequestsFilter filter = GitHubListRepoPushBypassRequestsFilterBuilder.builder()
                .reviewer("reviewer")
                .requester("requester")
                .timePeriod(GitHubRuleSuiteTimePeriod.HOUR)
                .requestStatus(GitHubBypassRequestStatus.COMPLETED)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("reviewer", "reviewer"),
                        Map.entry("requester", "requester"),
                        Map.entry("time_period", "hour"),
                        Map.entry("request_status", "completed"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListRepoPushBypassRequestsFilter filter = GitHubListRepoPushBypassRequestsFilterBuilder.builder()
                .reviewer("reviewer")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("reviewer", "reviewer"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListRepoPushBypassRequestsFilter filter = GitHubListRepoPushBypassRequestsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
