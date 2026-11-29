package io.github.piotr_janczukowicz.github.api.agents;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class AgentsCatalogFixturesTest {

    @Test
    void actionsSecretsPage_shouldEqualItsBuilderCopy() {
        final GitHubActionsSecretsPage fixture = AgentsCatalogFixtures.actionsSecretsPage();

        assertThat(GitHubActionsSecretsPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void actionsVariablesPage_shouldEqualItsBuilderCopy() {
        final GitHubActionsVariablesPage fixture = AgentsCatalogFixtures.actionsVariablesPage();

        assertThat(GitHubActionsVariablesPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createOrUpdateOrgSecretPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrUpdateOrgSecretPayload fixture = AgentsCatalogFixtures.createOrUpdateOrgSecretPayload();

        assertThat(GitHubCreateOrUpdateOrgSecretPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrUpdateRepoSecretPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrUpdateRepoSecretPayload fixture = AgentsCatalogFixtures.createOrUpdateRepoSecretPayload();

        assertThat(GitHubCreateOrUpdateRepoSecretPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrgVariablePayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrgVariablePayload fixture = AgentsCatalogFixtures.createOrgVariablePayload();

        assertThat(GitHubCreateOrgVariablePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createRepoVariablePayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateRepoVariablePayload fixture = AgentsCatalogFixtures.createRepoVariablePayload();

        assertThat(GitHubCreateRepoVariablePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void orgActionsSecretsPage_shouldEqualItsBuilderCopy() {
        final GitHubOrgActionsSecretsPage fixture = AgentsCatalogFixtures.orgActionsSecretsPage();

        assertThat(GitHubOrgActionsSecretsPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void orgActionsVariablesPage_shouldEqualItsBuilderCopy() {
        final GitHubOrgActionsVariablesPage fixture = AgentsCatalogFixtures.orgActionsVariablesPage();

        assertThat(GitHubOrgActionsVariablesPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void orgSecretSelectedRepositoriesPage_shouldEqualItsBuilderCopy() {
        final GitHubOrgSecretSelectedRepositoriesPage fixture =
                AgentsCatalogFixtures.orgSecretSelectedRepositoriesPage();

        assertThat(GitHubOrgSecretSelectedRepositoriesPageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void orgVariableSelectedRepositoriesPage_shouldEqualItsBuilderCopy() {
        final GitHubOrgVariableSelectedRepositoriesPage fixture =
                AgentsCatalogFixtures.orgVariableSelectedRepositoriesPage();

        assertThat(GitHubOrgVariableSelectedRepositoriesPageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repoOrganizationSecretsPage_shouldEqualItsBuilderCopy() {
        final GitHubRepoOrganizationSecretsPage fixture = AgentsCatalogFixtures.repoOrganizationSecretsPage();

        assertThat(GitHubRepoOrganizationSecretsPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repoOrganizationVariablesPage_shouldEqualItsBuilderCopy() {
        final GitHubRepoOrganizationVariablesPage fixture = AgentsCatalogFixtures.repoOrganizationVariablesPage();

        assertThat(GitHubRepoOrganizationVariablesPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void setSelectedReposForOrgSecretPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetSelectedReposForOrgSecretPayload fixture =
                AgentsCatalogFixtures.setSelectedReposForOrgSecretPayload();

        assertThat(GitHubSetSelectedReposForOrgSecretPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setSelectedReposForOrgVariablePayload_shouldEqualItsBuilderCopy() {
        final GitHubSetSelectedReposForOrgVariablePayload fixture =
                AgentsCatalogFixtures.setSelectedReposForOrgVariablePayload();

        assertThat(GitHubSetSelectedReposForOrgVariablePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateOrgVariablePayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateOrgVariablePayload fixture = AgentsCatalogFixtures.updateOrgVariablePayload();

        assertThat(GitHubUpdateOrgVariablePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateRepoVariablePayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateRepoVariablePayload fixture = AgentsCatalogFixtures.updateRepoVariablePayload();

        assertThat(GitHubUpdateRepoVariablePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
