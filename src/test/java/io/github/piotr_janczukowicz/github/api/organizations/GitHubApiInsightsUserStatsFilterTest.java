package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubApiInsightsUserStatsFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenMinTimestampIsNull() {
        final GitHubApiInsightsUserStatsFilterBuilder builder = GitHubApiInsightsUserStatsFilterBuilder.builder(
                        GitHubApiInsightsUserStatsFilterBuilder.builder()
                                .minTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                                .maxTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                                .direction(GitHubDirection.ASC)
                                .sort(List.of(GitHubApiInsightsSort.LAST_RATE_LIMITED_TIMESTAMP))
                                .actorNameSubstring("actor_name_substring")
                                .build())
                .minTimestamp(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("minTimestamp");
    }

    @Test
    void constructor_shouldCopySort_whenSourceChanges() {
        final List<GitHubApiInsightsSort> source =
                new ArrayList<>(List.of(GitHubApiInsightsSort.LAST_RATE_LIMITED_TIMESTAMP));
        final GitHubApiInsightsUserStatsFilter value = GitHubApiInsightsUserStatsFilterBuilder.builder(
                        GitHubApiInsightsUserStatsFilterBuilder.builder()
                                .minTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                                .maxTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                                .direction(GitHubDirection.ASC)
                                .sort(List.of(GitHubApiInsightsSort.LAST_RATE_LIMITED_TIMESTAMP))
                                .actorNameSubstring("actor_name_substring")
                                .build())
                .sort(source)
                .build();

        source.clear();

        assertThat(value.sort()).isEqualTo(List.of(GitHubApiInsightsSort.LAST_RATE_LIMITED_TIMESTAMP));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubApiInsightsUserStatsFilter filter = GitHubApiInsightsUserStatsFilterBuilder.builder()
                .minTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                .maxTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                .direction(GitHubDirection.ASC)
                .sort(List.of(GitHubApiInsightsSort.LAST_RATE_LIMITED_TIMESTAMP))
                .actorNameSubstring("actor_name_substring")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("min_timestamp", "2026-01-01T00:00:00Z"),
                        Map.entry("max_timestamp", "2026-01-01T00:00:00Z"),
                        Map.entry("direction", "asc"),
                        Map.entry("sort", "last_rate_limited_timestamp"),
                        Map.entry("actor_name_substring", "actor_name_substring"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitHubApiInsightsUserStatsFilter filter =
                GitHubApiInsightsUserStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"));

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("min_timestamp", "2026-01-01T00:00:00Z"));
    }
}
