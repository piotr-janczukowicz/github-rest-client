package io.github.piotr_janczukowicz.github.api.codescanning;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateAlertPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutDismissedReason_whenItIsNull() {
        final GitHubUpdateAlertPayload value = GitHubUpdateAlertPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.updateAlertPayload())
                .dismissedReason(null)
                .build();
        final JsonNode expected = tree("update-alert-payload-dismissed-reason-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenDismissedReasonIsAbsent() {
        final GitHubUpdateAlertPayload decoded =
                decode("update-alert-payload-dismissed-reason-absent.json", GitHubUpdateAlertPayload.class);

        assertThat(decoded.dismissedReason()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenDismissedReasonIsOfNull() {
        final GitHubUpdateAlertPayload value = GitHubUpdateAlertPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.updateAlertPayload())
                .dismissedReason(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-alert-payload-dismissed-reason-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenDismissedReasonIsJsonNull() {
        final GitHubUpdateAlertPayload decoded =
                decode("update-alert-payload-dismissed-reason-null.json", GitHubUpdateAlertPayload.class);

        assertThat(decoded.dismissedReason()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutDismissedComment_whenItIsNull() {
        final GitHubUpdateAlertPayload value = GitHubUpdateAlertPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.updateAlertPayload())
                .dismissedComment(null)
                .build();
        final JsonNode expected = tree("update-alert-payload-dismissed-comment-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenDismissedCommentIsAbsent() {
        final GitHubUpdateAlertPayload decoded =
                decode("update-alert-payload-dismissed-comment-absent.json", GitHubUpdateAlertPayload.class);

        assertThat(decoded.dismissedComment()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenDismissedCommentIsOfNull() {
        final GitHubUpdateAlertPayload value = GitHubUpdateAlertPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.updateAlertPayload())
                .dismissedComment(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-alert-payload-dismissed-comment-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenDismissedCommentIsJsonNull() {
        final GitHubUpdateAlertPayload decoded =
                decode("update-alert-payload-dismissed-comment-null.json", GitHubUpdateAlertPayload.class);

        assertThat(decoded.dismissedComment()).isEqualTo(OptionalNull.ofNull());
    }
}
