package io.github.piotr_janczukowicz.github.api.activity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetStargazerCountForRepoResponseTest {

    @Test
    void constructor_shouldRefuse_whenCountIsBelowTheMinimum() {
        final GitHubGetStargazerCountForRepoResponseBuilder builder =
                GitHubGetStargazerCountForRepoResponseBuilder.builder(
                                ActivityCatalogFixtures.getStargazerCountForRepoResponse())
                        .count(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenCountIsTheMinimum() {
        final GitHubGetStargazerCountForRepoResponseBuilder builder =
                GitHubGetStargazerCountForRepoResponseBuilder.builder(
                                ActivityCatalogFixtures.getStargazerCountForRepoResponse())
                        .count(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
