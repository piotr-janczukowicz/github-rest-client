package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteTimePeriod;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListEnterpriseDismissalRequestsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListEnterpriseDismissalRequestsFilter filter =
                GitHubListEnterpriseDismissalRequestsFilterBuilder.builder()
                        .organizationName("organization_name")
                        .reviewer("reviewer")
                        .requester("requester")
                        .timePeriod(GitHubRuleSuiteTimePeriod.HOUR)
                        .requestStatus(GitHubListEnterpriseDismissalRequestsRequestStatus.COMPLETED)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("organization_name", "organization_name"),
                        Map.entry("reviewer", "reviewer"),
                        Map.entry("requester", "requester"),
                        Map.entry("time_period", "hour"),
                        Map.entry("request_status", "completed"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListEnterpriseDismissalRequestsFilter filter =
                GitHubListEnterpriseDismissalRequestsFilterBuilder.builder()
                        .organizationName("organization_name")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("organization_name", "organization_name"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListEnterpriseDismissalRequestsFilter filter = GitHubListEnterpriseDismissalRequestsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
