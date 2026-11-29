package io.github.piotr_janczukowicz.github.api.search;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSearchCodeFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenQIsNull() {
        final GitHubSearchCodeFilterBuilder builder = GitHubSearchCodeFilterBuilder.builder(
                        GitHubSearchCodeFilterBuilder.builder()
                                .q("q")
                                .sort(GitHubCodeSearchSort.INDEXED)
                                .order(GitHubSearchOrder.DESC)
                                .build())
                .q(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("q");
    }

    @Test
    void constructor_shouldRefuseBlank_whenQIsBlank() {
        final GitHubSearchCodeFilterBuilder builder = GitHubSearchCodeFilterBuilder.builder(
                        GitHubSearchCodeFilterBuilder.builder()
                                .q("q")
                                .sort(GitHubCodeSearchSort.INDEXED)
                                .order(GitHubSearchOrder.DESC)
                                .build())
                .q(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("q");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubSearchCodeFilter filter = GitHubSearchCodeFilterBuilder.builder()
                .q("q")
                .sort(GitHubCodeSearchSort.INDEXED)
                .order(GitHubSearchOrder.DESC)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(Map.entry("q", "q"), Map.entry("sort", "indexed"), Map.entry("order", "desc"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitHubSearchCodeFilter filter = GitHubSearchCodeFilter.of("q");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("q", "q"));
    }
}
