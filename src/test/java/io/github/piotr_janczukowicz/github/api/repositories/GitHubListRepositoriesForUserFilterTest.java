package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListRepositoriesForUserFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListRepositoriesForUserFilter filter = GitHubListRepositoriesForUserFilterBuilder.builder()
                .type(GitHubUserReposListType.ALL)
                .sort(GitHubReposSort.CREATED)
                .direction(GitHubReposSortDirection.ASC)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(Map.entry("type", "all"), Map.entry("sort", "created"), Map.entry("direction", "asc"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListRepositoriesForUserFilter filter = GitHubListRepositoriesForUserFilterBuilder.builder()
                .type(GitHubUserReposListType.ALL)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("type", "all"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListRepositoriesForUserFilter filter = GitHubListRepositoriesForUserFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
