package io.github.piotr_janczukowicz.github.api.metrics;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubContentTrafficTest {

    @Test
    void constructor_shouldRefuseNull_whenPathIsNull() {
        final GitHubContentTrafficBuilder builder = GitHubContentTrafficBuilder.builder(
                        MetricsCatalogFixtures.contentTraffic())
                .path(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("path");
    }

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final GitHubContentTrafficBuilder builder = GitHubContentTrafficBuilder.builder(
                        MetricsCatalogFixtures.contentTraffic())
                .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }
}
