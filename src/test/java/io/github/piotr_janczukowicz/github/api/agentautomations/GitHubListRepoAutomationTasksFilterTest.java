package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListRepoAutomationTasksFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListRepoAutomationTasksFilter filter = GitHubListRepoAutomationTasksFilterBuilder.builder()
                .sort(GitHubListRepoAutomationTasksSort.UPDATED_AT)
                .direction(GitHubListRepoAutomationTasksDirection.ASC)
                .state("state")
                .isArchived(true)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("sort", "updated_at"),
                        Map.entry("direction", "asc"),
                        Map.entry("state", "state"),
                        Map.entry("is_archived", "true"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListRepoAutomationTasksFilter filter = GitHubListRepoAutomationTasksFilterBuilder.builder()
                .sort(GitHubListRepoAutomationTasksSort.UPDATED_AT)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("sort", "updated_at"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListRepoAutomationTasksFilter filter = GitHubListRepoAutomationTasksFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
