package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetConcurrencyGroupForRepositoryFilterTest {

    @Test
    void constructor_shouldRefuse_whenAheadOfRunIsBelowTheMinimum() {
        final GitHubGetConcurrencyGroupForRepositoryFilterBuilder builder =
                GitHubGetConcurrencyGroupForRepositoryFilterBuilder.builder(
                                GitHubGetConcurrencyGroupForRepositoryFilterBuilder.builder()
                                        .aheadOfRun(1)
                                        .aheadOfJob(1)
                                        .build())
                        .aheadOfRun(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenAheadOfRunIsTheMinimum() {
        final GitHubGetConcurrencyGroupForRepositoryFilterBuilder builder =
                GitHubGetConcurrencyGroupForRepositoryFilterBuilder.builder(
                                GitHubGetConcurrencyGroupForRepositoryFilterBuilder.builder()
                                        .aheadOfRun(1)
                                        .aheadOfJob(1)
                                        .build())
                        .aheadOfRun(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenAheadOfJobIsBelowTheMinimum() {
        final GitHubGetConcurrencyGroupForRepositoryFilterBuilder builder =
                GitHubGetConcurrencyGroupForRepositoryFilterBuilder.builder(
                                GitHubGetConcurrencyGroupForRepositoryFilterBuilder.builder()
                                        .aheadOfRun(1)
                                        .aheadOfJob(1)
                                        .build())
                        .aheadOfJob(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenAheadOfJobIsTheMinimum() {
        final GitHubGetConcurrencyGroupForRepositoryFilterBuilder builder =
                GitHubGetConcurrencyGroupForRepositoryFilterBuilder.builder(
                                GitHubGetConcurrencyGroupForRepositoryFilterBuilder.builder()
                                        .aheadOfRun(1)
                                        .aheadOfJob(1)
                                        .build())
                        .aheadOfJob(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubGetConcurrencyGroupForRepositoryFilter filter =
                GitHubGetConcurrencyGroupForRepositoryFilterBuilder.builder()
                        .aheadOfRun(1)
                        .aheadOfJob(1)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("ahead_of_run", "1"), Map.entry("ahead_of_job", "1"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubGetConcurrencyGroupForRepositoryFilter filter =
                GitHubGetConcurrencyGroupForRepositoryFilterBuilder.builder()
                        .aheadOfRun(1)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("ahead_of_run", "1"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubGetConcurrencyGroupForRepositoryFilter filter =
                GitHubGetConcurrencyGroupForRepositoryFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
