package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetAllBudgetsOrgFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubGetAllBudgetsOrgFilter filter = GitHubGetAllBudgetsOrgFilterBuilder.builder()
                .scope(GitHubGetAllBudgetsOrgScope.ENTERPRISE)
                .user("user")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("scope", "enterprise"), Map.entry("user", "user"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubGetAllBudgetsOrgFilter filter = GitHubGetAllBudgetsOrgFilterBuilder.builder()
                .scope(GitHubGetAllBudgetsOrgScope.ENTERPRISE)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("scope", "enterprise"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubGetAllBudgetsOrgFilter filter = GitHubGetAllBudgetsOrgFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
