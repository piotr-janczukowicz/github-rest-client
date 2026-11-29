package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateIssueTypeDetailsMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutValue_whenItIsNull() {
        final GitHubUpdateIssueTypeDetails value = GitHubUpdateIssueTypeDetailsBuilder.builder(
                        IssuesCatalogFixtures.updateIssueTypeDetails())
                .value(null)
                .build();
        final JsonNode expected = tree("update-issue-type-details-value-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenValueIsAbsent() {
        final GitHubUpdateIssueTypeDetails decoded =
                decode("update-issue-type-details-value-absent.json", GitHubUpdateIssueTypeDetails.class);

        assertThat(decoded.value()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenValueIsOfNull() {
        final GitHubUpdateIssueTypeDetails value = GitHubUpdateIssueTypeDetailsBuilder.builder(
                        IssuesCatalogFixtures.updateIssueTypeDetails())
                .value(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-issue-type-details-value-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenValueIsJsonNull() {
        final GitHubUpdateIssueTypeDetails decoded =
                decode("update-issue-type-details-value-null.json", GitHubUpdateIssueTypeDetails.class);

        assertThat(decoded.value()).isEqualTo(OptionalNull.ofNull());
    }
}
