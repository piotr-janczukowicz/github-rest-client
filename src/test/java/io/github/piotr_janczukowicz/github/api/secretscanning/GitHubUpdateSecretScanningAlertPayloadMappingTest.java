package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateSecretScanningAlertPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutResolution_whenItIsNull() {
        final GitHubUpdateSecretScanningAlertPayload value = GitHubUpdateSecretScanningAlertPayloadBuilder.builder(
                        SecretScanningCatalogFixtures.updateSecretScanningAlertPayload())
                .resolution(null)
                .build();
        final JsonNode expected = tree("update-secret-scanning-alert-payload-resolution-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenResolutionIsAbsent() {
        final GitHubUpdateSecretScanningAlertPayload decoded = decode(
                "update-secret-scanning-alert-payload-resolution-absent.json",
                GitHubUpdateSecretScanningAlertPayload.class);

        assertThat(decoded.resolution()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenResolutionIsOfNull() {
        final GitHubUpdateSecretScanningAlertPayload value = GitHubUpdateSecretScanningAlertPayloadBuilder.builder(
                        SecretScanningCatalogFixtures.updateSecretScanningAlertPayload())
                .resolution(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-secret-scanning-alert-payload-resolution-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenResolutionIsJsonNull() {
        final GitHubUpdateSecretScanningAlertPayload decoded = decode(
                "update-secret-scanning-alert-payload-resolution-null.json",
                GitHubUpdateSecretScanningAlertPayload.class);

        assertThat(decoded.resolution()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutResolutionComment_whenItIsNull() {
        final GitHubUpdateSecretScanningAlertPayload value = GitHubUpdateSecretScanningAlertPayloadBuilder.builder(
                        SecretScanningCatalogFixtures.updateSecretScanningAlertPayload())
                .resolutionComment(null)
                .build();
        final JsonNode expected = tree("update-secret-scanning-alert-payload-resolution-comment-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenResolutionCommentIsAbsent() {
        final GitHubUpdateSecretScanningAlertPayload decoded = decode(
                "update-secret-scanning-alert-payload-resolution-comment-absent.json",
                GitHubUpdateSecretScanningAlertPayload.class);

        assertThat(decoded.resolutionComment()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenResolutionCommentIsOfNull() {
        final GitHubUpdateSecretScanningAlertPayload value = GitHubUpdateSecretScanningAlertPayloadBuilder.builder(
                        SecretScanningCatalogFixtures.updateSecretScanningAlertPayload())
                .resolutionComment(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-secret-scanning-alert-payload-resolution-comment-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenResolutionCommentIsJsonNull() {
        final GitHubUpdateSecretScanningAlertPayload decoded = decode(
                "update-secret-scanning-alert-payload-resolution-comment-null.json",
                GitHubUpdateSecretScanningAlertPayload.class);

        assertThat(decoded.resolutionComment()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutAssignee_whenItIsNull() {
        final GitHubUpdateSecretScanningAlertPayload value = GitHubUpdateSecretScanningAlertPayloadBuilder.builder(
                        SecretScanningCatalogFixtures.updateSecretScanningAlertPayload())
                .assignee(null)
                .build();
        final JsonNode expected = tree("update-secret-scanning-alert-payload-assignee-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenAssigneeIsAbsent() {
        final GitHubUpdateSecretScanningAlertPayload decoded = decode(
                "update-secret-scanning-alert-payload-assignee-absent.json",
                GitHubUpdateSecretScanningAlertPayload.class);

        assertThat(decoded.assignee()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenAssigneeIsOfNull() {
        final GitHubUpdateSecretScanningAlertPayload value = GitHubUpdateSecretScanningAlertPayloadBuilder.builder(
                        SecretScanningCatalogFixtures.updateSecretScanningAlertPayload())
                .assignee(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-secret-scanning-alert-payload-assignee-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenAssigneeIsJsonNull() {
        final GitHubUpdateSecretScanningAlertPayload decoded = decode(
                "update-secret-scanning-alert-payload-assignee-null.json",
                GitHubUpdateSecretScanningAlertPayload.class);

        assertThat(decoded.assignee()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutValidity_whenItIsNull() {
        final GitHubUpdateSecretScanningAlertPayload value = GitHubUpdateSecretScanningAlertPayloadBuilder.builder(
                        SecretScanningCatalogFixtures.updateSecretScanningAlertPayload())
                .validity(null)
                .build();
        final JsonNode expected = tree("update-secret-scanning-alert-payload-validity-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenValidityIsAbsent() {
        final GitHubUpdateSecretScanningAlertPayload decoded = decode(
                "update-secret-scanning-alert-payload-validity-absent.json",
                GitHubUpdateSecretScanningAlertPayload.class);

        assertThat(decoded.validity()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenValidityIsOfNull() {
        final GitHubUpdateSecretScanningAlertPayload value = GitHubUpdateSecretScanningAlertPayloadBuilder.builder(
                        SecretScanningCatalogFixtures.updateSecretScanningAlertPayload())
                .validity(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-secret-scanning-alert-payload-validity-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenValidityIsJsonNull() {
        final GitHubUpdateSecretScanningAlertPayload decoded = decode(
                "update-secret-scanning-alert-payload-validity-null.json",
                GitHubUpdateSecretScanningAlertPayload.class);

        assertThat(decoded.validity()).isEqualTo(OptionalNull.ofNull());
    }
}
