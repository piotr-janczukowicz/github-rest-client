package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateIssueLabelDetailsMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutDescription_whenItIsNull() {
        final GitHubUpdateIssueLabelDetails value = GitHubUpdateIssueLabelDetailsBuilder.builder(
                        IssuesCatalogFixtures.updateIssueLabelDetails())
                .description(null)
                .build();
        final JsonNode expected = tree("update-issue-label-details-description-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenDescriptionIsAbsent() {
        final GitHubUpdateIssueLabelDetails decoded =
                decode("update-issue-label-details-description-absent.json", GitHubUpdateIssueLabelDetails.class);

        assertThat(decoded.description()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenDescriptionIsOfNull() {
        final GitHubUpdateIssueLabelDetails value = GitHubUpdateIssueLabelDetailsBuilder.builder(
                        IssuesCatalogFixtures.updateIssueLabelDetails())
                .description(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-issue-label-details-description-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenDescriptionIsJsonNull() {
        final GitHubUpdateIssueLabelDetails decoded =
                decode("update-issue-label-details-description-null.json", GitHubUpdateIssueLabelDetails.class);

        assertThat(decoded.description()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutColor_whenItIsNull() {
        final GitHubUpdateIssueLabelDetails value = GitHubUpdateIssueLabelDetailsBuilder.builder(
                        IssuesCatalogFixtures.updateIssueLabelDetails())
                .color(null)
                .build();
        final JsonNode expected = tree("update-issue-label-details-color-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenColorIsAbsent() {
        final GitHubUpdateIssueLabelDetails decoded =
                decode("update-issue-label-details-color-absent.json", GitHubUpdateIssueLabelDetails.class);

        assertThat(decoded.color()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenColorIsOfNull() {
        final GitHubUpdateIssueLabelDetails value = GitHubUpdateIssueLabelDetailsBuilder.builder(
                        IssuesCatalogFixtures.updateIssueLabelDetails())
                .color(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-issue-label-details-color-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenColorIsJsonNull() {
        final GitHubUpdateIssueLabelDetails decoded =
                decode("update-issue-label-details-color-null.json", GitHubUpdateIssueLabelDetails.class);

        assertThat(decoded.color()).isEqualTo(OptionalNull.ofNull());
    }
}
