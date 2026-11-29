package io.github.piotr_janczukowicz.github.api.metrics;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubReferrerTrafficTest {

    @Test
    void constructor_shouldRefuseNull_whenReferrerIsNull() {
        final GitHubReferrerTrafficBuilder builder = GitHubReferrerTrafficBuilder.builder(
                        MetricsCatalogFixtures.referrerTraffic())
                .referrer(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("referrer");
    }
}
