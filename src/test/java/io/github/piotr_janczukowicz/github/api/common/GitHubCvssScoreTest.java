package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCvssScoreTest {

    @Test
    void constructor_shouldRefuse_whenScoreIsBelowTheMinimum() {
        final GitHubCvssScoreBuilder builder = GitHubCvssScoreBuilder.builder(CommonCatalogFixtures.cvssScore())
                .score(-0.5);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenScoreIsTheMinimum() {
        final GitHubCvssScoreBuilder builder = GitHubCvssScoreBuilder.builder(CommonCatalogFixtures.cvssScore())
                .score(0.0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenScoreIsAboveTheMaximum() {
        final GitHubCvssScoreBuilder builder = GitHubCvssScoreBuilder.builder(CommonCatalogFixtures.cvssScore())
                .score(10.5);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenScoreIsTheMaximum() {
        final GitHubCvssScoreBuilder builder = GitHubCvssScoreBuilder.builder(CommonCatalogFixtures.cvssScore())
                .score(10.0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
