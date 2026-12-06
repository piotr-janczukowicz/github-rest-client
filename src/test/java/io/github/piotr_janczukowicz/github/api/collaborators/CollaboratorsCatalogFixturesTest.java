package io.github.piotr_janczukowicz.github.api.collaborators;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CollaboratorsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAddCollaboratorPayloadIsCopied() {
        final GitHubAddCollaboratorPayload fixture = CollaboratorsCatalogFixtures.addCollaboratorPayload();

        assertThat(GitHubAddCollaboratorPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCollaboratorIsCopied() {
        final GitHubCollaborator fixture = CollaboratorsCatalogFixtures.collaborator();

        assertThat(GitHubCollaboratorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCollaboratorPermissionsIsCopied() {
        final GitHubCollaboratorPermissions fixture = CollaboratorsCatalogFixtures.collaboratorPermissions();

        assertThat(GitHubCollaboratorPermissionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListCollaboratorsFilterIsCopied() {
        final GitHubListCollaboratorsFilter fixture = CollaboratorsCatalogFixtures.listCollaboratorsFilter();

        assertThat(GitHubListCollaboratorsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryCollaboratorPermissionIsCopied() {
        final GitHubRepositoryCollaboratorPermission fixture =
                CollaboratorsCatalogFixtures.repositoryCollaboratorPermission();

        assertThat(GitHubRepositoryCollaboratorPermissionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryInvitationIsCopied() {
        final GitHubRepositoryInvitation fixture = CollaboratorsCatalogFixtures.repositoryInvitation();

        assertThat(GitHubRepositoryInvitationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepositoryInvitationPayloadIsCopied() {
        final GitHubUpdateRepositoryInvitationPayload fixture =
                CollaboratorsCatalogFixtures.updateRepositoryInvitationPayload();

        assertThat(GitHubUpdateRepositoryInvitationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
