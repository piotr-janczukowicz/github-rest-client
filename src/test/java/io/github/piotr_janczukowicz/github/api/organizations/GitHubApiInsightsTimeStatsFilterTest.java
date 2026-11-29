package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubApiInsightsTimeStatsFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenMinTimestampIsNull() {
        final GitHubApiInsightsTimeStatsFilterBuilder builder = GitHubApiInsightsTimeStatsFilterBuilder.builder(
                        GitHubApiInsightsTimeStatsFilterBuilder.builder()
                                .minTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                                .maxTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                                .timestampIncrement("timestamp_increment")
                                .build())
                .minTimestamp(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("minTimestamp");
    }

    @Test
    void constructor_shouldRefuseNull_whenTimestampIncrementIsNull() {
        final GitHubApiInsightsTimeStatsFilterBuilder builder = GitHubApiInsightsTimeStatsFilterBuilder.builder(
                        GitHubApiInsightsTimeStatsFilterBuilder.builder()
                                .minTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                                .maxTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                                .timestampIncrement("timestamp_increment")
                                .build())
                .timestampIncrement(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("timestampIncrement");
    }

    @Test
    void constructor_shouldRefuseBlank_whenTimestampIncrementIsBlank() {
        final GitHubApiInsightsTimeStatsFilterBuilder builder = GitHubApiInsightsTimeStatsFilterBuilder.builder(
                        GitHubApiInsightsTimeStatsFilterBuilder.builder()
                                .minTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                                .maxTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                                .timestampIncrement("timestamp_increment")
                                .build())
                .timestampIncrement(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("timestampIncrement");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubApiInsightsTimeStatsFilter filter = GitHubApiInsightsTimeStatsFilterBuilder.builder()
                .minTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                .maxTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                .timestampIncrement("timestamp_increment")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("min_timestamp", "2026-01-01T00:00:00Z"),
                        Map.entry("max_timestamp", "2026-01-01T00:00:00Z"),
                        Map.entry("timestamp_increment", "timestamp_increment"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitHubApiInsightsTimeStatsFilter filter =
                GitHubApiInsightsTimeStatsFilter.of(Instant.parse("2026-01-01T00:00:00Z"), "timestamp_increment");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("min_timestamp", "2026-01-01T00:00:00Z"),
                        Map.entry("timestamp_increment", "timestamp_increment"));
    }
}
