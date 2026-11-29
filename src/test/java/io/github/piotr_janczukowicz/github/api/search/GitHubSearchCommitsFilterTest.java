package io.github.piotr_janczukowicz.github.api.search;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSearchCommitsFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenQIsNull() {
        final GitHubSearchCommitsFilterBuilder builder = GitHubSearchCommitsFilterBuilder.builder(
                        GitHubSearchCommitsFilterBuilder.builder()
                                .q("q")
                                .sort(GitHubCommitSearchSort.AUTHOR_DATE)
                                .order(GitHubSearchOrder.DESC)
                                .build())
                .q(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("q");
    }

    @Test
    void constructor_shouldRefuseBlank_whenQIsBlank() {
        final GitHubSearchCommitsFilterBuilder builder = GitHubSearchCommitsFilterBuilder.builder(
                        GitHubSearchCommitsFilterBuilder.builder()
                                .q("q")
                                .sort(GitHubCommitSearchSort.AUTHOR_DATE)
                                .order(GitHubSearchOrder.DESC)
                                .build())
                .q(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("q");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubSearchCommitsFilter filter = GitHubSearchCommitsFilterBuilder.builder()
                .q("q")
                .sort(GitHubCommitSearchSort.AUTHOR_DATE)
                .order(GitHubSearchOrder.DESC)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(Map.entry("q", "q"), Map.entry("sort", "author-date"), Map.entry("order", "desc"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitHubSearchCommitsFilter filter = GitHubSearchCommitsFilter.of("q");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("q", "q"));
    }
}
