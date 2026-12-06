package io.github.piotr_janczukowicz.github.api.copilotspaces;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CopilotSpacesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAddCollaboratorForOrgPayloadIsCopied() {
        final GitHubAddCollaboratorForOrgPayload fixture = CopilotSpacesCatalogFixtures.addCollaboratorForOrgPayload();

        assertThat(GitHubAddCollaboratorForOrgPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddCollaboratorForUserPayloadIsCopied() {
        final GitHubAddCollaboratorForUserPayload fixture =
                CopilotSpacesCatalogFixtures.addCollaboratorForUserPayload();

        assertThat(GitHubAddCollaboratorForUserPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotSpaceIsCopied() {
        final GitHubCopilotSpace fixture = CopilotSpacesCatalogFixtures.copilotSpace();

        assertThat(GitHubCopilotSpaceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotSpaceCollaboratorsPageIsCopied() {
        final GitHubCopilotSpaceCollaboratorsPage fixture =
                CopilotSpacesCatalogFixtures.copilotSpaceCollaboratorsPage();

        assertThat(GitHubCopilotSpaceCollaboratorsPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotSpaceResourceIsCopied() {
        final GitHubCopilotSpaceResource fixture = CopilotSpacesCatalogFixtures.copilotSpaceResource();

        assertThat(GitHubCopilotSpaceResourceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotSpaceResourceAttributeIsCopied() {
        final GitHubCopilotSpaceResourceAttribute fixture =
                CopilotSpacesCatalogFixtures.copilotSpaceResourceAttribute();

        assertThat(GitHubCopilotSpaceResourceAttributeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotSpaceResourceAttributeInputIsCopied() {
        final GitHubCopilotSpaceResourceAttributeInput fixture =
                CopilotSpacesCatalogFixtures.copilotSpaceResourceAttributeInput();

        assertThat(GitHubCopilotSpaceResourceAttributeInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotSpaceResourceAttributeInputMetadataIsCopied() {
        final GitHubCopilotSpaceResourceAttributeInputMetadata fixture =
                CopilotSpacesCatalogFixtures.copilotSpaceResourceAttributeInputMetadata();

        assertThat(GitHubCopilotSpaceResourceAttributeInputMetadataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotSpaceResourceAttributeMetadataIsCopied() {
        final GitHubCopilotSpaceResourceAttributeMetadata fixture =
                CopilotSpacesCatalogFixtures.copilotSpaceResourceAttributeMetadata();

        assertThat(GitHubCopilotSpaceResourceAttributeMetadataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotSpaceResourcesPageIsCopied() {
        final GitHubCopilotSpaceResourcesPage fixture = CopilotSpacesCatalogFixtures.copilotSpaceResourcesPage();

        assertThat(GitHubCopilotSpaceResourcesPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotSpaceTeamCollaboratorIsCopied() {
        final GitHubCopilotSpaceTeamCollaborator fixture = CopilotSpacesCatalogFixtures.copilotSpaceTeamCollaborator();

        assertThat(GitHubCopilotSpaceTeamCollaboratorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotSpaceUserCollaboratorIsCopied() {
        final GitHubCopilotSpaceUserCollaborator fixture = CopilotSpacesCatalogFixtures.copilotSpaceUserCollaborator();

        assertThat(GitHubCopilotSpaceUserCollaboratorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotSpacesPageIsCopied() {
        final GitHubCopilotSpacesPage fixture = CopilotSpacesCatalogFixtures.copilotSpacesPage();

        assertThat(GitHubCopilotSpacesPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCopilotSpaceForOrgPayloadIsCopied() {
        final GitHubCreateCopilotSpaceForOrgPayload fixture =
                CopilotSpacesCatalogFixtures.createCopilotSpaceForOrgPayload();

        assertThat(GitHubCreateCopilotSpaceForOrgPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCopilotSpaceForUserPayloadIsCopied() {
        final GitHubCreateCopilotSpaceForUserPayload fixture =
                CopilotSpacesCatalogFixtures.createCopilotSpaceForUserPayload();

        assertThat(GitHubCreateCopilotSpaceForUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateResourcePayloadIsCopied() {
        final GitHubCreateResourcePayload fixture = CopilotSpacesCatalogFixtures.createResourcePayload();

        assertThat(GitHubCreateResourcePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateCollaboratorPayloadIsCopied() {
        final GitHubUpdateCollaboratorPayload fixture = CopilotSpacesCatalogFixtures.updateCollaboratorPayload();

        assertThat(GitHubUpdateCollaboratorPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateCopilotSpaceForOrgPayloadIsCopied() {
        final GitHubUpdateCopilotSpaceForOrgPayload fixture =
                CopilotSpacesCatalogFixtures.updateCopilotSpaceForOrgPayload();

        assertThat(GitHubUpdateCopilotSpaceForOrgPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateCopilotSpaceForUserPayloadIsCopied() {
        final GitHubUpdateCopilotSpaceForUserPayload fixture =
                CopilotSpacesCatalogFixtures.updateCopilotSpaceForUserPayload();

        assertThat(GitHubUpdateCopilotSpaceForUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateResourcePayloadIsCopied() {
        final GitHubUpdateResourcePayload fixture = CopilotSpacesCatalogFixtures.updateResourcePayload();

        assertThat(GitHubUpdateResourcePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
