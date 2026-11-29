package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRuleParamsRequiredReviewerConfigurationTest {

    @Test
    void constructor_shouldRefuseNull_whenFilePatternsIsNull() {
        final GitHubRepositoryRuleParamsRequiredReviewerConfigurationBuilder builder =
                GitHubRepositoryRuleParamsRequiredReviewerConfigurationBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleParamsRequiredReviewerConfiguration())
                        .filePatterns(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filePatterns");
    }

    @Test
    void constructor_shouldCopyFilePatterns_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubRepositoryRuleParamsRequiredReviewerConfiguration value =
                GitHubRepositoryRuleParamsRequiredReviewerConfigurationBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleParamsRequiredReviewerConfiguration())
                        .filePatterns(source)
                        .build();

        source.clear();

        assertThat(value.filePatterns()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuseNull_whenReviewerIsNull() {
        final GitHubRepositoryRuleParamsRequiredReviewerConfigurationBuilder builder =
                GitHubRepositoryRuleParamsRequiredReviewerConfigurationBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleParamsRequiredReviewerConfiguration())
                        .reviewer(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("reviewer");
    }
}
