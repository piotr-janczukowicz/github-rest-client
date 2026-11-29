package io.github.piotr_janczukowicz.github.api.collaborators;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CollaboratorsCatalogFixturesTest {

    @Test
    void addCollaboratorPayload_shouldEqualItsBuilderCopy() {
        final GitHubAddCollaboratorPayload fixture = CollaboratorsCatalogFixtures.addCollaboratorPayload();

        assertThat(GitHubAddCollaboratorPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void collaborator_shouldEqualItsBuilderCopy() {
        final GitHubCollaborator fixture = CollaboratorsCatalogFixtures.collaborator();

        assertThat(GitHubCollaboratorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void collaboratorPermissions_shouldEqualItsBuilderCopy() {
        final GitHubCollaboratorPermissions fixture = CollaboratorsCatalogFixtures.collaboratorPermissions();

        assertThat(GitHubCollaboratorPermissionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listCollaboratorsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListCollaboratorsFilter fixture = CollaboratorsCatalogFixtures.listCollaboratorsFilter();

        assertThat(GitHubListCollaboratorsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryCollaboratorPermission_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryCollaboratorPermission fixture =
                CollaboratorsCatalogFixtures.repositoryCollaboratorPermission();

        assertThat(GitHubRepositoryCollaboratorPermissionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryInvitation_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryInvitation fixture = CollaboratorsCatalogFixtures.repositoryInvitation();

        assertThat(GitHubRepositoryInvitationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateRepositoryInvitationPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateRepositoryInvitationPayload fixture =
                CollaboratorsCatalogFixtures.updateRepositoryInvitationPayload();

        assertThat(GitHubUpdateRepositoryInvitationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
