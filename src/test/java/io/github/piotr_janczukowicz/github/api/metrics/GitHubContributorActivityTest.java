package io.github.piotr_janczukowicz.github.api.metrics;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubContributorActivityTest {

    @Test
    void constructor_shouldRefuseNull_whenWeeksIsNull() {
        final GitHubContributorActivityBuilder builder = GitHubContributorActivityBuilder.builder(
                        MetricsCatalogFixtures.contributorActivity())
                .weeks(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("weeks");
    }
}
