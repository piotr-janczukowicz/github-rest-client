package io.github.piotr_janczukowicz.github.api.agents;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class AgentsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenActionsSecretsPageIsCopied() {
        final GitHubActionsSecretsPage fixture = AgentsCatalogFixtures.actionsSecretsPage();

        assertThat(GitHubActionsSecretsPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsVariablesPageIsCopied() {
        final GitHubActionsVariablesPage fixture = AgentsCatalogFixtures.actionsVariablesPage();

        assertThat(GitHubActionsVariablesPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrUpdateOrgSecretPayloadIsCopied() {
        final GitHubCreateOrUpdateOrgSecretPayload fixture = AgentsCatalogFixtures.createOrUpdateOrgSecretPayload();

        assertThat(GitHubCreateOrUpdateOrgSecretPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrUpdateRepoSecretPayloadIsCopied() {
        final GitHubCreateOrUpdateRepoSecretPayload fixture = AgentsCatalogFixtures.createOrUpdateRepoSecretPayload();

        assertThat(GitHubCreateOrUpdateRepoSecretPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrgVariablePayloadIsCopied() {
        final GitHubCreateOrgVariablePayload fixture = AgentsCatalogFixtures.createOrgVariablePayload();

        assertThat(GitHubCreateOrgVariablePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepoVariablePayloadIsCopied() {
        final GitHubCreateRepoVariablePayload fixture = AgentsCatalogFixtures.createRepoVariablePayload();

        assertThat(GitHubCreateRepoVariablePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrgActionsSecretsPageIsCopied() {
        final GitHubOrgActionsSecretsPage fixture = AgentsCatalogFixtures.orgActionsSecretsPage();

        assertThat(GitHubOrgActionsSecretsPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrgActionsVariablesPageIsCopied() {
        final GitHubOrgActionsVariablesPage fixture = AgentsCatalogFixtures.orgActionsVariablesPage();

        assertThat(GitHubOrgActionsVariablesPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrgSecretSelectedRepositoriesPageIsCopied() {
        final GitHubOrgSecretSelectedRepositoriesPage fixture =
                AgentsCatalogFixtures.orgSecretSelectedRepositoriesPage();

        assertThat(GitHubOrgSecretSelectedRepositoriesPageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrgVariableSelectedRepositoriesPageIsCopied() {
        final GitHubOrgVariableSelectedRepositoriesPage fixture =
                AgentsCatalogFixtures.orgVariableSelectedRepositoriesPage();

        assertThat(GitHubOrgVariableSelectedRepositoriesPageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepoOrganizationSecretsPageIsCopied() {
        final GitHubRepoOrganizationSecretsPage fixture = AgentsCatalogFixtures.repoOrganizationSecretsPage();

        assertThat(GitHubRepoOrganizationSecretsPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepoOrganizationVariablesPageIsCopied() {
        final GitHubRepoOrganizationVariablesPage fixture = AgentsCatalogFixtures.repoOrganizationVariablesPage();

        assertThat(GitHubRepoOrganizationVariablesPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetSelectedReposForOrgSecretPayloadIsCopied() {
        final GitHubSetSelectedReposForOrgSecretPayload fixture =
                AgentsCatalogFixtures.setSelectedReposForOrgSecretPayload();

        assertThat(GitHubSetSelectedReposForOrgSecretPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetSelectedReposForOrgVariablePayloadIsCopied() {
        final GitHubSetSelectedReposForOrgVariablePayload fixture =
                AgentsCatalogFixtures.setSelectedReposForOrgVariablePayload();

        assertThat(GitHubSetSelectedReposForOrgVariablePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOrgVariablePayloadIsCopied() {
        final GitHubUpdateOrgVariablePayload fixture = AgentsCatalogFixtures.updateOrgVariablePayload();

        assertThat(GitHubUpdateOrgVariablePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepoVariablePayloadIsCopied() {
        final GitHubUpdateRepoVariablePayload fixture = AgentsCatalogFixtures.updateRepoVariablePayload();

        assertThat(GitHubUpdateRepoVariablePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
