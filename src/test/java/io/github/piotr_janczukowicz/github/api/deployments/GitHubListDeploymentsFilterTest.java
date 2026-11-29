package io.github.piotr_janczukowicz.github.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListDeploymentsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListDeploymentsFilter filter = GitHubListDeploymentsFilterBuilder.builder()
                .sha("sha")
                .ref("ref")
                .task("task")
                .environment("environment")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("sha", "sha"),
                        Map.entry("ref", "ref"),
                        Map.entry("task", "task"),
                        Map.entry("environment", "environment"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListDeploymentsFilter filter =
                GitHubListDeploymentsFilterBuilder.builder().sha("sha").build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("sha", "sha"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListDeploymentsFilter filter = GitHubListDeploymentsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
