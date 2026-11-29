package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdatePublicMonitoringAlertForEnterprisePayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutResolution_whenItIsNull() {
        final GitHubUpdatePublicMonitoringAlertForEnterprisePayload value =
                GitHubUpdatePublicMonitoringAlertForEnterprisePayloadBuilder.builder(
                                SecretScanningCatalogFixtures.updatePublicMonitoringAlertForEnterprisePayload())
                        .resolution(null)
                        .build();
        final JsonNode expected = tree("update-public-monitoring-alert-for-enterprise-payload-resolution-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenResolutionIsAbsent() {
        final GitHubUpdatePublicMonitoringAlertForEnterprisePayload decoded = decode(
                "update-public-monitoring-alert-for-enterprise-payload-resolution-absent.json",
                GitHubUpdatePublicMonitoringAlertForEnterprisePayload.class);

        assertThat(decoded.resolution()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenResolutionIsOfNull() {
        final GitHubUpdatePublicMonitoringAlertForEnterprisePayload value =
                GitHubUpdatePublicMonitoringAlertForEnterprisePayloadBuilder.builder(
                                SecretScanningCatalogFixtures.updatePublicMonitoringAlertForEnterprisePayload())
                        .resolution(OptionalNull.ofNull())
                        .build();
        final JsonNode expected = tree("update-public-monitoring-alert-for-enterprise-payload-resolution-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenResolutionIsJsonNull() {
        final GitHubUpdatePublicMonitoringAlertForEnterprisePayload decoded = decode(
                "update-public-monitoring-alert-for-enterprise-payload-resolution-null.json",
                GitHubUpdatePublicMonitoringAlertForEnterprisePayload.class);

        assertThat(decoded.resolution()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutResolutionComment_whenItIsNull() {
        final GitHubUpdatePublicMonitoringAlertForEnterprisePayload value =
                GitHubUpdatePublicMonitoringAlertForEnterprisePayloadBuilder.builder(
                                SecretScanningCatalogFixtures.updatePublicMonitoringAlertForEnterprisePayload())
                        .resolutionComment(null)
                        .build();
        final JsonNode expected =
                tree("update-public-monitoring-alert-for-enterprise-payload-resolution-comment-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenResolutionCommentIsAbsent() {
        final GitHubUpdatePublicMonitoringAlertForEnterprisePayload decoded = decode(
                "update-public-monitoring-alert-for-enterprise-payload-resolution-comment-absent.json",
                GitHubUpdatePublicMonitoringAlertForEnterprisePayload.class);

        assertThat(decoded.resolutionComment()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenResolutionCommentIsOfNull() {
        final GitHubUpdatePublicMonitoringAlertForEnterprisePayload value =
                GitHubUpdatePublicMonitoringAlertForEnterprisePayloadBuilder.builder(
                                SecretScanningCatalogFixtures.updatePublicMonitoringAlertForEnterprisePayload())
                        .resolutionComment(OptionalNull.ofNull())
                        .build();
        final JsonNode expected =
                tree("update-public-monitoring-alert-for-enterprise-payload-resolution-comment-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenResolutionCommentIsJsonNull() {
        final GitHubUpdatePublicMonitoringAlertForEnterprisePayload decoded = decode(
                "update-public-monitoring-alert-for-enterprise-payload-resolution-comment-null.json",
                GitHubUpdatePublicMonitoringAlertForEnterprisePayload.class);

        assertThat(decoded.resolutionComment()).isEqualTo(OptionalNull.ofNull());
    }
}
