package io.github.piotr_janczukowicz.github.api.gists;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListPublicFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListPublicFilter filter = GitHubListPublicFilterBuilder.builder()
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("since", "2026-01-01T00:00:00Z"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListPublicFilter filter = GitHubListPublicFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
