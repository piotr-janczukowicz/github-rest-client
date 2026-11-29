package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateHostedRunnerForEnterprisePayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutImageVersion_whenItIsNull() {
        final GitHubUpdateHostedRunnerForEnterprisePayload value =
                GitHubUpdateHostedRunnerForEnterprisePayloadBuilder.builder(
                                ActionsCatalogFixtures.updateHostedRunnerForEnterprisePayload())
                        .imageVersion(null)
                        .build();
        final JsonNode expected = tree("update-hosted-runner-for-enterprise-payload-image-version-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenImageVersionIsAbsent() {
        final GitHubUpdateHostedRunnerForEnterprisePayload decoded = decode(
                "update-hosted-runner-for-enterprise-payload-image-version-absent.json",
                GitHubUpdateHostedRunnerForEnterprisePayload.class);

        assertThat(decoded.imageVersion()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenImageVersionIsOfNull() {
        final GitHubUpdateHostedRunnerForEnterprisePayload value =
                GitHubUpdateHostedRunnerForEnterprisePayloadBuilder.builder(
                                ActionsCatalogFixtures.updateHostedRunnerForEnterprisePayload())
                        .imageVersion(OptionalNull.ofNull())
                        .build();
        final JsonNode expected = tree("update-hosted-runner-for-enterprise-payload-image-version-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenImageVersionIsJsonNull() {
        final GitHubUpdateHostedRunnerForEnterprisePayload decoded = decode(
                "update-hosted-runner-for-enterprise-payload-image-version-null.json",
                GitHubUpdateHostedRunnerForEnterprisePayload.class);

        assertThat(decoded.imageVersion()).isEqualTo(OptionalNull.ofNull());
    }
}
