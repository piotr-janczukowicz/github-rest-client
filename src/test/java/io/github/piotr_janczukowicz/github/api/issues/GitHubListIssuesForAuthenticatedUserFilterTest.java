package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListIssuesForAuthenticatedUserFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListIssuesForAuthenticatedUserFilter filter =
                GitHubListIssuesForAuthenticatedUserFilterBuilder.builder()
                        .filter(GitHubListIssuesFilterKind.ASSIGNED)
                        .state(GitHubListIssuesState.OPEN)
                        .labels("labels")
                        .sort(GitHubListIssuesSort.CREATED)
                        .direction(GitHubDirection.ASC)
                        .since(Instant.parse("2026-01-01T00:00:00Z"))
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("filter", "assigned"),
                        Map.entry("state", "open"),
                        Map.entry("labels", "labels"),
                        Map.entry("sort", "created"),
                        Map.entry("direction", "asc"),
                        Map.entry("since", "2026-01-01T00:00:00Z"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListIssuesForAuthenticatedUserFilter filter =
                GitHubListIssuesForAuthenticatedUserFilterBuilder.builder()
                        .filter(GitHubListIssuesFilterKind.ASSIGNED)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("filter", "assigned"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListIssuesForAuthenticatedUserFilter filter = GitHubListIssuesForAuthenticatedUserFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
