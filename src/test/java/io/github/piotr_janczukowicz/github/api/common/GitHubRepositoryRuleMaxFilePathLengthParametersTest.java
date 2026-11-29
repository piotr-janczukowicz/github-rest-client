package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRuleMaxFilePathLengthParametersTest {

    @Test
    void constructor_shouldRefuse_whenMaxFilePathLengthIsBelowTheMinimum() {
        final GitHubRepositoryRuleMaxFilePathLengthParametersBuilder builder =
                GitHubRepositoryRuleMaxFilePathLengthParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMaxFilePathLengthParameters())
                        .maxFilePathLength(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMaxFilePathLengthIsTheMinimum() {
        final GitHubRepositoryRuleMaxFilePathLengthParametersBuilder builder =
                GitHubRepositoryRuleMaxFilePathLengthParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMaxFilePathLengthParameters())
                        .maxFilePathLength(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenMaxFilePathLengthIsAboveTheMaximum() {
        final GitHubRepositoryRuleMaxFilePathLengthParametersBuilder builder =
                GitHubRepositoryRuleMaxFilePathLengthParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMaxFilePathLengthParameters())
                        .maxFilePathLength(32_768);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMaxFilePathLengthIsTheMaximum() {
        final GitHubRepositoryRuleMaxFilePathLengthParametersBuilder builder =
                GitHubRepositoryRuleMaxFilePathLengthParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMaxFilePathLengthParameters())
                        .maxFilePathLength(32_767);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
