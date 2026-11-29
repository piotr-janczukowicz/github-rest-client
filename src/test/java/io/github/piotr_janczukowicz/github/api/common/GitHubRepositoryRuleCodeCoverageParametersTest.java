package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRuleCodeCoverageParametersTest {

    @Test
    void constructor_shouldRefuse_whenMaxCoverageDropIsBelowTheMinimum() {
        final GitHubRepositoryRuleCodeCoverageParametersBuilder builder =
                GitHubRepositoryRuleCodeCoverageParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleCodeCoverageParameters())
                        .maxCoverageDrop(-0.5);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMaxCoverageDropIsTheMinimum() {
        final GitHubRepositoryRuleCodeCoverageParametersBuilder builder =
                GitHubRepositoryRuleCodeCoverageParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleCodeCoverageParameters())
                        .maxCoverageDrop(0.0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenMaxCoverageDropIsAboveTheMaximum() {
        final GitHubRepositoryRuleCodeCoverageParametersBuilder builder =
                GitHubRepositoryRuleCodeCoverageParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleCodeCoverageParameters())
                        .maxCoverageDrop(100.5);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMaxCoverageDropIsTheMaximum() {
        final GitHubRepositoryRuleCodeCoverageParametersBuilder builder =
                GitHubRepositoryRuleCodeCoverageParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleCodeCoverageParameters())
                        .maxCoverageDrop(100.0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenMinimumCoverageIsBelowTheMinimum() {
        final GitHubRepositoryRuleCodeCoverageParametersBuilder builder =
                GitHubRepositoryRuleCodeCoverageParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleCodeCoverageParameters())
                        .minimumCoverage(-0.5);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMinimumCoverageIsTheMinimum() {
        final GitHubRepositoryRuleCodeCoverageParametersBuilder builder =
                GitHubRepositoryRuleCodeCoverageParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleCodeCoverageParameters())
                        .minimumCoverage(0.0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenMinimumCoverageIsAboveTheMaximum() {
        final GitHubRepositoryRuleCodeCoverageParametersBuilder builder =
                GitHubRepositoryRuleCodeCoverageParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleCodeCoverageParameters())
                        .minimumCoverage(100.5);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMinimumCoverageIsTheMaximum() {
        final GitHubRepositoryRuleCodeCoverageParametersBuilder builder =
                GitHubRepositoryRuleCodeCoverageParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleCodeCoverageParameters())
                        .minimumCoverage(100.0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
