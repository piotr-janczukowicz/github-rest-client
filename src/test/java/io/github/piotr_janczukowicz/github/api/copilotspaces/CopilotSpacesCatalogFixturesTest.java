package io.github.piotr_janczukowicz.github.api.copilotspaces;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CopilotSpacesCatalogFixturesTest {

    @Test
    void addCollaboratorForOrgPayload_shouldEqualItsBuilderCopy() {
        final GitHubAddCollaboratorForOrgPayload fixture = CopilotSpacesCatalogFixtures.addCollaboratorForOrgPayload();

        assertThat(GitHubAddCollaboratorForOrgPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void addCollaboratorForUserPayload_shouldEqualItsBuilderCopy() {
        final GitHubAddCollaboratorForUserPayload fixture =
                CopilotSpacesCatalogFixtures.addCollaboratorForUserPayload();

        assertThat(GitHubAddCollaboratorForUserPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotSpace_shouldEqualItsBuilderCopy() {
        final GitHubCopilotSpace fixture = CopilotSpacesCatalogFixtures.copilotSpace();

        assertThat(GitHubCopilotSpaceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void copilotSpaceCollaboratorsPage_shouldEqualItsBuilderCopy() {
        final GitHubCopilotSpaceCollaboratorsPage fixture =
                CopilotSpacesCatalogFixtures.copilotSpaceCollaboratorsPage();

        assertThat(GitHubCopilotSpaceCollaboratorsPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotSpaceResource_shouldEqualItsBuilderCopy() {
        final GitHubCopilotSpaceResource fixture = CopilotSpacesCatalogFixtures.copilotSpaceResource();

        assertThat(GitHubCopilotSpaceResourceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void copilotSpaceResourceAttribute_shouldEqualItsBuilderCopy() {
        final GitHubCopilotSpaceResourceAttribute fixture =
                CopilotSpacesCatalogFixtures.copilotSpaceResourceAttribute();

        assertThat(GitHubCopilotSpaceResourceAttributeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotSpaceResourceAttributeInput_shouldEqualItsBuilderCopy() {
        final GitHubCopilotSpaceResourceAttributeInput fixture =
                CopilotSpacesCatalogFixtures.copilotSpaceResourceAttributeInput();

        assertThat(GitHubCopilotSpaceResourceAttributeInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotSpaceResourceAttributeInputMetadata_shouldEqualItsBuilderCopy() {
        final GitHubCopilotSpaceResourceAttributeInputMetadata fixture =
                CopilotSpacesCatalogFixtures.copilotSpaceResourceAttributeInputMetadata();

        assertThat(GitHubCopilotSpaceResourceAttributeInputMetadataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotSpaceResourceAttributeMetadata_shouldEqualItsBuilderCopy() {
        final GitHubCopilotSpaceResourceAttributeMetadata fixture =
                CopilotSpacesCatalogFixtures.copilotSpaceResourceAttributeMetadata();

        assertThat(GitHubCopilotSpaceResourceAttributeMetadataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotSpaceResourcesPage_shouldEqualItsBuilderCopy() {
        final GitHubCopilotSpaceResourcesPage fixture = CopilotSpacesCatalogFixtures.copilotSpaceResourcesPage();

        assertThat(GitHubCopilotSpaceResourcesPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotSpaceTeamCollaborator_shouldEqualItsBuilderCopy() {
        final GitHubCopilotSpaceTeamCollaborator fixture = CopilotSpacesCatalogFixtures.copilotSpaceTeamCollaborator();

        assertThat(GitHubCopilotSpaceTeamCollaboratorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotSpaceUserCollaborator_shouldEqualItsBuilderCopy() {
        final GitHubCopilotSpaceUserCollaborator fixture = CopilotSpacesCatalogFixtures.copilotSpaceUserCollaborator();

        assertThat(GitHubCopilotSpaceUserCollaboratorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotSpacesPage_shouldEqualItsBuilderCopy() {
        final GitHubCopilotSpacesPage fixture = CopilotSpacesCatalogFixtures.copilotSpacesPage();

        assertThat(GitHubCopilotSpacesPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createForOrgPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateForOrgPayload fixture = CopilotSpacesCatalogFixtures.createForOrgPayload();

        assertThat(GitHubCreateForOrgPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createForUserPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateForUserPayload fixture = CopilotSpacesCatalogFixtures.createForUserPayload();

        assertThat(GitHubCreateForUserPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createResourcePayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateResourcePayload fixture = CopilotSpacesCatalogFixtures.createResourcePayload();

        assertThat(GitHubCreateResourcePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateCollaboratorPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateCollaboratorPayload fixture = CopilotSpacesCatalogFixtures.updateCollaboratorPayload();

        assertThat(GitHubUpdateCollaboratorPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateForOrgPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateForOrgPayload fixture = CopilotSpacesCatalogFixtures.updateForOrgPayload();

        assertThat(GitHubUpdateForOrgPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateForUserPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateForUserPayload fixture = CopilotSpacesCatalogFixtures.updateForUserPayload();

        assertThat(GitHubUpdateForUserPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateResourcePayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateResourcePayload fixture = CopilotSpacesCatalogFixtures.updateResourcePayload();

        assertThat(GitHubUpdateResourcePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
