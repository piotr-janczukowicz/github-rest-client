package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;

public final class EnterpriseTeamsCatalogFixtures {

    private EnterpriseTeamsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubBulkAddEnterpriseTeamMembershipsPayload bulkAddEnterpriseTeamMembershipsPayload() {
        return GitHubBulkAddEnterpriseTeamMembershipsPayloadBuilder.builder()
                .usernames(List.of("username"))
                .build();
    }

    public static GitHubBulkAddEnterpriseTeamOrganizationsPayload bulkAddEnterpriseTeamOrganizationsPayload() {
        return GitHubBulkAddEnterpriseTeamOrganizationsPayloadBuilder.builder()
                .organizationSlugs(List.of("organization_slug"))
                .build();
    }

    public static GitHubBulkRemoveEnterpriseTeamMembershipsPayload bulkRemoveEnterpriseTeamMembershipsPayload() {
        return GitHubBulkRemoveEnterpriseTeamMembershipsPayloadBuilder.builder()
                .usernames(List.of("username"))
                .build();
    }

    public static GitHubBulkRemoveEnterpriseTeamOrganizationsPayload bulkRemoveEnterpriseTeamOrganizationsPayload() {
        return GitHubBulkRemoveEnterpriseTeamOrganizationsPayloadBuilder.builder()
                .organizationSlugs(List.of("organization_slug"))
                .build();
    }

    public static GitHubCreateEnterpriseTeamPayload createEnterpriseTeamPayload() {
        return GitHubCreateEnterpriseTeamPayloadBuilder.builder()
                .name("name")
                .description(OptionalNull.of("description"))
                .syncToOrganizations(GitHubCreateEnterpriseTeamSyncToOrganizations.ALL)
                .organizationSelectionType(GitHubCreateEnterpriseTeamOrganizationSelectionType.DISABLED)
                .groupId(OptionalNull.of("group_id"))
                .notificationSetting(GitHubCreateEnterpriseTeamNotificationSetting.NOTIFICATIONS_ENABLED)
                .build();
    }

    public static GitHubEnterpriseTeamWithMemberCount enterpriseTeamWithMemberCount() {
        return GitHubEnterpriseTeamWithMemberCountBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .description("description")
                .slug("slug")
                .url("url")
                .syncToOrganizations("disabled")
                .organizationSelectionType("selected")
                .groupId("62ab9291-fae2-468e-974b-7e45096d5021")
                .groupName("Justice League")
                .htmlUrl("https://github.com/enterprises/dc/teams/justice-league")
                .membersUrl("members_url")
                .membersCount(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .notificationSetting(GitHubEnterpriseTeamWithMemberCountNotificationSetting.NOTIFICATIONS_ENABLED)
                .build();
    }

    public static GitHubUpdateEnterpriseTeamPayload updateEnterpriseTeamPayload() {
        return GitHubUpdateEnterpriseTeamPayloadBuilder.builder()
                .name(OptionalNull.of("name"))
                .description(OptionalNull.of("description"))
                .syncToOrganizations(GitHubUpdateEnterpriseTeamSyncToOrganizations.ALL)
                .organizationSelectionType(GitHubUpdateEnterpriseTeamOrganizationSelectionType.DISABLED)
                .groupId(OptionalNull.of("group_id"))
                .notificationSetting(GitHubUpdateEnterpriseTeamNotificationSetting.NOTIFICATIONS_ENABLED)
                .build();
    }
}
