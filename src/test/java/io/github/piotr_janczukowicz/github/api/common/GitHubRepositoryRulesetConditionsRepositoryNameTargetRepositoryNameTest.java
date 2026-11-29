package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryNameTest {

    @Test
    void constructor_shouldCopyInclude_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName value =
                GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryNameBuilder.builder(
                                CommonCatalogFixtures.repositoryRulesetConditionsRepositoryNameTargetRepositoryName())
                        .include(source)
                        .build();

        source.clear();

        assertThat(value.include()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyExclude_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName value =
                GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryNameBuilder.builder(
                                CommonCatalogFixtures.repositoryRulesetConditionsRepositoryNameTargetRepositoryName())
                        .exclude(source)
                        .build();

        source.clear();

        assertThat(value.exclude()).isEqualTo(List.of("item-0"));
    }
}
