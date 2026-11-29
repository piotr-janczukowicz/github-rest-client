package io.github.piotr_janczukowicz.github.api.metrics;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubViewTrafficTest {

    @Test
    void constructor_shouldRefuseNull_whenViewsIsNull() {
        final GitHubViewTrafficBuilder builder = GitHubViewTrafficBuilder.builder(MetricsCatalogFixtures.viewTraffic())
                .views(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("views");
    }
}
