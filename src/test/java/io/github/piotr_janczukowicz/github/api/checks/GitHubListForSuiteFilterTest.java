package io.github.piotr_janczukowicz.github.api.checks;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListForSuiteFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListForSuiteFilter filter = GitHubListForSuiteFilterBuilder.builder()
                .checkName("check_name")
                .status(GitHubCheckRunQueryStatus.QUEUED)
                .filter(GitHubCheckRunFilterMode.LATEST)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("check_name", "check_name"),
                        Map.entry("status", "queued"),
                        Map.entry("filter", "latest"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListForSuiteFilter filter = GitHubListForSuiteFilterBuilder.builder()
                .checkName("check_name")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("check_name", "check_name"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListForSuiteFilter filter = GitHubListForSuiteFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
