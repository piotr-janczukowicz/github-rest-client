package io.github.piotr_janczukowicz.github.api.checks;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListForRefFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListForRefFilter filter = GitHubListForRefFilterBuilder.builder()
                .checkName("check_name")
                .status(GitHubCheckRunQueryStatus.QUEUED)
                .filter(GitHubCheckRunFilterMode.LATEST)
                .appId(3_000_000_000L)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("check_name", "check_name"),
                        Map.entry("status", "queued"),
                        Map.entry("filter", "latest"),
                        Map.entry("app_id", "3000000000"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListForRefFilter filter =
                GitHubListForRefFilterBuilder.builder().checkName("check_name").build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("check_name", "check_name"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListForRefFilter filter = GitHubListForRefFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
