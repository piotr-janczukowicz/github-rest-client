package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetBudgetUserStatesFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubGetBudgetUserStatesFilter filter = GitHubGetBudgetUserStatesFilterBuilder.builder()
                .sortOrder(GitHubGetBudgetUserStatesSortOrder.DESCENDING)
                .user("user")
                .thresholdLowerBound(1)
                .thresholdUpperBound(1)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("sort_order", "0"),
                        Map.entry("user", "user"),
                        Map.entry("threshold_lower_bound", "1"),
                        Map.entry("threshold_upper_bound", "1"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubGetBudgetUserStatesFilter filter = GitHubGetBudgetUserStatesFilterBuilder.builder()
                .sortOrder(GitHubGetBudgetUserStatesSortOrder.DESCENDING)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("sort_order", "0"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubGetBudgetUserStatesFilter filter = GitHubGetBudgetUserStatesFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
