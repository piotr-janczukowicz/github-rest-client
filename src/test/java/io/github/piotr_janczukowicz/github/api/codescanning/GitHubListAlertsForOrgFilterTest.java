package io.github.piotr_janczukowicz.github.api.codescanning;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListAlertsForOrgFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListAlertsForOrgFilter filter = GitHubListAlertsForOrgFilterBuilder.builder()
                .toolName("tool_name")
                .toolGuid("tool_guid")
                .direction(GitHubDirection.ASC)
                .state(GitHubCodeScanningAlertStateQuery.OPEN)
                .sort(GitHubListAlertsForOrgSort.CREATED)
                .severity(GitHubCodeScanningAlertSeverity.CRITICAL)
                .assignees("assignees")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("tool_name", "tool_name"),
                        Map.entry("tool_guid", "tool_guid"),
                        Map.entry("direction", "asc"),
                        Map.entry("state", "open"),
                        Map.entry("sort", "created"),
                        Map.entry("severity", "critical"),
                        Map.entry("assignees", "assignees"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListAlertsForOrgFilter filter = GitHubListAlertsForOrgFilterBuilder.builder()
                .toolName("tool_name")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("tool_name", "tool_name"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListAlertsForOrgFilter filter = GitHubListAlertsForOrgFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
