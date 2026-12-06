package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListIssuesForRepoFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListIssuesForRepoFilter filter = GitHubListIssuesForRepoFilterBuilder.builder()
                .milestone("milestone")
                .state(GitHubListIssuesState.OPEN)
                .assignee("assignee")
                .type("type")
                .creator("creator")
                .mentioned("mentioned")
                .issueFieldValues("issue_field_values")
                .labels("labels")
                .sort(GitHubListIssuesSort.CREATED)
                .direction(GitHubDirection.ASC)
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("milestone", "milestone"),
                        Map.entry("state", "open"),
                        Map.entry("assignee", "assignee"),
                        Map.entry("type", "type"),
                        Map.entry("creator", "creator"),
                        Map.entry("mentioned", "mentioned"),
                        Map.entry("issue_field_values", "issue_field_values"),
                        Map.entry("labels", "labels"),
                        Map.entry("sort", "created"),
                        Map.entry("direction", "asc"),
                        Map.entry("since", "2026-01-01T00:00:00Z"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListIssuesForRepoFilter filter = GitHubListIssuesForRepoFilterBuilder.builder()
                .milestone("milestone")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("milestone", "milestone"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListIssuesForRepoFilter filter = GitHubListIssuesForRepoFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
