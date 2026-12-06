package io.github.piotr_janczukowicz.github.api.campaigns;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;

public final class CampaignsCatalogFixtures {

    private CampaignsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubCampaignSummary campaignSummary() {
        return GitHubCampaignSummaryBuilder.builder()
                .number(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .name("name")
                .description("description")
                .managers(List.of(CommonCatalogFixtures.simpleUser()))
                .teamManagers(List.of(CommonCatalogFixtures.team()))
                .publishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .endsAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .state(GitHubCampaignState.OPEN)
                .contactLink("contact_link")
                .alertStats(campaignSummaryAlertStats())
                .build();
    }

    public static GitHubCampaignSummaryAlertStats campaignSummaryAlertStats() {
        return GitHubCampaignSummaryAlertStatsBuilder.builder()
                .openCount(1)
                .closedCount(1)
                .inProgressCount(1)
                .build();
    }

    public static GitHubCreateCampaignCodeScanningAlert createCampaignCodeScanningAlert() {
        return GitHubCreateCampaignCodeScanningAlertBuilder.builder()
                .repositoryId(3_000_000_000L)
                .alertNumbers(List.of(1))
                .build();
    }

    public static GitHubCreateCampaignPayload createCampaignPayload() {
        return GitHubCreateCampaignPayloadBuilder.builder()
                .name("name")
                .description("description")
                .managers(List.of("manager"))
                .teamManagers(List.of("team_manager"))
                .endsAt(Instant.parse("2026-01-01T00:00:00Z"))
                .contactLink(OptionalNull.of("contact_link"))
                .codeScanningAlerts(OptionalNull.of(List.of(createCampaignCodeScanningAlert())))
                .generateIssues(true)
                .build();
    }

    public static GitHubCreateCampaignSecretScanningAlert createCampaignSecretScanningAlert() {
        return GitHubCreateCampaignSecretScanningAlertBuilder.builder()
                .repositoryId(3_000_000_000L)
                .alertNumbers(List.of(1))
                .build();
    }

    public static GitHubListOrgCampaignsFilter listOrgCampaignsFilter() {
        return GitHubListOrgCampaignsFilterBuilder.builder()
                .direction(GitHubDirection.ASC)
                .state(GitHubCampaignState.OPEN)
                .sort(GitHubListOrgCampaignsSort.CREATED)
                .build();
    }

    public static GitHubUpdateCampaignPayload updateCampaignPayload() {
        return GitHubUpdateCampaignPayloadBuilder.builder()
                .name("name")
                .description("description")
                .managers(List.of("manager"))
                .teamManagers(List.of("team_manager"))
                .endsAt(Instant.parse("2026-01-01T00:00:00Z"))
                .contactLink(OptionalNull.of("contact_link"))
                .state(GitHubCampaignState.OPEN)
                .build();
    }
}
