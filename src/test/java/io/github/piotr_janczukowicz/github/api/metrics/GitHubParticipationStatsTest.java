package io.github.piotr_janczukowicz.github.api.metrics;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubParticipationStatsTest {

    @Test
    void constructor_shouldRefuseNull_whenAllIsNull() {
        final GitHubParticipationStatsBuilder builder = GitHubParticipationStatsBuilder.builder(
                        MetricsCatalogFixtures.participationStats())
                .all(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("all");
    }

    @Test
    void constructor_shouldRefuseNull_whenOwnerIsNull() {
        final GitHubParticipationStatsBuilder builder = GitHubParticipationStatsBuilder.builder(
                        MetricsCatalogFixtures.participationStats())
                .owner(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("owner");
    }
}
