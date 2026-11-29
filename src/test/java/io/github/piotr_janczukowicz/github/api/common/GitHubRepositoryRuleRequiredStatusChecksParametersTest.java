package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRuleRequiredStatusChecksParametersTest {

    @Test
    void constructor_shouldRefuseNull_whenRequiredStatusChecksIsNull() {
        final GitHubRepositoryRuleRequiredStatusChecksParametersBuilder builder =
                GitHubRepositoryRuleRequiredStatusChecksParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleRequiredStatusChecksParameters())
                        .requiredStatusChecks(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("requiredStatusChecks");
    }

    @Test
    void constructor_shouldCopyRequiredStatusChecks_whenSourceChanges() {
        final List<GitHubRepositoryRuleParamsStatusCheckConfiguration> source =
                new ArrayList<>(List.of(CommonCatalogFixtures.repositoryRuleParamsStatusCheckConfiguration()));
        final GitHubRepositoryRuleRequiredStatusChecksParameters value =
                GitHubRepositoryRuleRequiredStatusChecksParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleRequiredStatusChecksParameters())
                        .requiredStatusChecks(source)
                        .build();

        source.clear();

        assertThat(value.requiredStatusChecks())
                .isEqualTo(List.of(CommonCatalogFixtures.repositoryRuleParamsStatusCheckConfiguration()));
    }
}
