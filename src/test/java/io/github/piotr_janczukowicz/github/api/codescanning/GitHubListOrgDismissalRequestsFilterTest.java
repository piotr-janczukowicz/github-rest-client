package io.github.piotr_janczukowicz.github.api.codescanning;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.common.GitHubAlertDismissalRequestStatus;
import io.github.piotr_janczukowicz.github.api.common.GitHubAlertDismissalTimePeriod;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListOrgDismissalRequestsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListOrgDismissalRequestsFilter filter = GitHubListOrgDismissalRequestsFilterBuilder.builder()
                .reviewer("reviewer")
                .requester("requester")
                .timePeriod(GitHubAlertDismissalTimePeriod.HOUR)
                .requestStatus(GitHubAlertDismissalRequestStatus.OPEN)
                .repositoryName("repository_name")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("reviewer", "reviewer"),
                        Map.entry("requester", "requester"),
                        Map.entry("time_period", "hour"),
                        Map.entry("request_status", "open"),
                        Map.entry("repository_name", "repository_name"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListOrgDismissalRequestsFilter filter = GitHubListOrgDismissalRequestsFilterBuilder.builder()
                .reviewer("reviewer")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("reviewer", "reviewer"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListOrgDismissalRequestsFilter filter = GitHubListOrgDismissalRequestsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
