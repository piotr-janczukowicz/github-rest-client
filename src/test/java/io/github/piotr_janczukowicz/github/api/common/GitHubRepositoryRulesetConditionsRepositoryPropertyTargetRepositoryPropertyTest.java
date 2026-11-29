package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryPropertyTest {

    @Test
    void constructor_shouldCopyInclude_whenSourceChanges() {
        final List<GitHubRepositoryRulesetConditionsRepositoryPropertySpec> source =
                new ArrayList<>(List.of(CommonCatalogFixtures.repositoryRulesetConditionsRepositoryPropertySpec()));
        final GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty value =
                GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryPropertyBuilder.builder(
                                CommonCatalogFixtures
                                        .repositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty())
                        .include(source)
                        .build();

        source.clear();

        assertThat(value.include())
                .isEqualTo(List.of(CommonCatalogFixtures.repositoryRulesetConditionsRepositoryPropertySpec()));
    }

    @Test
    void constructor_shouldCopyExclude_whenSourceChanges() {
        final List<GitHubRepositoryRulesetConditionsRepositoryPropertySpec> source =
                new ArrayList<>(List.of(CommonCatalogFixtures.repositoryRulesetConditionsRepositoryPropertySpec()));
        final GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty value =
                GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryPropertyBuilder.builder(
                                CommonCatalogFixtures
                                        .repositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty())
                        .exclude(source)
                        .build();

        source.clear();

        assertThat(value.exclude())
                .isEqualTo(List.of(CommonCatalogFixtures.repositoryRulesetConditionsRepositoryPropertySpec()));
    }
}
