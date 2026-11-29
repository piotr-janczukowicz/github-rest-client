package io.github.piotr_janczukowicz.github.api.teams;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class TeamsCatalogFixturesTest {

    @Test
    void createOrUpdateIdpGroupConnectionsInOrgGroup_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrUpdateIdpGroupConnectionsInOrgGroup fixture =
                TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsInOrgGroup();

        assertThat(GitHubCreateOrUpdateIdpGroupConnectionsInOrgGroupBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrUpdateIdpGroupConnectionsInOrgPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrUpdateIdpGroupConnectionsInOrgPayload fixture =
                TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsInOrgPayload();

        assertThat(GitHubCreateOrUpdateIdpGroupConnectionsInOrgPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrUpdateIdpGroupConnectionsLegacyGroup_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroup fixture =
                TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsLegacyGroup();

        assertThat(GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroupBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrUpdateIdpGroupConnectionsLegacyPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrUpdateIdpGroupConnectionsLegacyPayload fixture =
                TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsLegacyPayload();

        assertThat(GitHubCreateOrUpdateIdpGroupConnectionsLegacyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createTeamPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateTeamPayload fixture = TeamsCatalogFixtures.createTeamPayload();

        assertThat(GitHubCreateTeamPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void externalGroup_shouldEqualItsBuilderCopy() {
        final GitHubExternalGroup fixture = TeamsCatalogFixtures.externalGroup();

        assertThat(GitHubExternalGroupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void externalGroupMember_shouldEqualItsBuilderCopy() {
        final GitHubExternalGroupMember fixture = TeamsCatalogFixtures.externalGroupMember();

        assertThat(GitHubExternalGroupMemberBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void externalGroupTeam_shouldEqualItsBuilderCopy() {
        final GitHubExternalGroupTeam fixture = TeamsCatalogFixtures.externalGroupTeam();

        assertThat(GitHubExternalGroupTeamBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void externalGroups_shouldEqualItsBuilderCopy() {
        final GitHubExternalGroups fixture = TeamsCatalogFixtures.externalGroups();

        assertThat(GitHubExternalGroupsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void externalGroupsGroup_shouldEqualItsBuilderCopy() {
        final GitHubExternalGroupsGroup fixture = TeamsCatalogFixtures.externalGroupsGroup();

        assertThat(GitHubExternalGroupsGroupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void groupMapping_shouldEqualItsBuilderCopy() {
        final GitHubGroupMapping fixture = TeamsCatalogFixtures.groupMapping();

        assertThat(GitHubGroupMappingBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void groupMappingGroup_shouldEqualItsBuilderCopy() {
        final GitHubGroupMappingGroup fixture = TeamsCatalogFixtures.groupMappingGroup();

        assertThat(GitHubGroupMappingGroupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void linkExternalIdpGroupToTeamForOrgPayload_shouldEqualItsBuilderCopy() {
        final GitHubLinkExternalIdpGroupToTeamForOrgPayload fixture =
                TeamsCatalogFixtures.linkExternalIdpGroupToTeamForOrgPayload();

        assertThat(GitHubLinkExternalIdpGroupToTeamForOrgPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listExternalIdpGroupsForOrgFilter_shouldEqualItsBuilderCopy() {
        final GitHubListExternalIdpGroupsForOrgFilter fixture =
                TeamsCatalogFixtures.listExternalIdpGroupsForOrgFilter();

        assertThat(GitHubListExternalIdpGroupsForOrgFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listIdpGroupsForOrgFilter_shouldEqualItsBuilderCopy() {
        final GitHubListIdpGroupsForOrgFilter fixture = TeamsCatalogFixtures.listIdpGroupsForOrgFilter();

        assertThat(GitHubListIdpGroupsForOrgFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listTeamMembersFilter_shouldEqualItsBuilderCopy() {
        final GitHubListTeamMembersFilter fixture = TeamsCatalogFixtures.listTeamMembersFilter();

        assertThat(GitHubListTeamMembersFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listTeamsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListTeamsFilter fixture = TeamsCatalogFixtures.listTeamsFilter();

        assertThat(GitHubListTeamsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void teamFull_shouldEqualItsBuilderCopy() {
        final GitHubTeamFull fixture = TeamsCatalogFixtures.teamFull();

        assertThat(GitHubTeamFullBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void teamMember_shouldEqualItsBuilderCopy() {
        final GitHubTeamMember fixture = TeamsCatalogFixtures.teamMember();

        assertThat(GitHubTeamMemberBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void teamMembership_shouldEqualItsBuilderCopy() {
        final GitHubTeamMembership fixture = TeamsCatalogFixtures.teamMembership();

        assertThat(GitHubTeamMembershipBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void teamOrganization_shouldEqualItsBuilderCopy() {
        final GitHubTeamOrganization fixture = TeamsCatalogFixtures.teamOrganization();

        assertThat(GitHubTeamOrganizationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void teamRepository_shouldEqualItsBuilderCopy() {
        final GitHubTeamRepository fixture = TeamsCatalogFixtures.teamRepository();

        assertThat(GitHubTeamRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void teamRepositoryPermissions_shouldEqualItsBuilderCopy() {
        final GitHubTeamRepositoryPermissions fixture = TeamsCatalogFixtures.teamRepositoryPermissions();

        assertThat(GitHubTeamRepositoryPermissionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateTeamLegacyPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateTeamLegacyPayload fixture = TeamsCatalogFixtures.updateTeamLegacyPayload();

        assertThat(GitHubUpdateTeamLegacyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateTeamPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateTeamPayload fixture = TeamsCatalogFixtures.updateTeamPayload();

        assertThat(GitHubUpdateTeamPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void upsertTeamMembershipPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpsertTeamMembershipPayload fixture = TeamsCatalogFixtures.upsertTeamMembershipPayload();

        assertThat(GitHubUpsertTeamMembershipPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void upsertTeamRepositoryPermissionLegacyPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpsertTeamRepositoryPermissionLegacyPayload fixture =
                TeamsCatalogFixtures.upsertTeamRepositoryPermissionLegacyPayload();

        assertThat(GitHubUpsertTeamRepositoryPermissionLegacyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void upsertTeamRepositoryPermissionPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpsertTeamRepositoryPermissionPayload fixture =
                TeamsCatalogFixtures.upsertTeamRepositoryPermissionPayload();

        assertThat(GitHubUpsertTeamRepositoryPermissionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
