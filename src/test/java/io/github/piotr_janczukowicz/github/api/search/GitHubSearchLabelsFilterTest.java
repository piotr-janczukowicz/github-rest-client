package io.github.piotr_janczukowicz.github.api.search;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSearchLabelsFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenQIsNull() {
        final GitHubSearchLabelsFilterBuilder builder = GitHubSearchLabelsFilterBuilder.builder(
                        GitHubSearchLabelsFilterBuilder.builder()
                                .repositoryId(3_000_000_000L)
                                .q("q")
                                .sort(GitHubLabelSearchSort.CREATED)
                                .order(GitHubSearchOrder.DESC)
                                .build())
                .q(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("q");
    }

    @Test
    void constructor_shouldRefuseBlank_whenQIsBlank() {
        final GitHubSearchLabelsFilterBuilder builder = GitHubSearchLabelsFilterBuilder.builder(
                        GitHubSearchLabelsFilterBuilder.builder()
                                .repositoryId(3_000_000_000L)
                                .q("q")
                                .sort(GitHubLabelSearchSort.CREATED)
                                .order(GitHubSearchOrder.DESC)
                                .build())
                .q(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("q");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubSearchLabelsFilter filter = GitHubSearchLabelsFilterBuilder.builder()
                .repositoryId(3_000_000_000L)
                .q("q")
                .sort(GitHubLabelSearchSort.CREATED)
                .order(GitHubSearchOrder.DESC)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("repository_id", "3000000000"),
                        Map.entry("q", "q"),
                        Map.entry("sort", "created"),
                        Map.entry("order", "desc"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitHubSearchLabelsFilter filter = GitHubSearchLabelsFilter.of(3_000_000_000L, "q");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("repository_id", "3000000000"), Map.entry("q", "q"));
    }
}
