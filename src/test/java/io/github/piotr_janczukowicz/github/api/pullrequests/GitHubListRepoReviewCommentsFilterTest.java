package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListRepoReviewCommentsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListRepoReviewCommentsFilter filter = GitHubListRepoReviewCommentsFilterBuilder.builder()
                .sort(GitHubListRepoReviewCommentsSort.CREATED)
                .direction(GitHubListPullRequestsDirection.ASC)
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("sort", "created"),
                        Map.entry("direction", "asc"),
                        Map.entry("since", "2026-01-01T00:00:00Z"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListRepoReviewCommentsFilter filter = GitHubListRepoReviewCommentsFilterBuilder.builder()
                .sort(GitHubListRepoReviewCommentsSort.CREATED)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("sort", "created"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListRepoReviewCommentsFilter filter = GitHubListRepoReviewCommentsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
