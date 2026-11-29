package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListPullRequestsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListPullRequestsFilter filter = GitHubListPullRequestsFilterBuilder.builder()
                .state(GitHubListPullRequestsState.OPEN)
                .head("head")
                .base("base")
                .sort(GitHubListPullRequestsSort.CREATED)
                .direction(GitHubListPullRequestsDirection.ASC)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("state", "open"),
                        Map.entry("head", "head"),
                        Map.entry("base", "base"),
                        Map.entry("sort", "created"),
                        Map.entry("direction", "asc"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListPullRequestsFilter filter = GitHubListPullRequestsFilterBuilder.builder()
                .state(GitHubListPullRequestsState.OPEN)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("state", "open"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListPullRequestsFilter filter = GitHubListPullRequestsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
