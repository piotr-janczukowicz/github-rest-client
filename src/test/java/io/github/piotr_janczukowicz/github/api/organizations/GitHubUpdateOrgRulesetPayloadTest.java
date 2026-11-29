package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrgRule;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetBypassActor;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateOrgRulesetPayloadTest {

    @Test
    void constructor_shouldCopyBypassActors_whenSourceChanges() {
        final List<GitHubRepositoryRulesetBypassActor> source =
                new ArrayList<>(List.of(CommonCatalogFixtures.repositoryRulesetBypassActor()));
        final GitHubUpdateOrgRulesetPayload value = GitHubUpdateOrgRulesetPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.updateOrgRulesetPayload())
                .bypassActors(source)
                .build();

        source.clear();

        assertThat(value.bypassActors()).isEqualTo(List.of(CommonCatalogFixtures.repositoryRulesetBypassActor()));
    }

    @Test
    void constructor_shouldCopyRules_whenSourceChanges() {
        final List<GitHubOrgRule> source = new ArrayList<>(List.of(CommonCatalogFixtures.repositoryRuleCreation()));
        final GitHubUpdateOrgRulesetPayload value = GitHubUpdateOrgRulesetPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.updateOrgRulesetPayload())
                .rules(source)
                .build();

        source.clear();

        assertThat(value.rules()).isEqualTo(List.of(CommonCatalogFixtures.repositoryRuleCreation()));
    }
}
