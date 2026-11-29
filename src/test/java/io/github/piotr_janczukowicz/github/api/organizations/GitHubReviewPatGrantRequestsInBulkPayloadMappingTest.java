package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubReviewPatGrantRequestsInBulkPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutReason_whenItIsNull() {
        final GitHubReviewPatGrantRequestsInBulkPayload value =
                GitHubReviewPatGrantRequestsInBulkPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.reviewPatGrantRequestsInBulkPayload())
                        .reason(null)
                        .build();
        final JsonNode expected = tree("review-pat-grant-requests-in-bulk-payload-reason-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenReasonIsAbsent() {
        final GitHubReviewPatGrantRequestsInBulkPayload decoded = decode(
                "review-pat-grant-requests-in-bulk-payload-reason-absent.json",
                GitHubReviewPatGrantRequestsInBulkPayload.class);

        assertThat(decoded.reason()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenReasonIsOfNull() {
        final GitHubReviewPatGrantRequestsInBulkPayload value =
                GitHubReviewPatGrantRequestsInBulkPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.reviewPatGrantRequestsInBulkPayload())
                        .reason(OptionalNull.ofNull())
                        .build();
        final JsonNode expected = tree("review-pat-grant-requests-in-bulk-payload-reason-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenReasonIsJsonNull() {
        final GitHubReviewPatGrantRequestsInBulkPayload decoded = decode(
                "review-pat-grant-requests-in-bulk-payload-reason-null.json",
                GitHubReviewPatGrantRequestsInBulkPayload.class);

        assertThat(decoded.reason()).isEqualTo(OptionalNull.ofNull());
    }
}
