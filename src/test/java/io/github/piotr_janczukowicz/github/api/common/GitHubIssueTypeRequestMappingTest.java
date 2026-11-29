package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubIssueTypeRequestMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutDescription_whenItIsNull() {
        final GitHubIssueTypeRequest value = GitHubIssueTypeRequestBuilder.builder(
                        CommonCatalogFixtures.issueTypeRequest())
                .description(null)
                .build();
        final JsonNode expected = tree("issue-type-request-description-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenDescriptionIsAbsent() {
        final GitHubIssueTypeRequest decoded =
                decode("issue-type-request-description-absent.json", GitHubIssueTypeRequest.class);

        assertThat(decoded.description()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenDescriptionIsOfNull() {
        final GitHubIssueTypeRequest value = GitHubIssueTypeRequestBuilder.builder(
                        CommonCatalogFixtures.issueTypeRequest())
                .description(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("issue-type-request-description-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenDescriptionIsJsonNull() {
        final GitHubIssueTypeRequest decoded =
                decode("issue-type-request-description-null.json", GitHubIssueTypeRequest.class);

        assertThat(decoded.description()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutColor_whenItIsNull() {
        final GitHubIssueTypeRequest value = GitHubIssueTypeRequestBuilder.builder(
                        CommonCatalogFixtures.issueTypeRequest())
                .color(null)
                .build();
        final JsonNode expected = tree("issue-type-request-color-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenColorIsAbsent() {
        final GitHubIssueTypeRequest decoded =
                decode("issue-type-request-color-absent.json", GitHubIssueTypeRequest.class);

        assertThat(decoded.color()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenColorIsOfNull() {
        final GitHubIssueTypeRequest value = GitHubIssueTypeRequestBuilder.builder(
                        CommonCatalogFixtures.issueTypeRequest())
                .color(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("issue-type-request-color-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenColorIsJsonNull() {
        final GitHubIssueTypeRequest decoded =
                decode("issue-type-request-color-null.json", GitHubIssueTypeRequest.class);

        assertThat(decoded.color()).isEqualTo(OptionalNull.ofNull());
    }
}
