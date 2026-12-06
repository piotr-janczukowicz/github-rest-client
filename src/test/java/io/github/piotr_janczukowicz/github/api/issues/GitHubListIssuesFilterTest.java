package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListIssuesFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListIssuesFilter filter = GitHubListIssuesFilterBuilder.builder()
                .filter(GitHubListIssuesFilterKind.ASSIGNED)
                .state(GitHubListIssuesState.OPEN)
                .labels("labels")
                .sort(GitHubListIssuesSort.CREATED)
                .direction(GitHubDirection.ASC)
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .collab(true)
                .orgs(true)
                .owned(true)
                .pulls(true)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("filter", "assigned"),
                        Map.entry("state", "open"),
                        Map.entry("labels", "labels"),
                        Map.entry("sort", "created"),
                        Map.entry("direction", "asc"),
                        Map.entry("since", "2026-01-01T00:00:00Z"),
                        Map.entry("collab", "true"),
                        Map.entry("orgs", "true"),
                        Map.entry("owned", "true"),
                        Map.entry("pulls", "true"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListIssuesFilter filter = GitHubListIssuesFilterBuilder.builder()
                .filter(GitHubListIssuesFilterKind.ASSIGNED)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("filter", "assigned"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListIssuesFilter filter = GitHubListIssuesFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
