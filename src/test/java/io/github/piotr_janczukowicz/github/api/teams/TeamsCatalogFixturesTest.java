package io.github.piotr_janczukowicz.github.api.teams;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class TeamsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrUpdateIdpGroupConnectionsInOrgGroupIsCopied() {
        final GitHubCreateOrUpdateIdpGroupConnectionsInOrgGroup fixture =
                TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsInOrgGroup();

        assertThat(GitHubCreateOrUpdateIdpGroupConnectionsInOrgGroupBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrUpdateIdpGroupConnectionsInOrgPayloadIsCopied() {
        final GitHubCreateOrUpdateIdpGroupConnectionsInOrgPayload fixture =
                TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsInOrgPayload();

        assertThat(GitHubCreateOrUpdateIdpGroupConnectionsInOrgPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrUpdateIdpGroupConnectionsLegacyGroupIsCopied() {
        final GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroup fixture =
                TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsLegacyGroup();

        assertThat(GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroupBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrUpdateIdpGroupConnectionsLegacyPayloadIsCopied() {
        final GitHubCreateOrUpdateIdpGroupConnectionsLegacyPayload fixture =
                TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsLegacyPayload();

        assertThat(GitHubCreateOrUpdateIdpGroupConnectionsLegacyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateTeamPayloadIsCopied() {
        final GitHubCreateTeamPayload fixture = TeamsCatalogFixtures.createTeamPayload();

        assertThat(GitHubCreateTeamPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenExternalGroupIsCopied() {
        final GitHubExternalGroup fixture = TeamsCatalogFixtures.externalGroup();

        assertThat(GitHubExternalGroupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenExternalGroupMemberIsCopied() {
        final GitHubExternalGroupMember fixture = TeamsCatalogFixtures.externalGroupMember();

        assertThat(GitHubExternalGroupMemberBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenExternalGroupTeamIsCopied() {
        final GitHubExternalGroupTeam fixture = TeamsCatalogFixtures.externalGroupTeam();

        assertThat(GitHubExternalGroupTeamBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenExternalGroupsIsCopied() {
        final GitHubExternalGroups fixture = TeamsCatalogFixtures.externalGroups();

        assertThat(GitHubExternalGroupsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenExternalGroupsGroupIsCopied() {
        final GitHubExternalGroupsGroup fixture = TeamsCatalogFixtures.externalGroupsGroup();

        assertThat(GitHubExternalGroupsGroupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupMappingIsCopied() {
        final GitHubGroupMapping fixture = TeamsCatalogFixtures.groupMapping();

        assertThat(GitHubGroupMappingBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupMappingGroupIsCopied() {
        final GitHubGroupMappingGroup fixture = TeamsCatalogFixtures.groupMappingGroup();

        assertThat(GitHubGroupMappingGroupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLinkExternalIdpGroupToTeamForOrgPayloadIsCopied() {
        final GitHubLinkExternalIdpGroupToTeamForOrgPayload fixture =
                TeamsCatalogFixtures.linkExternalIdpGroupToTeamForOrgPayload();

        assertThat(GitHubLinkExternalIdpGroupToTeamForOrgPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListExternalIdpGroupsForOrgFilterIsCopied() {
        final GitHubListExternalIdpGroupsForOrgFilter fixture =
                TeamsCatalogFixtures.listExternalIdpGroupsForOrgFilter();

        assertThat(GitHubListExternalIdpGroupsForOrgFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListIdpGroupsForOrgFilterIsCopied() {
        final GitHubListIdpGroupsForOrgFilter fixture = TeamsCatalogFixtures.listIdpGroupsForOrgFilter();

        assertThat(GitHubListIdpGroupsForOrgFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListTeamMembersFilterIsCopied() {
        final GitHubListTeamMembersFilter fixture = TeamsCatalogFixtures.listTeamMembersFilter();

        assertThat(GitHubListTeamMembersFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListTeamsFilterIsCopied() {
        final GitHubListTeamsFilter fixture = TeamsCatalogFixtures.listTeamsFilter();

        assertThat(GitHubListTeamsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTeamFullIsCopied() {
        final GitHubTeamFull fixture = TeamsCatalogFixtures.teamFull();

        assertThat(GitHubTeamFullBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTeamMemberIsCopied() {
        final GitHubTeamMember fixture = TeamsCatalogFixtures.teamMember();

        assertThat(GitHubTeamMemberBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTeamMembershipIsCopied() {
        final GitHubTeamMembership fixture = TeamsCatalogFixtures.teamMembership();

        assertThat(GitHubTeamMembershipBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTeamOrganizationIsCopied() {
        final GitHubTeamOrganization fixture = TeamsCatalogFixtures.teamOrganization();

        assertThat(GitHubTeamOrganizationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTeamRepositoryIsCopied() {
        final GitHubTeamRepository fixture = TeamsCatalogFixtures.teamRepository();

        assertThat(GitHubTeamRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTeamRepositoryPermissionsIsCopied() {
        final GitHubTeamRepositoryPermissions fixture = TeamsCatalogFixtures.teamRepositoryPermissions();

        assertThat(GitHubTeamRepositoryPermissionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateTeamLegacyPayloadIsCopied() {
        final GitHubUpdateTeamLegacyPayload fixture = TeamsCatalogFixtures.updateTeamLegacyPayload();

        assertThat(GitHubUpdateTeamLegacyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateTeamPayloadIsCopied() {
        final GitHubUpdateTeamPayload fixture = TeamsCatalogFixtures.updateTeamPayload();

        assertThat(GitHubUpdateTeamPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpsertTeamMembershipPayloadIsCopied() {
        final GitHubUpsertTeamMembershipPayload fixture = TeamsCatalogFixtures.upsertTeamMembershipPayload();

        assertThat(GitHubUpsertTeamMembershipPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpsertTeamRepositoryPermissionLegacyPayloadIsCopied() {
        final GitHubUpsertTeamRepositoryPermissionLegacyPayload fixture =
                TeamsCatalogFixtures.upsertTeamRepositoryPermissionLegacyPayload();

        assertThat(GitHubUpsertTeamRepositoryPermissionLegacyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpsertTeamRepositoryPermissionPayloadIsCopied() {
        final GitHubUpsertTeamRepositoryPermissionPayload fixture =
                TeamsCatalogFixtures.upsertTeamRepositoryPermissionPayload();

        assertThat(GitHubUpsertTeamRepositoryPermissionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
