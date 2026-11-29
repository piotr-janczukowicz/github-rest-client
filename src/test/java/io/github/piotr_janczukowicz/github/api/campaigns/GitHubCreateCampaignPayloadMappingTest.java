package io.github.piotr_janczukowicz.github.api.campaigns;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCreateCampaignPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutContactLink_whenItIsNull() {
        final GitHubCreateCampaignPayload value = GitHubCreateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.createCampaignPayload())
                .contactLink(null)
                .build();
        final JsonNode expected = tree("create-campaign-payload-contact-link-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenContactLinkIsAbsent() {
        final GitHubCreateCampaignPayload decoded =
                decode("create-campaign-payload-contact-link-absent.json", GitHubCreateCampaignPayload.class);

        assertThat(decoded.contactLink()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenContactLinkIsOfNull() {
        final GitHubCreateCampaignPayload value = GitHubCreateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.createCampaignPayload())
                .contactLink(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-campaign-payload-contact-link-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenContactLinkIsJsonNull() {
        final GitHubCreateCampaignPayload decoded =
                decode("create-campaign-payload-contact-link-null.json", GitHubCreateCampaignPayload.class);

        assertThat(decoded.contactLink()).isEqualTo(OptionalNull.ofNull());
    }
}
