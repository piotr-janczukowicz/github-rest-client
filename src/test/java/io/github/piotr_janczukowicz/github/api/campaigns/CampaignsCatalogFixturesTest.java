package io.github.piotr_janczukowicz.github.api.campaigns;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CampaignsCatalogFixturesTest {

    @Test
    void campaignSummary_shouldEqualItsBuilderCopy() {
        final GitHubCampaignSummary fixture = CampaignsCatalogFixtures.campaignSummary();

        assertThat(GitHubCampaignSummaryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void campaignSummaryAlertStats_shouldEqualItsBuilderCopy() {
        final GitHubCampaignSummaryAlertStats fixture = CampaignsCatalogFixtures.campaignSummaryAlertStats();

        assertThat(GitHubCampaignSummaryAlertStatsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createCampaignCodeScanningAlert_shouldEqualItsBuilderCopy() {
        final GitHubCreateCampaignCodeScanningAlert fixture =
                CampaignsCatalogFixtures.createCampaignCodeScanningAlert();

        assertThat(GitHubCreateCampaignCodeScanningAlertBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createCampaignPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateCampaignPayload fixture = CampaignsCatalogFixtures.createCampaignPayload();

        assertThat(GitHubCreateCampaignPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createCampaignSecretScanningAlert_shouldEqualItsBuilderCopy() {
        final GitHubCreateCampaignSecretScanningAlert fixture =
                CampaignsCatalogFixtures.createCampaignSecretScanningAlert();

        assertThat(GitHubCreateCampaignSecretScanningAlertBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listOrgCampaignsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListOrgCampaignsFilter fixture = CampaignsCatalogFixtures.listOrgCampaignsFilter();

        assertThat(GitHubListOrgCampaignsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateCampaignPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateCampaignPayload fixture = CampaignsCatalogFixtures.updateCampaignPayload();

        assertThat(GitHubUpdateCampaignPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
