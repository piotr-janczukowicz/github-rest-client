package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetAllBudgetsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubGetAllBudgetsFilter filter = GitHubGetAllBudgetsFilterBuilder.builder()
                .scope(GitHubGetAllBudgetsScope.ENTERPRISE)
                .user("user")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("scope", "enterprise"), Map.entry("user", "user"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubGetAllBudgetsFilter filter = GitHubGetAllBudgetsFilterBuilder.builder()
                .scope(GitHubGetAllBudgetsScope.ENTERPRISE)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("scope", "enterprise"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubGetAllBudgetsFilter filter = GitHubGetAllBudgetsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
