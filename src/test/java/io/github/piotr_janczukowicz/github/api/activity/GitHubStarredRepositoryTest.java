package io.github.piotr_janczukowicz.github.api.activity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubStarredRepositoryTest {

    @Test
    void constructor_shouldRefuseNull_whenStarredAtIsNull() {
        final GitHubStarredRepositoryBuilder builder = GitHubStarredRepositoryBuilder.builder(
                        ActivityCatalogFixtures.starredRepository())
                .starredAt(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("starredAt");
    }

    @Test
    void constructor_shouldRefuseNull_whenRepoIsNull() {
        final GitHubStarredRepositoryBuilder builder = GitHubStarredRepositoryBuilder.builder(
                        ActivityCatalogFixtures.starredRepository())
                .repo(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repo");
    }
}
