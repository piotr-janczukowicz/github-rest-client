package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListPreReceiveHooksForRepoFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListPreReceiveHooksForRepoFilter filter = GitHubListPreReceiveHooksForRepoFilterBuilder.builder()
                .direction(GitHubDirection.ASC)
                .sort(GitHubListPreReceiveHooksForRepoSort.CREATED)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("direction", "asc"), Map.entry("sort", "created"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListPreReceiveHooksForRepoFilter filter = GitHubListPreReceiveHooksForRepoFilterBuilder.builder()
                .direction(GitHubDirection.ASC)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("direction", "asc"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListPreReceiveHooksForRepoFilter filter = GitHubListPreReceiveHooksForRepoFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
