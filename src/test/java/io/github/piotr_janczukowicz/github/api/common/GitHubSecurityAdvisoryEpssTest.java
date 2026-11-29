package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSecurityAdvisoryEpssTest {

    @Test
    void constructor_shouldRefuse_whenPercentageIsBelowTheMinimum() {
        final GitHubSecurityAdvisoryEpssBuilder builder = GitHubSecurityAdvisoryEpssBuilder.builder(
                        CommonCatalogFixtures.securityAdvisoryEpss())
                .percentage(-0.5);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPercentageIsTheMinimum() {
        final GitHubSecurityAdvisoryEpssBuilder builder = GitHubSecurityAdvisoryEpssBuilder.builder(
                        CommonCatalogFixtures.securityAdvisoryEpss())
                .percentage(0.0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPercentageIsAboveTheMaximum() {
        final GitHubSecurityAdvisoryEpssBuilder builder = GitHubSecurityAdvisoryEpssBuilder.builder(
                        CommonCatalogFixtures.securityAdvisoryEpss())
                .percentage(100.5);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPercentageIsTheMaximum() {
        final GitHubSecurityAdvisoryEpssBuilder builder = GitHubSecurityAdvisoryEpssBuilder.builder(
                        CommonCatalogFixtures.securityAdvisoryEpss())
                .percentage(100.0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPercentileIsBelowTheMinimum() {
        final GitHubSecurityAdvisoryEpssBuilder builder = GitHubSecurityAdvisoryEpssBuilder.builder(
                        CommonCatalogFixtures.securityAdvisoryEpss())
                .percentile(-0.5);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPercentileIsTheMinimum() {
        final GitHubSecurityAdvisoryEpssBuilder builder = GitHubSecurityAdvisoryEpssBuilder.builder(
                        CommonCatalogFixtures.securityAdvisoryEpss())
                .percentile(0.0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPercentileIsAboveTheMaximum() {
        final GitHubSecurityAdvisoryEpssBuilder builder = GitHubSecurityAdvisoryEpssBuilder.builder(
                        CommonCatalogFixtures.securityAdvisoryEpss())
                .percentile(100.5);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPercentileIsTheMaximum() {
        final GitHubSecurityAdvisoryEpssBuilder builder = GitHubSecurityAdvisoryEpssBuilder.builder(
                        CommonCatalogFixtures.securityAdvisoryEpss())
                .percentile(100.0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
