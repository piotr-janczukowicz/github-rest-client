package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCreateIssueFieldPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutDescription_whenItIsNull() {
        final GitHubCreateIssueFieldPayload value = GitHubCreateIssueFieldPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.createIssueFieldPayload())
                .description(null)
                .build();
        final JsonNode expected = tree("create-issue-field-payload-description-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenDescriptionIsAbsent() {
        final GitHubCreateIssueFieldPayload decoded =
                decode("create-issue-field-payload-description-absent.json", GitHubCreateIssueFieldPayload.class);

        assertThat(decoded.description()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenDescriptionIsOfNull() {
        final GitHubCreateIssueFieldPayload value = GitHubCreateIssueFieldPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.createIssueFieldPayload())
                .description(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-issue-field-payload-description-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenDescriptionIsJsonNull() {
        final GitHubCreateIssueFieldPayload decoded =
                decode("create-issue-field-payload-description-null.json", GitHubCreateIssueFieldPayload.class);

        assertThat(decoded.description()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutOptions_whenItIsNull() {
        final GitHubCreateIssueFieldPayload value = GitHubCreateIssueFieldPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.createIssueFieldPayload())
                .options(null)
                .build();
        final JsonNode expected = tree("create-issue-field-payload-options-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenOptionsIsAbsent() {
        final GitHubCreateIssueFieldPayload decoded =
                decode("create-issue-field-payload-options-absent.json", GitHubCreateIssueFieldPayload.class);

        assertThat(decoded.options()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenOptionsIsOfNull() {
        final GitHubCreateIssueFieldPayload value = GitHubCreateIssueFieldPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.createIssueFieldPayload())
                .options(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-issue-field-payload-options-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenOptionsIsJsonNull() {
        final GitHubCreateIssueFieldPayload decoded =
                decode("create-issue-field-payload-options-null.json", GitHubCreateIssueFieldPayload.class);

        assertThat(decoded.options()).isEqualTo(OptionalNull.ofNull());
    }
}
