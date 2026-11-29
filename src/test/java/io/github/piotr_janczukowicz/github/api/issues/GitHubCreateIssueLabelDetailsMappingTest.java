package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCreateIssueLabelDetailsMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutDescription_whenItIsNull() {
        final GitHubCreateIssueLabelDetails value = GitHubCreateIssueLabelDetailsBuilder.builder(
                        IssuesCatalogFixtures.createIssueLabelDetails())
                .description(null)
                .build();
        final JsonNode expected = tree("create-issue-label-details-description-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenDescriptionIsAbsent() {
        final GitHubCreateIssueLabelDetails decoded =
                decode("create-issue-label-details-description-absent.json", GitHubCreateIssueLabelDetails.class);

        assertThat(decoded.description()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenDescriptionIsOfNull() {
        final GitHubCreateIssueLabelDetails value = GitHubCreateIssueLabelDetailsBuilder.builder(
                        IssuesCatalogFixtures.createIssueLabelDetails())
                .description(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-issue-label-details-description-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenDescriptionIsJsonNull() {
        final GitHubCreateIssueLabelDetails decoded =
                decode("create-issue-label-details-description-null.json", GitHubCreateIssueLabelDetails.class);

        assertThat(decoded.description()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutColor_whenItIsNull() {
        final GitHubCreateIssueLabelDetails value = GitHubCreateIssueLabelDetailsBuilder.builder(
                        IssuesCatalogFixtures.createIssueLabelDetails())
                .color(null)
                .build();
        final JsonNode expected = tree("create-issue-label-details-color-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenColorIsAbsent() {
        final GitHubCreateIssueLabelDetails decoded =
                decode("create-issue-label-details-color-absent.json", GitHubCreateIssueLabelDetails.class);

        assertThat(decoded.color()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenColorIsOfNull() {
        final GitHubCreateIssueLabelDetails value = GitHubCreateIssueLabelDetailsBuilder.builder(
                        IssuesCatalogFixtures.createIssueLabelDetails())
                .color(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-issue-label-details-color-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenColorIsJsonNull() {
        final GitHubCreateIssueLabelDetails decoded =
                decode("create-issue-label-details-color-null.json", GitHubCreateIssueLabelDetails.class);

        assertThat(decoded.color()).isEqualTo(OptionalNull.ofNull());
    }
}
