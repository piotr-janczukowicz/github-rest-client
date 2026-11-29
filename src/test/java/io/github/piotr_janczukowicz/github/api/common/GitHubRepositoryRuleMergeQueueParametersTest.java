package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRuleMergeQueueParametersTest {

    @Test
    void constructor_shouldRefuse_whenCheckResponseTimeoutMinutesIsBelowTheMinimum() {
        final GitHubRepositoryRuleMergeQueueParametersBuilder builder =
                GitHubRepositoryRuleMergeQueueParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMergeQueueParameters())
                        .checkResponseTimeoutMinutes(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenCheckResponseTimeoutMinutesIsTheMinimum() {
        final GitHubRepositoryRuleMergeQueueParametersBuilder builder =
                GitHubRepositoryRuleMergeQueueParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMergeQueueParameters())
                        .checkResponseTimeoutMinutes(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenCheckResponseTimeoutMinutesIsAboveTheMaximum() {
        final GitHubRepositoryRuleMergeQueueParametersBuilder builder =
                GitHubRepositoryRuleMergeQueueParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMergeQueueParameters())
                        .checkResponseTimeoutMinutes(361);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenCheckResponseTimeoutMinutesIsTheMaximum() {
        final GitHubRepositoryRuleMergeQueueParametersBuilder builder =
                GitHubRepositoryRuleMergeQueueParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMergeQueueParameters())
                        .checkResponseTimeoutMinutes(360);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenGroupingStrategyIsNull() {
        final GitHubRepositoryRuleMergeQueueParametersBuilder builder =
                GitHubRepositoryRuleMergeQueueParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMergeQueueParameters())
                        .groupingStrategy(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groupingStrategy");
    }

    @Test
    void constructor_shouldRefuse_whenMaxEntriesToBuildIsBelowTheMinimum() {
        final GitHubRepositoryRuleMergeQueueParametersBuilder builder =
                GitHubRepositoryRuleMergeQueueParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMergeQueueParameters())
                        .maxEntriesToBuild(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMaxEntriesToBuildIsTheMinimum() {
        final GitHubRepositoryRuleMergeQueueParametersBuilder builder =
                GitHubRepositoryRuleMergeQueueParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMergeQueueParameters())
                        .maxEntriesToBuild(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenMaxEntriesToBuildIsAboveTheMaximum() {
        final GitHubRepositoryRuleMergeQueueParametersBuilder builder =
                GitHubRepositoryRuleMergeQueueParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMergeQueueParameters())
                        .maxEntriesToBuild(101);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMaxEntriesToBuildIsTheMaximum() {
        final GitHubRepositoryRuleMergeQueueParametersBuilder builder =
                GitHubRepositoryRuleMergeQueueParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMergeQueueParameters())
                        .maxEntriesToBuild(100);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenMaxEntriesToMergeIsBelowTheMinimum() {
        final GitHubRepositoryRuleMergeQueueParametersBuilder builder =
                GitHubRepositoryRuleMergeQueueParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMergeQueueParameters())
                        .maxEntriesToMerge(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMaxEntriesToMergeIsTheMinimum() {
        final GitHubRepositoryRuleMergeQueueParametersBuilder builder =
                GitHubRepositoryRuleMergeQueueParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMergeQueueParameters())
                        .maxEntriesToMerge(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenMaxEntriesToMergeIsAboveTheMaximum() {
        final GitHubRepositoryRuleMergeQueueParametersBuilder builder =
                GitHubRepositoryRuleMergeQueueParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMergeQueueParameters())
                        .maxEntriesToMerge(101);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMaxEntriesToMergeIsTheMaximum() {
        final GitHubRepositoryRuleMergeQueueParametersBuilder builder =
                GitHubRepositoryRuleMergeQueueParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMergeQueueParameters())
                        .maxEntriesToMerge(100);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenMergeMethodIsNull() {
        final GitHubRepositoryRuleMergeQueueParametersBuilder builder =
                GitHubRepositoryRuleMergeQueueParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMergeQueueParameters())
                        .mergeMethod(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("mergeMethod");
    }

    @Test
    void constructor_shouldRefuse_whenMinEntriesToMergeIsBelowTheMinimum() {
        final GitHubRepositoryRuleMergeQueueParametersBuilder builder =
                GitHubRepositoryRuleMergeQueueParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMergeQueueParameters())
                        .minEntriesToMerge(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMinEntriesToMergeIsTheMinimum() {
        final GitHubRepositoryRuleMergeQueueParametersBuilder builder =
                GitHubRepositoryRuleMergeQueueParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMergeQueueParameters())
                        .minEntriesToMerge(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenMinEntriesToMergeIsAboveTheMaximum() {
        final GitHubRepositoryRuleMergeQueueParametersBuilder builder =
                GitHubRepositoryRuleMergeQueueParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMergeQueueParameters())
                        .minEntriesToMerge(101);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMinEntriesToMergeIsTheMaximum() {
        final GitHubRepositoryRuleMergeQueueParametersBuilder builder =
                GitHubRepositoryRuleMergeQueueParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMergeQueueParameters())
                        .minEntriesToMerge(100);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenMinEntriesToMergeWaitMinutesIsBelowTheMinimum() {
        final GitHubRepositoryRuleMergeQueueParametersBuilder builder =
                GitHubRepositoryRuleMergeQueueParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMergeQueueParameters())
                        .minEntriesToMergeWaitMinutes(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMinEntriesToMergeWaitMinutesIsTheMinimum() {
        final GitHubRepositoryRuleMergeQueueParametersBuilder builder =
                GitHubRepositoryRuleMergeQueueParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMergeQueueParameters())
                        .minEntriesToMergeWaitMinutes(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenMinEntriesToMergeWaitMinutesIsAboveTheMaximum() {
        final GitHubRepositoryRuleMergeQueueParametersBuilder builder =
                GitHubRepositoryRuleMergeQueueParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMergeQueueParameters())
                        .minEntriesToMergeWaitMinutes(361);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMinEntriesToMergeWaitMinutesIsTheMaximum() {
        final GitHubRepositoryRuleMergeQueueParametersBuilder builder =
                GitHubRepositoryRuleMergeQueueParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMergeQueueParameters())
                        .minEntriesToMergeWaitMinutes(360);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
