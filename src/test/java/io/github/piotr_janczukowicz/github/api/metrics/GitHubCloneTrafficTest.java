package io.github.piotr_janczukowicz.github.api.metrics;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCloneTrafficTest {

    @Test
    void constructor_shouldRefuseNull_whenClonesIsNull() {
        final GitHubCloneTrafficBuilder builder = GitHubCloneTrafficBuilder.builder(
                        MetricsCatalogFixtures.cloneTraffic())
                .clones(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("clones");
    }
}
