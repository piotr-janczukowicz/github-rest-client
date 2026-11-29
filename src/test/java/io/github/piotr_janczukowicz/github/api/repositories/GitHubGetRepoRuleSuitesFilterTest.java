package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteEvaluateStatus;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteListResult;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteTimePeriod;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetRepoRuleSuitesFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubGetRepoRuleSuitesFilter filter = GitHubGetRepoRuleSuitesFilterBuilder.builder()
                .ref("ref")
                .timePeriod(GitHubRuleSuiteTimePeriod.HOUR)
                .actorName("actor_name")
                .ruleSuiteResult(GitHubRuleSuiteListResult.PASS)
                .evaluateStatus(GitHubRuleSuiteEvaluateStatus.ALL)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("ref", "ref"),
                        Map.entry("time_period", "hour"),
                        Map.entry("actor_name", "actor_name"),
                        Map.entry("rule_suite_result", "pass"),
                        Map.entry("evaluate_status", "all"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubGetRepoRuleSuitesFilter filter =
                GitHubGetRepoRuleSuitesFilterBuilder.builder().ref("ref").build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("ref", "ref"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubGetRepoRuleSuitesFilter filter = GitHubGetRepoRuleSuitesFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
