package io.github.piotr_janczukowicz.github.api.commits;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListCommitsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListCommitsFilter filter = GitHubListCommitsFilterBuilder.builder()
                .sha("sha")
                .path("path")
                .author("author")
                .committer("committer")
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .until(Instant.parse("2026-01-01T00:00:00Z"))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("sha", "sha"),
                        Map.entry("path", "path"),
                        Map.entry("author", "author"),
                        Map.entry("committer", "committer"),
                        Map.entry("since", "2026-01-01T00:00:00Z"),
                        Map.entry("until", "2026-01-01T00:00:00Z"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListCommitsFilter filter =
                GitHubListCommitsFilterBuilder.builder().sha("sha").build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("sha", "sha"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListCommitsFilter filter = GitHubListCommitsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
