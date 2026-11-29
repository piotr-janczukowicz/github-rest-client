package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRule;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetBypassActor;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateEnterpriseRulesetPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubCreateEnterpriseRulesetPayloadBuilder builder = GitHubCreateEnterpriseRulesetPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.createEnterpriseRulesetPayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenEnforcementIsNull() {
        final GitHubCreateEnterpriseRulesetPayloadBuilder builder = GitHubCreateEnterpriseRulesetPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.createEnterpriseRulesetPayload())
                .enforcement(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enforcement");
    }

    @Test
    void constructor_shouldCopyBypassActors_whenSourceChanges() {
        final List<GitHubRepositoryRulesetBypassActor> source =
                new ArrayList<>(List.of(CommonCatalogFixtures.repositoryRulesetBypassActor()));
        final GitHubCreateEnterpriseRulesetPayload value = GitHubCreateEnterpriseRulesetPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.createEnterpriseRulesetPayload())
                .bypassActors(source)
                .build();

        source.clear();

        assertThat(value.bypassActors()).isEqualTo(List.of(CommonCatalogFixtures.repositoryRulesetBypassActor()));
    }

    @Test
    void constructor_shouldCopyRules_whenSourceChanges() {
        final List<GitHubRepositoryRule> source =
                new ArrayList<>(List.of(CommonCatalogFixtures.repositoryRuleCreation()));
        final GitHubCreateEnterpriseRulesetPayload value = GitHubCreateEnterpriseRulesetPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.createEnterpriseRulesetPayload())
                .rules(source)
                .build();

        source.clear();

        assertThat(value.rules()).isEqualTo(List.of(CommonCatalogFixtures.repositoryRuleCreation()));
    }
}
