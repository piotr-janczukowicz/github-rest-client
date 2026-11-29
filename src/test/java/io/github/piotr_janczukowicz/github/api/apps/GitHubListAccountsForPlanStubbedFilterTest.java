package io.github.piotr_janczukowicz.github.api.apps;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListAccountsForPlanStubbedFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListAccountsForPlanStubbedFilter filter = GitHubListAccountsForPlanStubbedFilterBuilder.builder()
                .sort(GitHubSort.CREATED)
                .direction(GitHubListAccountsForPlanDirection.ASC)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("sort", "created"), Map.entry("direction", "asc"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListAccountsForPlanStubbedFilter filter = GitHubListAccountsForPlanStubbedFilterBuilder.builder()
                .sort(GitHubSort.CREATED)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("sort", "created"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListAccountsForPlanStubbedFilter filter = GitHubListAccountsForPlanStubbedFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
