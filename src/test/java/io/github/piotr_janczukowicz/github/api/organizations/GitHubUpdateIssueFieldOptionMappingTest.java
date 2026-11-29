package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateIssueFieldOptionMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutDescription_whenItIsNull() {
        final GitHubUpdateIssueFieldOption value = GitHubUpdateIssueFieldOptionBuilder.builder(
                        OrganizationsCatalogFixtures.updateIssueFieldOption())
                .description(null)
                .build();
        final JsonNode expected = tree("update-issue-field-option-description-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenDescriptionIsAbsent() {
        final GitHubUpdateIssueFieldOption decoded =
                decode("update-issue-field-option-description-absent.json", GitHubUpdateIssueFieldOption.class);

        assertThat(decoded.description()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenDescriptionIsOfNull() {
        final GitHubUpdateIssueFieldOption value = GitHubUpdateIssueFieldOptionBuilder.builder(
                        OrganizationsCatalogFixtures.updateIssueFieldOption())
                .description(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-issue-field-option-description-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenDescriptionIsJsonNull() {
        final GitHubUpdateIssueFieldOption decoded =
                decode("update-issue-field-option-description-null.json", GitHubUpdateIssueFieldOption.class);

        assertThat(decoded.description()).isEqualTo(OptionalNull.ofNull());
    }
}
