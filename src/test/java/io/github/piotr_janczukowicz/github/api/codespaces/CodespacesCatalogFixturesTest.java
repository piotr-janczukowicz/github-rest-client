package io.github.piotr_janczukowicz.github.api.codespaces;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CodespacesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCheckPermissionsForDevcontainerFilterIsCopied() {
        final GitHubCheckPermissionsForDevcontainerFilter fixture =
                CodespacesCatalogFixtures.checkPermissionsForDevcontainerFilter();

        assertThat(GitHubCheckPermissionsForDevcontainerFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodespaceIsCopied() {
        final GitHubCodespace fixture = CodespacesCatalogFixtures.codespace();

        assertThat(GitHubCodespaceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodespaceDefaultsIsCopied() {
        final GitHubCodespaceDefaults fixture = CodespacesCatalogFixtures.codespaceDefaults();

        assertThat(GitHubCodespaceDefaultsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodespaceExportDetailsIsCopied() {
        final GitHubCodespaceExportDetails fixture = CodespacesCatalogFixtures.codespaceExportDetails();

        assertThat(GitHubCodespaceExportDetailsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodespaceGitStatusIsCopied() {
        final GitHubCodespaceGitStatus fixture = CodespacesCatalogFixtures.codespaceGitStatus();

        assertThat(GitHubCodespaceGitStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodespaceMachineIsCopied() {
        final GitHubCodespaceMachine fixture = CodespacesCatalogFixtures.codespaceMachine();

        assertThat(GitHubCodespaceMachineBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodespaceMachinesPageIsCopied() {
        final GitHubCodespaceMachinesPage fixture = CodespacesCatalogFixtures.codespaceMachinesPage();

        assertThat(GitHubCodespaceMachinesPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodespacePullRequestIsCopied() {
        final GitHubCodespacePullRequest fixture = CodespacesCatalogFixtures.codespacePullRequest();

        assertThat(GitHubCodespacePullRequestBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodespaceRuntimeConstraintsIsCopied() {
        final GitHubCodespaceRuntimeConstraints fixture = CodespacesCatalogFixtures.codespaceRuntimeConstraints();

        assertThat(GitHubCodespaceRuntimeConstraintsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodespaceWithFullRepositoryIsCopied() {
        final GitHubCodespaceWithFullRepository fixture = CodespacesCatalogFixtures.codespaceWithFullRepository();

        assertThat(GitHubCodespaceWithFullRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodespacesOrgSecretIsCopied() {
        final GitHubCodespacesOrgSecret fixture = CodespacesCatalogFixtures.codespacesOrgSecret();

        assertThat(GitHubCodespacesOrgSecretBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodespacesPageIsCopied() {
        final GitHubCodespacesPage fixture = CodespacesCatalogFixtures.codespacesPage();

        assertThat(GitHubCodespacesPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodespacesPermissionsCheckForDevcontainerIsCopied() {
        final GitHubCodespacesPermissionsCheckForDevcontainer fixture =
                CodespacesCatalogFixtures.codespacesPermissionsCheckForDevcontainer();

        assertThat(GitHubCodespacesPermissionsCheckForDevcontainerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodespacesPublicKeyIsCopied() {
        final GitHubCodespacesPublicKey fixture = CodespacesCatalogFixtures.codespacesPublicKey();

        assertThat(GitHubCodespacesPublicKeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodespacesSecretIsCopied() {
        final GitHubCodespacesSecret fixture = CodespacesCatalogFixtures.codespacesSecret();

        assertThat(GitHubCodespacesSecretBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodespacesSecretsPageIsCopied() {
        final GitHubCodespacesSecretsPage fixture = CodespacesCatalogFixtures.codespacesSecretsPage();

        assertThat(GitHubCodespacesSecretsPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodespacesSelectedRepositoriesPageIsCopied() {
        final GitHubCodespacesSelectedRepositoriesPage fixture =
                CodespacesCatalogFixtures.codespacesSelectedRepositoriesPage();

        assertThat(GitHubCodespacesSelectedRepositoriesPageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodespacesUserPublicKeyIsCopied() {
        final GitHubCodespacesUserPublicKey fixture = CodespacesCatalogFixtures.codespacesUserPublicKey();

        assertThat(GitHubCodespacesUserPublicKeyBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCodespaceForAuthenticatedUserPullRequestPayloadIsCopied() {
        final GitHubCreateCodespaceForAuthenticatedUserPullRequestPayload fixture =
                CodespacesCatalogFixtures.createCodespaceForAuthenticatedUserPullRequestPayload();

        assertThat(GitHubCreateCodespaceForAuthenticatedUserPullRequestPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCodespaceForAuthenticatedUserRepositoryPayloadIsCopied() {
        final GitHubCreateCodespaceForAuthenticatedUserRepositoryPayload fixture =
                CodespacesCatalogFixtures.createCodespaceForAuthenticatedUserRepositoryPayload();

        assertThat(GitHubCreateCodespaceForAuthenticatedUserRepositoryPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCodespaceWithPrForAuthenticatedUserPayloadIsCopied() {
        final GitHubCreateCodespaceWithPrForAuthenticatedUserPayload fixture =
                CodespacesCatalogFixtures.createCodespaceWithPrForAuthenticatedUserPayload();

        assertThat(GitHubCreateCodespaceWithPrForAuthenticatedUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCodespaceWithRepoForAuthenticatedUserPayloadIsCopied() {
        final GitHubCreateCodespaceWithRepoForAuthenticatedUserPayload fixture =
                CodespacesCatalogFixtures.createCodespaceWithRepoForAuthenticatedUserPayload();

        assertThat(GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrUpdateOrgSecretPayloadIsCopied() {
        final GitHubCreateOrUpdateOrgSecretPayload fixture = CodespacesCatalogFixtures.createOrUpdateOrgSecretPayload();

        assertThat(GitHubCreateOrUpdateOrgSecretPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrUpdateRepoSecretPayloadIsCopied() {
        final GitHubCreateOrUpdateRepoSecretPayload fixture =
                CodespacesCatalogFixtures.createOrUpdateRepoSecretPayload();

        assertThat(GitHubCreateOrUpdateRepoSecretPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrUpdateSecretForAuthenticatedUserPayloadIsCopied() {
        final GitHubCreateOrUpdateSecretForAuthenticatedUserPayload fixture =
                CodespacesCatalogFixtures.createOrUpdateSecretForAuthenticatedUserPayload();

        assertThat(GitHubCreateOrUpdateSecretForAuthenticatedUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteCodespacesAccessUsersPayloadIsCopied() {
        final GitHubDeleteCodespacesAccessUsersPayload fixture =
                CodespacesCatalogFixtures.deleteCodespacesAccessUsersPayload();

        assertThat(GitHubDeleteCodespacesAccessUsersPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDevcontainerIsCopied() {
        final GitHubDevcontainer fixture = CodespacesCatalogFixtures.devcontainer();

        assertThat(GitHubDevcontainerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDevcontainersPageIsCopied() {
        final GitHubDevcontainersPage fixture = CodespacesCatalogFixtures.devcontainersPage();

        assertThat(GitHubDevcontainersPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListCodespacesForAuthenticatedUserFilterIsCopied() {
        final GitHubListCodespacesForAuthenticatedUserFilter fixture =
                CodespacesCatalogFixtures.listCodespacesForAuthenticatedUserFilter();

        assertThat(GitHubListCodespacesForAuthenticatedUserFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrgCodespacesSecretsPageIsCopied() {
        final GitHubOrgCodespacesSecretsPage fixture = CodespacesCatalogFixtures.orgCodespacesSecretsPage();

        assertThat(GitHubOrgCodespacesSecretsPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPreFlightWithRepoForAuthenticatedUserFilterIsCopied() {
        final GitHubPreFlightWithRepoForAuthenticatedUserFilter fixture =
                CodespacesCatalogFixtures.preFlightWithRepoForAuthenticatedUserFilter();

        assertThat(GitHubPreFlightWithRepoForAuthenticatedUserFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPreFlightWithRepoForAuthenticatedUserResponseIsCopied() {
        final GitHubPreFlightWithRepoForAuthenticatedUserResponse fixture =
                CodespacesCatalogFixtures.preFlightWithRepoForAuthenticatedUserResponse();

        assertThat(GitHubPreFlightWithRepoForAuthenticatedUserResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPublishCodespaceForAuthenticatedUserPayloadIsCopied() {
        final GitHubPublishCodespaceForAuthenticatedUserPayload fixture =
                CodespacesCatalogFixtures.publishCodespaceForAuthenticatedUserPayload();

        assertThat(GitHubPublishCodespaceForAuthenticatedUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepoCodespacesSecretIsCopied() {
        final GitHubRepoCodespacesSecret fixture = CodespacesCatalogFixtures.repoCodespacesSecret();

        assertThat(GitHubRepoCodespacesSecretBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepoCodespacesSecretsPageIsCopied() {
        final GitHubRepoCodespacesSecretsPage fixture = CodespacesCatalogFixtures.repoCodespacesSecretsPage();

        assertThat(GitHubRepoCodespacesSecretsPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepoMachinesForAuthenticatedUserFilterIsCopied() {
        final GitHubRepoMachinesForAuthenticatedUserFilter fixture =
                CodespacesCatalogFixtures.repoMachinesForAuthenticatedUserFilter();

        assertThat(GitHubRepoMachinesForAuthenticatedUserFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetCodespacesAccessPayloadIsCopied() {
        final GitHubSetCodespacesAccessPayload fixture = CodespacesCatalogFixtures.setCodespacesAccessPayload();

        assertThat(GitHubSetCodespacesAccessPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetCodespacesAccessUsersPayloadIsCopied() {
        final GitHubSetCodespacesAccessUsersPayload fixture =
                CodespacesCatalogFixtures.setCodespacesAccessUsersPayload();

        assertThat(GitHubSetCodespacesAccessUsersPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetRepositoriesForSecretForAuthenticatedUserPayloadIsCopied() {
        final GitHubSetRepositoriesForSecretForAuthenticatedUserPayload fixture =
                CodespacesCatalogFixtures.setRepositoriesForSecretForAuthenticatedUserPayload();

        assertThat(GitHubSetRepositoriesForSecretForAuthenticatedUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetSelectedReposForOrgSecretPayloadIsCopied() {
        final GitHubSetSelectedReposForOrgSecretPayload fixture =
                CodespacesCatalogFixtures.setSelectedReposForOrgSecretPayload();

        assertThat(GitHubSetSelectedReposForOrgSecretPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateCodespaceForAuthenticatedUserPayloadIsCopied() {
        final GitHubUpdateCodespaceForAuthenticatedUserPayload fixture =
                CodespacesCatalogFixtures.updateCodespaceForAuthenticatedUserPayload();

        assertThat(GitHubUpdateCodespaceForAuthenticatedUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
