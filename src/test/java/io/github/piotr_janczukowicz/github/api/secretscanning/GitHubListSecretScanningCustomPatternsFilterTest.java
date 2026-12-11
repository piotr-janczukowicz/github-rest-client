package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListSecretScanningCustomPatternsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListSecretScanningCustomPatternsFilter filter =
                GitHubListSecretScanningCustomPatternsFilterBuilder.builder()
                        .state(GitHubSecretScanningCustomPatternState.PUBLISHED)
                        .pushProtection(GitHubSecretScanningCustomPatternPushProtection.ENABLED)
                        .dryRunStatus(GitHubListSecretScanningCustomPatternsDryRunStatus.PENDING)
                        .sort(GitHubSecretScanningCustomPatternSort.CREATED)
                        .direction(GitHubDirection.ASC)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("state", "published"),
                        Map.entry("push_protection", "enabled"),
                        Map.entry("dry_run_status", "pending"),
                        Map.entry("sort", "created"),
                        Map.entry("direction", "asc"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListSecretScanningCustomPatternsFilter filter =
                GitHubListSecretScanningCustomPatternsFilterBuilder.builder()
                        .state(GitHubSecretScanningCustomPatternState.PUBLISHED)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("state", "published"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListSecretScanningCustomPatternsFilter filter =
                GitHubListSecretScanningCustomPatternsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
