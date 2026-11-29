package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubReviewPatGrantRequestPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutReason_whenItIsNull() {
        final GitHubReviewPatGrantRequestPayload value = GitHubReviewPatGrantRequestPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.reviewPatGrantRequestPayload())
                .reason(null)
                .build();
        final JsonNode expected = tree("review-pat-grant-request-payload-reason-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenReasonIsAbsent() {
        final GitHubReviewPatGrantRequestPayload decoded =
                decode("review-pat-grant-request-payload-reason-absent.json", GitHubReviewPatGrantRequestPayload.class);

        assertThat(decoded.reason()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenReasonIsOfNull() {
        final GitHubReviewPatGrantRequestPayload value = GitHubReviewPatGrantRequestPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.reviewPatGrantRequestPayload())
                .reason(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("review-pat-grant-request-payload-reason-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenReasonIsJsonNull() {
        final GitHubReviewPatGrantRequestPayload decoded =
                decode("review-pat-grant-request-payload-reason-null.json", GitHubReviewPatGrantRequestPayload.class);

        assertThat(decoded.reason()).isEqualTo(OptionalNull.ofNull());
    }
}
