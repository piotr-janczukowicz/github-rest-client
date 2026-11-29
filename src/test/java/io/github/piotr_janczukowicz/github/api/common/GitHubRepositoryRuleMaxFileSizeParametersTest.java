package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRuleMaxFileSizeParametersTest {

    @Test
    void constructor_shouldCopyIgnoredFilePaths_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubRepositoryRuleMaxFileSizeParameters value =
                GitHubRepositoryRuleMaxFileSizeParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMaxFileSizeParameters())
                        .ignoredFilePaths(source)
                        .build();

        source.clear();

        assertThat(value.ignoredFilePaths()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenMaxFileSizeIsBelowTheMinimum() {
        final GitHubRepositoryRuleMaxFileSizeParametersBuilder builder =
                GitHubRepositoryRuleMaxFileSizeParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMaxFileSizeParameters())
                        .maxFileSize(0L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMaxFileSizeIsTheMinimum() {
        final GitHubRepositoryRuleMaxFileSizeParametersBuilder builder =
                GitHubRepositoryRuleMaxFileSizeParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMaxFileSizeParameters())
                        .maxFileSize(1L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenMaxFileSizeIsAboveTheMaximum() {
        final GitHubRepositoryRuleMaxFileSizeParametersBuilder builder =
                GitHubRepositoryRuleMaxFileSizeParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMaxFileSizeParameters())
                        .maxFileSize(101L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMaxFileSizeIsTheMaximum() {
        final GitHubRepositoryRuleMaxFileSizeParametersBuilder builder =
                GitHubRepositoryRuleMaxFileSizeParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleMaxFileSizeParameters())
                        .maxFileSize(100L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
