package io.github.piotr_janczukowicz.github.api.agenttasks;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListTasksForRepoFilterTest {

    @Test
    void constructor_shouldCopyCreatorId_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubListTasksForRepoFilter value = GitHubListTasksForRepoFilterBuilder.builder(
                        GitHubListTasksForRepoFilterBuilder.builder()
                                .sort(GitHubListTasksForRepoSort.UPDATED_AT)
                                .direction(GitHubListTasksForRepoDirection.ASC)
                                .state("state")
                                .isArchived(true)
                                .since(Instant.parse("2026-01-01T00:00:00Z"))
                                .creatorId(List.of(3_000_000_000L))
                                .build())
                .creatorId(source)
                .build();

        source.clear();

        assertThat(value.creatorId()).isEqualTo(List.of(1L));
    }

    @Test
    void toQueryValues_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListTasksForRepoFilter filter = GitHubListTasksForRepoFilterBuilder.builder()
                .sort(GitHubListTasksForRepoSort.UPDATED_AT)
                .direction(GitHubListTasksForRepoDirection.ASC)
                .state("state")
                .isArchived(true)
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .creatorId(List.of(3_000_000_000L))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query)
                .containsExactly(
                        Map.entry("sort", List.of("updated_at")),
                        Map.entry("direction", List.of("asc")),
                        Map.entry("state", List.of("state")),
                        Map.entry("is_archived", List.of("true")),
                        Map.entry("since", List.of("2026-01-01T00:00:00Z")),
                        Map.entry("creator_id", List.of("3000000000")));
    }

    @Test
    void toQueryValues_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListTasksForRepoFilter filter = GitHubListTasksForRepoFilterBuilder.builder()
                .sort(GitHubListTasksForRepoSort.UPDATED_AT)
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsExactly(Map.entry("sort", List.of("updated_at")));
    }

    @Test
    void toQueryValues_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListTasksForRepoFilter filter = GitHubListTasksForRepoFilter.empty();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryValues_shouldSendEachValue_whenCreatorIdHasTwo() {
        final GitHubListTasksForRepoFilter filter = GitHubListTasksForRepoFilterBuilder.builder(
                        GitHubListTasksForRepoFilter.empty())
                .creatorId(List.of(1L, 2L))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsEntry("creator_id", List.of("1", "2"));
    }
}
