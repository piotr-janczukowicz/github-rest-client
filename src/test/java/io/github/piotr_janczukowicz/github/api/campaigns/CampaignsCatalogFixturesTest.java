package io.github.piotr_janczukowicz.github.api.campaigns;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CampaignsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCampaignSummaryIsCopied() {
        final GitHubCampaignSummary fixture = CampaignsCatalogFixtures.campaignSummary();

        assertThat(GitHubCampaignSummaryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCampaignSummaryAlertStatsIsCopied() {
        final GitHubCampaignSummaryAlertStats fixture = CampaignsCatalogFixtures.campaignSummaryAlertStats();

        assertThat(GitHubCampaignSummaryAlertStatsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCampaignCodeScanningAlertIsCopied() {
        final GitHubCreateCampaignCodeScanningAlert fixture =
                CampaignsCatalogFixtures.createCampaignCodeScanningAlert();

        assertThat(GitHubCreateCampaignCodeScanningAlertBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCampaignPayloadIsCopied() {
        final GitHubCreateCampaignPayload fixture = CampaignsCatalogFixtures.createCampaignPayload();

        assertThat(GitHubCreateCampaignPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCampaignSecretScanningAlertIsCopied() {
        final GitHubCreateCampaignSecretScanningAlert fixture =
                CampaignsCatalogFixtures.createCampaignSecretScanningAlert();

        assertThat(GitHubCreateCampaignSecretScanningAlertBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListOrgCampaignsFilterIsCopied() {
        final GitHubListOrgCampaignsFilter fixture = CampaignsCatalogFixtures.listOrgCampaignsFilter();

        assertThat(GitHubListOrgCampaignsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateCampaignPayloadIsCopied() {
        final GitHubUpdateCampaignPayload fixture = CampaignsCatalogFixtures.updateCampaignPayload();

        assertThat(GitHubUpdateCampaignPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
