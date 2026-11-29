package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateSelfHostedRunnerGroupForOrgPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutNetworkConfigurationId_whenItIsNull() {
        final GitHubUpdateSelfHostedRunnerGroupForOrgPayload value =
                GitHubUpdateSelfHostedRunnerGroupForOrgPayloadBuilder.builder(
                                ActionsCatalogFixtures.updateSelfHostedRunnerGroupForOrgPayload())
                        .networkConfigurationId(null)
                        .build();
        final JsonNode expected =
                tree("update-self-hosted-runner-group-for-org-payload-network-configuration-id-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenNetworkConfigurationIdIsAbsent() {
        final GitHubUpdateSelfHostedRunnerGroupForOrgPayload decoded = decode(
                "update-self-hosted-runner-group-for-org-payload-network-configuration-id-absent.json",
                GitHubUpdateSelfHostedRunnerGroupForOrgPayload.class);

        assertThat(decoded.networkConfigurationId()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenNetworkConfigurationIdIsOfNull() {
        final GitHubUpdateSelfHostedRunnerGroupForOrgPayload value =
                GitHubUpdateSelfHostedRunnerGroupForOrgPayloadBuilder.builder(
                                ActionsCatalogFixtures.updateSelfHostedRunnerGroupForOrgPayload())
                        .networkConfigurationId(OptionalNull.ofNull())
                        .build();
        final JsonNode expected =
                tree("update-self-hosted-runner-group-for-org-payload-network-configuration-id-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenNetworkConfigurationIdIsJsonNull() {
        final GitHubUpdateSelfHostedRunnerGroupForOrgPayload decoded = decode(
                "update-self-hosted-runner-group-for-org-payload-network-configuration-id-null.json",
                GitHubUpdateSelfHostedRunnerGroupForOrgPayload.class);

        assertThat(decoded.networkConfigurationId()).isEqualTo(OptionalNull.ofNull());
    }
}
