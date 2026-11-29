package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListSelfHostedRunnerGroupsForEnterpriseFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListSelfHostedRunnerGroupsForEnterpriseFilter filter =
                GitHubListSelfHostedRunnerGroupsForEnterpriseFilterBuilder.builder()
                        .visibleToOrganization("visible_to_organization")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("visible_to_organization", "visible_to_organization"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListSelfHostedRunnerGroupsForEnterpriseFilter filter =
                GitHubListSelfHostedRunnerGroupsForEnterpriseFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
