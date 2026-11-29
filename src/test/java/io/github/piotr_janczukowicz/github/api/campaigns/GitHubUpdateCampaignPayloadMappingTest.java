package io.github.piotr_janczukowicz.github.api.campaigns;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateCampaignPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutContactLink_whenItIsNull() {
        final GitHubUpdateCampaignPayload value = GitHubUpdateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.updateCampaignPayload())
                .contactLink(null)
                .build();
        final JsonNode expected = tree("update-campaign-payload-contact-link-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenContactLinkIsAbsent() {
        final GitHubUpdateCampaignPayload decoded =
                decode("update-campaign-payload-contact-link-absent.json", GitHubUpdateCampaignPayload.class);

        assertThat(decoded.contactLink()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenContactLinkIsOfNull() {
        final GitHubUpdateCampaignPayload value = GitHubUpdateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.updateCampaignPayload())
                .contactLink(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-campaign-payload-contact-link-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenContactLinkIsJsonNull() {
        final GitHubUpdateCampaignPayload decoded =
                decode("update-campaign-payload-contact-link-null.json", GitHubUpdateCampaignPayload.class);

        assertThat(decoded.contactLink()).isEqualTo(OptionalNull.ofNull());
    }
}
