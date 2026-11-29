package io.github.piotr_janczukowicz.github.api.pages;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPageBuildStatusTest {

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitHubPageBuildStatusBuilder builder = GitHubPageBuildStatusBuilder.builder(
                        PagesCatalogFixtures.pageBuildStatus())
                .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }

    @Test
    void constructor_shouldRefuseNull_whenStatusIsNull() {
        final GitHubPageBuildStatusBuilder builder = GitHubPageBuildStatusBuilder.builder(
                        PagesCatalogFixtures.pageBuildStatus())
                .status(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("status");
    }
}
