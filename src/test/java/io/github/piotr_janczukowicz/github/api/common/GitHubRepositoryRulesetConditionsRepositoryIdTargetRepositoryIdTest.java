package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryIdTest {

    @Test
    void constructor_shouldCopyRepositoryIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryId value =
                GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryIdBuilder.builder(
                                CommonCatalogFixtures.repositoryRulesetConditionsRepositoryIdTargetRepositoryId())
                        .repositoryIds(source)
                        .build();

        source.clear();

        assertThat(value.repositoryIds()).isEqualTo(List.of(1L));
    }
}
