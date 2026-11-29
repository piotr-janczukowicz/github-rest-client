package io.github.piotr_janczukowicz.github.api.search;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSearchIssuesFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenQIsNull() {
        final GitHubSearchIssuesFilterBuilder builder = GitHubSearchIssuesFilterBuilder.builder(
                        GitHubSearchIssuesFilterBuilder.builder()
                                .q("q")
                                .sort(GitHubIssueSearchSort.COMMENTS)
                                .order(GitHubSearchOrder.DESC)
                                .advancedSearch("advanced_search")
                                .searchType(GitHubIssueSearchQueryType.SEMANTIC)
                                .build())
                .q(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("q");
    }

    @Test
    void constructor_shouldRefuseBlank_whenQIsBlank() {
        final GitHubSearchIssuesFilterBuilder builder = GitHubSearchIssuesFilterBuilder.builder(
                        GitHubSearchIssuesFilterBuilder.builder()
                                .q("q")
                                .sort(GitHubIssueSearchSort.COMMENTS)
                                .order(GitHubSearchOrder.DESC)
                                .advancedSearch("advanced_search")
                                .searchType(GitHubIssueSearchQueryType.SEMANTIC)
                                .build())
                .q(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("q");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubSearchIssuesFilter filter = GitHubSearchIssuesFilterBuilder.builder()
                .q("q")
                .sort(GitHubIssueSearchSort.COMMENTS)
                .order(GitHubSearchOrder.DESC)
                .advancedSearch("advanced_search")
                .searchType(GitHubIssueSearchQueryType.SEMANTIC)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("q", "q"),
                        Map.entry("sort", "comments"),
                        Map.entry("order", "desc"),
                        Map.entry("advanced_search", "advanced_search"),
                        Map.entry("search_type", "semantic"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitHubSearchIssuesFilter filter = GitHubSearchIssuesFilter.of("q");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("q", "q"));
    }
}
