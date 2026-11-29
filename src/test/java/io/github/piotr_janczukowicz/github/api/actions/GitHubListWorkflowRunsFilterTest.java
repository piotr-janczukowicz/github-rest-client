package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListWorkflowRunsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListWorkflowRunsFilter filter = GitHubListWorkflowRunsFilterBuilder.builder()
                .actor("actor")
                .branch("branch")
                .event("event")
                .status(GitHubWorkflowRunStatus.COMPLETED)
                .created(Instant.parse("2026-01-01T00:00:00Z"))
                .excludePullRequests(true)
                .checkSuiteId(3_000_000_000L)
                .headSha("head_sha")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("actor", "actor"),
                        Map.entry("branch", "branch"),
                        Map.entry("event", "event"),
                        Map.entry("status", "completed"),
                        Map.entry("created", "2026-01-01T00:00:00Z"),
                        Map.entry("exclude_pull_requests", "true"),
                        Map.entry("check_suite_id", "3000000000"),
                        Map.entry("head_sha", "head_sha"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListWorkflowRunsFilter filter =
                GitHubListWorkflowRunsFilterBuilder.builder().actor("actor").build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("actor", "actor"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListWorkflowRunsFilter filter = GitHubListWorkflowRunsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
