package io.github.piotr_janczukowicz.github.api.repositories;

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
class GitHubCreateRepoRulesetPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubCreateRepoRulesetPayloadBuilder builder = GitHubCreateRepoRulesetPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createRepoRulesetPayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenEnforcementIsNull() {
        final GitHubCreateRepoRulesetPayloadBuilder builder = GitHubCreateRepoRulesetPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createRepoRulesetPayload())
                .enforcement(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enforcement");
    }

    @Test
    void constructor_shouldCopyBypassActors_whenSourceChanges() {
        final List<GitHubRepositoryRulesetBypassActor> source =
                new ArrayList<>(List.of(CommonCatalogFixtures.repositoryRulesetBypassActor()));
        final GitHubCreateRepoRulesetPayload value = GitHubCreateRepoRulesetPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createRepoRulesetPayload())
                .bypassActors(source)
                .build();

        source.clear();

        assertThat(value.bypassActors()).isEqualTo(List.of(CommonCatalogFixtures.repositoryRulesetBypassActor()));
    }

    @Test
    void constructor_shouldCopyRules_whenSourceChanges() {
        final List<GitHubRepositoryRule> source =
                new ArrayList<>(List.of(CommonCatalogFixtures.repositoryRuleCreation()));
        final GitHubCreateRepoRulesetPayload value = GitHubCreateRepoRulesetPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createRepoRulesetPayload())
                .rules(source)
                .build();

        source.clear();

        assertThat(value.rules()).isEqualTo(List.of(CommonCatalogFixtures.repositoryRuleCreation()));
    }
}
