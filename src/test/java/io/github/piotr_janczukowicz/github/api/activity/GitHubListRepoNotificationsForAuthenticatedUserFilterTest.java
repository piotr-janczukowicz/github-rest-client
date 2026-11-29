package io.github.piotr_janczukowicz.github.api.activity;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListRepoNotificationsForAuthenticatedUserFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListRepoNotificationsForAuthenticatedUserFilter filter =
                GitHubListRepoNotificationsForAuthenticatedUserFilterBuilder.builder()
                        .all(true)
                        .isDone(true)
                        .participating(true)
                        .since(Instant.parse("2026-01-01T00:00:00Z"))
                        .before(Instant.parse("2026-01-01T00:00:00Z"))
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("all", "true"),
                        Map.entry("is_done", "true"),
                        Map.entry("participating", "true"),
                        Map.entry("since", "2026-01-01T00:00:00Z"),
                        Map.entry("before", "2026-01-01T00:00:00Z"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListRepoNotificationsForAuthenticatedUserFilter filter =
                GitHubListRepoNotificationsForAuthenticatedUserFilterBuilder.builder()
                        .all(true)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("all", "true"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListRepoNotificationsForAuthenticatedUserFilter filter =
                GitHubListRepoNotificationsForAuthenticatedUserFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
