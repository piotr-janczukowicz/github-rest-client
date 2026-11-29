package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteTimePeriod;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListRepoDismissalRequestsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListRepoDismissalRequestsFilter filter = GitHubListRepoDismissalRequestsFilterBuilder.builder()
                .reviewer("reviewer")
                .requester("requester")
                .timePeriod(GitHubRuleSuiteTimePeriod.HOUR)
                .requestStatus(GitHubListRepoDismissalRequestsRequestStatus.COMPLETED)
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
        final GitHubListRepoDismissalRequestsFilter filter = GitHubListRepoDismissalRequestsFilterBuilder.builder()
                .reviewer("reviewer")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("reviewer", "reviewer"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListRepoDismissalRequestsFilter filter = GitHubListRepoDismissalRequestsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
