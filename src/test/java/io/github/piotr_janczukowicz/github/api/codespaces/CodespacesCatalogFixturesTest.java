package io.github.piotr_janczukowicz.github.api.codespaces;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CodespacesCatalogFixturesTest {

    @Test
    void checkPermissionsForDevcontainerFilter_shouldEqualItsBuilderCopy() {
        final GitHubCheckPermissionsForDevcontainerFilter fixture =
                CodespacesCatalogFixtures.checkPermissionsForDevcontainerFilter();

        assertThat(GitHubCheckPermissionsForDevcontainerFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void codespace_shouldEqualItsBuilderCopy() {
        final GitHubCodespace fixture = CodespacesCatalogFixtures.codespace();

        assertThat(GitHubCodespaceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codespaceDefaults_shouldEqualItsBuilderCopy() {
        final GitHubCodespaceDefaults fixture = CodespacesCatalogFixtures.codespaceDefaults();

        assertThat(GitHubCodespaceDefaultsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codespaceExportDetails_shouldEqualItsBuilderCopy() {
        final GitHubCodespaceExportDetails fixture = CodespacesCatalogFixtures.codespaceExportDetails();

        assertThat(GitHubCodespaceExportDetailsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codespaceGitStatus_shouldEqualItsBuilderCopy() {
        final GitHubCodespaceGitStatus fixture = CodespacesCatalogFixtures.codespaceGitStatus();

        assertThat(GitHubCodespaceGitStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codespaceMachine_shouldEqualItsBuilderCopy() {
        final GitHubCodespaceMachine fixture = CodespacesCatalogFixtures.codespaceMachine();

        assertThat(GitHubCodespaceMachineBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codespaceMachinesPage_shouldEqualItsBuilderCopy() {
        final GitHubCodespaceMachinesPage fixture = CodespacesCatalogFixtures.codespaceMachinesPage();

        assertThat(GitHubCodespaceMachinesPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codespacePullRequest_shouldEqualItsBuilderCopy() {
        final GitHubCodespacePullRequest fixture = CodespacesCatalogFixtures.codespacePullRequest();

        assertThat(GitHubCodespacePullRequestBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codespaceRuntimeConstraints_shouldEqualItsBuilderCopy() {
        final GitHubCodespaceRuntimeConstraints fixture = CodespacesCatalogFixtures.codespaceRuntimeConstraints();

        assertThat(GitHubCodespaceRuntimeConstraintsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void codespaceWithFullRepository_shouldEqualItsBuilderCopy() {
        final GitHubCodespaceWithFullRepository fixture = CodespacesCatalogFixtures.codespaceWithFullRepository();

        assertThat(GitHubCodespaceWithFullRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void codespacesOrgSecret_shouldEqualItsBuilderCopy() {
        final GitHubCodespacesOrgSecret fixture = CodespacesCatalogFixtures.codespacesOrgSecret();

        assertThat(GitHubCodespacesOrgSecretBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codespacesPage_shouldEqualItsBuilderCopy() {
        final GitHubCodespacesPage fixture = CodespacesCatalogFixtures.codespacesPage();

        assertThat(GitHubCodespacesPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codespacesPermissionsCheckForDevcontainer_shouldEqualItsBuilderCopy() {
        final GitHubCodespacesPermissionsCheckForDevcontainer fixture =
                CodespacesCatalogFixtures.codespacesPermissionsCheckForDevcontainer();

        assertThat(GitHubCodespacesPermissionsCheckForDevcontainerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void codespacesPublicKey_shouldEqualItsBuilderCopy() {
        final GitHubCodespacesPublicKey fixture = CodespacesCatalogFixtures.codespacesPublicKey();

        assertThat(GitHubCodespacesPublicKeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codespacesSecret_shouldEqualItsBuilderCopy() {
        final GitHubCodespacesSecret fixture = CodespacesCatalogFixtures.codespacesSecret();

        assertThat(GitHubCodespacesSecretBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codespacesSecretsPage_shouldEqualItsBuilderCopy() {
        final GitHubCodespacesSecretsPage fixture = CodespacesCatalogFixtures.codespacesSecretsPage();

        assertThat(GitHubCodespacesSecretsPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codespacesSelectedRepositoriesPage_shouldEqualItsBuilderCopy() {
        final GitHubCodespacesSelectedRepositoriesPage fixture =
                CodespacesCatalogFixtures.codespacesSelectedRepositoriesPage();

        assertThat(GitHubCodespacesSelectedRepositoriesPageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void codespacesUserPublicKey_shouldEqualItsBuilderCopy() {
        final GitHubCodespacesUserPublicKey fixture = CodespacesCatalogFixtures.codespacesUserPublicKey();

        assertThat(GitHubCodespacesUserPublicKeyBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createForAuthenticatedUserPullRequestPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateForAuthenticatedUserPullRequestPayload fixture =
                CodespacesCatalogFixtures.createForAuthenticatedUserPullRequestPayload();

        assertThat(GitHubCreateForAuthenticatedUserPullRequestPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createForAuthenticatedUserRepositoryPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateForAuthenticatedUserRepositoryPayload fixture =
                CodespacesCatalogFixtures.createForAuthenticatedUserRepositoryPayload();

        assertThat(GitHubCreateForAuthenticatedUserRepositoryPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrUpdateOrgSecretPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrUpdateOrgSecretPayload fixture = CodespacesCatalogFixtures.createOrUpdateOrgSecretPayload();

        assertThat(GitHubCreateOrUpdateOrgSecretPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrUpdateRepoSecretPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrUpdateRepoSecretPayload fixture =
                CodespacesCatalogFixtures.createOrUpdateRepoSecretPayload();

        assertThat(GitHubCreateOrUpdateRepoSecretPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrUpdateSecretForAuthenticatedUserPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrUpdateSecretForAuthenticatedUserPayload fixture =
                CodespacesCatalogFixtures.createOrUpdateSecretForAuthenticatedUserPayload();

        assertThat(GitHubCreateOrUpdateSecretForAuthenticatedUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createWithPrForAuthenticatedUserPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateWithPrForAuthenticatedUserPayload fixture =
                CodespacesCatalogFixtures.createWithPrForAuthenticatedUserPayload();

        assertThat(GitHubCreateWithPrForAuthenticatedUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createWithRepoForAuthenticatedUserPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateWithRepoForAuthenticatedUserPayload fixture =
                CodespacesCatalogFixtures.createWithRepoForAuthenticatedUserPayload();

        assertThat(GitHubCreateWithRepoForAuthenticatedUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void deleteCodespacesAccessUsersPayload_shouldEqualItsBuilderCopy() {
        final GitHubDeleteCodespacesAccessUsersPayload fixture =
                CodespacesCatalogFixtures.deleteCodespacesAccessUsersPayload();

        assertThat(GitHubDeleteCodespacesAccessUsersPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void devcontainer_shouldEqualItsBuilderCopy() {
        final GitHubDevcontainer fixture = CodespacesCatalogFixtures.devcontainer();

        assertThat(GitHubDevcontainerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void devcontainersPage_shouldEqualItsBuilderCopy() {
        final GitHubDevcontainersPage fixture = CodespacesCatalogFixtures.devcontainersPage();

        assertThat(GitHubDevcontainersPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listForAuthenticatedUserFilter_shouldEqualItsBuilderCopy() {
        final GitHubListForAuthenticatedUserFilter fixture = CodespacesCatalogFixtures.listForAuthenticatedUserFilter();

        assertThat(GitHubListForAuthenticatedUserFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void orgCodespacesSecretsPage_shouldEqualItsBuilderCopy() {
        final GitHubOrgCodespacesSecretsPage fixture = CodespacesCatalogFixtures.orgCodespacesSecretsPage();

        assertThat(GitHubOrgCodespacesSecretsPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void preFlightWithRepoForAuthenticatedUserFilter_shouldEqualItsBuilderCopy() {
        final GitHubPreFlightWithRepoForAuthenticatedUserFilter fixture =
                CodespacesCatalogFixtures.preFlightWithRepoForAuthenticatedUserFilter();

        assertThat(GitHubPreFlightWithRepoForAuthenticatedUserFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void preFlightWithRepoForAuthenticatedUserResponse_shouldEqualItsBuilderCopy() {
        final GitHubPreFlightWithRepoForAuthenticatedUserResponse fixture =
                CodespacesCatalogFixtures.preFlightWithRepoForAuthenticatedUserResponse();

        assertThat(GitHubPreFlightWithRepoForAuthenticatedUserResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void publishForAuthenticatedUserPayload_shouldEqualItsBuilderCopy() {
        final GitHubPublishForAuthenticatedUserPayload fixture =
                CodespacesCatalogFixtures.publishForAuthenticatedUserPayload();

        assertThat(GitHubPublishForAuthenticatedUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repoCodespacesSecret_shouldEqualItsBuilderCopy() {
        final GitHubRepoCodespacesSecret fixture = CodespacesCatalogFixtures.repoCodespacesSecret();

        assertThat(GitHubRepoCodespacesSecretBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repoCodespacesSecretsPage_shouldEqualItsBuilderCopy() {
        final GitHubRepoCodespacesSecretsPage fixture = CodespacesCatalogFixtures.repoCodespacesSecretsPage();

        assertThat(GitHubRepoCodespacesSecretsPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repoMachinesForAuthenticatedUserFilter_shouldEqualItsBuilderCopy() {
        final GitHubRepoMachinesForAuthenticatedUserFilter fixture =
                CodespacesCatalogFixtures.repoMachinesForAuthenticatedUserFilter();

        assertThat(GitHubRepoMachinesForAuthenticatedUserFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setCodespacesAccessPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetCodespacesAccessPayload fixture = CodespacesCatalogFixtures.setCodespacesAccessPayload();

        assertThat(GitHubSetCodespacesAccessPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void setCodespacesAccessUsersPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetCodespacesAccessUsersPayload fixture =
                CodespacesCatalogFixtures.setCodespacesAccessUsersPayload();

        assertThat(GitHubSetCodespacesAccessUsersPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void setRepositoriesForSecretForAuthenticatedUserPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetRepositoriesForSecretForAuthenticatedUserPayload fixture =
                CodespacesCatalogFixtures.setRepositoriesForSecretForAuthenticatedUserPayload();

        assertThat(GitHubSetRepositoriesForSecretForAuthenticatedUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setSelectedReposForOrgSecretPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetSelectedReposForOrgSecretPayload fixture =
                CodespacesCatalogFixtures.setSelectedReposForOrgSecretPayload();

        assertThat(GitHubSetSelectedReposForOrgSecretPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateForAuthenticatedUserPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateForAuthenticatedUserPayload fixture =
                CodespacesCatalogFixtures.updateForAuthenticatedUserPayload();

        assertThat(GitHubUpdateForAuthenticatedUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
