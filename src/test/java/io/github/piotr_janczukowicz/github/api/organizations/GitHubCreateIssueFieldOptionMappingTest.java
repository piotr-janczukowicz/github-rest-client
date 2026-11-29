package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCreateIssueFieldOptionMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutDescription_whenItIsNull() {
        final GitHubCreateIssueFieldOption value = GitHubCreateIssueFieldOptionBuilder.builder(
                        OrganizationsCatalogFixtures.createIssueFieldOption())
                .description(null)
                .build();
        final JsonNode expected = tree("create-issue-field-option-description-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenDescriptionIsAbsent() {
        final GitHubCreateIssueFieldOption decoded =
                decode("create-issue-field-option-description-absent.json", GitHubCreateIssueFieldOption.class);

        assertThat(decoded.description()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenDescriptionIsOfNull() {
        final GitHubCreateIssueFieldOption value = GitHubCreateIssueFieldOptionBuilder.builder(
                        OrganizationsCatalogFixtures.createIssueFieldOption())
                .description(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-issue-field-option-description-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenDescriptionIsJsonNull() {
        final GitHubCreateIssueFieldOption decoded =
                decode("create-issue-field-option-description-null.json", GitHubCreateIssueFieldOption.class);

        assertThat(decoded.description()).isEqualTo(OptionalNull.ofNull());
    }
}
