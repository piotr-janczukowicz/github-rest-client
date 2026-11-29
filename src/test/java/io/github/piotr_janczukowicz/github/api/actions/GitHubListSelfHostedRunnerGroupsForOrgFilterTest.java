package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListSelfHostedRunnerGroupsForOrgFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListSelfHostedRunnerGroupsForOrgFilter filter =
                GitHubListSelfHostedRunnerGroupsForOrgFilterBuilder.builder()
                        .visibleToRepository("visible_to_repository")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("visible_to_repository", "visible_to_repository"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListSelfHostedRunnerGroupsForOrgFilter filter =
                GitHubListSelfHostedRunnerGroupsForOrgFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
