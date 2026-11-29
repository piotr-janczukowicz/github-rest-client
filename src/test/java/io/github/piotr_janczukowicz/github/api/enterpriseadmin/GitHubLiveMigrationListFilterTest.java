package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubLiveMigrationListFilterTest {

    @Test
    void constructor_shouldRefuse_whenPageSizeIsBelowTheMinimum() {
        final GitHubLiveMigrationListFilterBuilder builder = GitHubLiveMigrationListFilterBuilder.builder(
                        GitHubLiveMigrationListFilterBuilder.builder()
                                .pageSize(1)
                                .status(GitHubLiveMigrationListStatus.CREATED)
                                .build())
                .pageSize(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageSizeIsTheMinimum() {
        final GitHubLiveMigrationListFilterBuilder builder = GitHubLiveMigrationListFilterBuilder.builder(
                        GitHubLiveMigrationListFilterBuilder.builder()
                                .pageSize(1)
                                .status(GitHubLiveMigrationListStatus.CREATED)
                                .build())
                .pageSize(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageSizeIsAboveTheMaximum() {
        final GitHubLiveMigrationListFilterBuilder builder = GitHubLiveMigrationListFilterBuilder.builder(
                        GitHubLiveMigrationListFilterBuilder.builder()
                                .pageSize(1)
                                .status(GitHubLiveMigrationListStatus.CREATED)
                                .build())
                .pageSize(101);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageSizeIsTheMaximum() {
        final GitHubLiveMigrationListFilterBuilder builder = GitHubLiveMigrationListFilterBuilder.builder(
                        GitHubLiveMigrationListFilterBuilder.builder()
                                .pageSize(1)
                                .status(GitHubLiveMigrationListStatus.CREATED)
                                .build())
                .pageSize(100);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubLiveMigrationListFilter filter = GitHubLiveMigrationListFilterBuilder.builder()
                .pageSize(1)
                .status(GitHubLiveMigrationListStatus.CREATED)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("page_size", "1"), Map.entry("status", "created"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubLiveMigrationListFilter filter =
                GitHubLiveMigrationListFilterBuilder.builder().pageSize(1).build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("page_size", "1"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubLiveMigrationListFilter filter = GitHubLiveMigrationListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
