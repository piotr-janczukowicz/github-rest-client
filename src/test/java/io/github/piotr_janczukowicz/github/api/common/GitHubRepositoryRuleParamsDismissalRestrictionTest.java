package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRuleParamsDismissalRestrictionTest {

    @Test
    void constructor_shouldCopyAllowedActors_whenSourceChanges() {
        final List<GitHubRepositoryRuleParamsActor> source =
                new ArrayList<>(List.of(CommonCatalogFixtures.repositoryRuleParamsActor()));
        final GitHubRepositoryRuleParamsDismissalRestriction value =
                GitHubRepositoryRuleParamsDismissalRestrictionBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleParamsDismissalRestriction())
                        .allowedActors(source)
                        .build();

        source.clear();

        assertThat(value.allowedActors()).isEqualTo(List.of(CommonCatalogFixtures.repositoryRuleParamsActor()));
    }
}
