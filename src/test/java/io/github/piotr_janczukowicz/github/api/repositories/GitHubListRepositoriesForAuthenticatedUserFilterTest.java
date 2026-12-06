package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListRepositoriesForAuthenticatedUserFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListRepositoriesForAuthenticatedUserFilter filter =
                GitHubListRepositoriesForAuthenticatedUserFilterBuilder.builder()
                        .visibility(GitHubAuthenticatedUserReposVisibility.ALL)
                        .affiliation("affiliation")
                        .type(GitHubAuthenticatedUserReposType.ALL)
                        .sort(GitHubReposSort.CREATED)
                        .direction(GitHubReposSortDirection.ASC)
                        .since(Instant.parse("2026-01-01T00:00:00Z"))
                        .before(Instant.parse("2026-01-01T00:00:00Z"))
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("visibility", "all"),
                        Map.entry("affiliation", "affiliation"),
                        Map.entry("type", "all"),
                        Map.entry("sort", "created"),
                        Map.entry("direction", "asc"),
                        Map.entry("since", "2026-01-01T00:00:00Z"),
                        Map.entry("before", "2026-01-01T00:00:00Z"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListRepositoriesForAuthenticatedUserFilter filter =
                GitHubListRepositoriesForAuthenticatedUserFilterBuilder.builder()
                        .visibility(GitHubAuthenticatedUserReposVisibility.ALL)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("visibility", "all"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListRepositoriesForAuthenticatedUserFilter filter =
                GitHubListRepositoriesForAuthenticatedUserFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
