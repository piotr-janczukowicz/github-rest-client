package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSnapshotJobTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitHubSnapshotJobBuilder builder = GitHubSnapshotJobBuilder.builder(
                        DependencyGraphCatalogFixtures.snapshotJob())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenCorrelatorIsNull() {
        final GitHubSnapshotJobBuilder builder = GitHubSnapshotJobBuilder.builder(
                        DependencyGraphCatalogFixtures.snapshotJob())
                .correlator(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("correlator");
    }
}
