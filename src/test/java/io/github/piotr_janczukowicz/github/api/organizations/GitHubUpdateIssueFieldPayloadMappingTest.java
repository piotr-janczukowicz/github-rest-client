package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateIssueFieldPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutDescription_whenItIsNull() {
        final GitHubUpdateIssueFieldPayload value = GitHubUpdateIssueFieldPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.updateIssueFieldPayload())
                .description(null)
                .build();
        final JsonNode expected = tree("update-issue-field-payload-description-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenDescriptionIsAbsent() {
        final GitHubUpdateIssueFieldPayload decoded =
                decode("update-issue-field-payload-description-absent.json", GitHubUpdateIssueFieldPayload.class);

        assertThat(decoded.description()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenDescriptionIsOfNull() {
        final GitHubUpdateIssueFieldPayload value = GitHubUpdateIssueFieldPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.updateIssueFieldPayload())
                .description(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-issue-field-payload-description-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenDescriptionIsJsonNull() {
        final GitHubUpdateIssueFieldPayload decoded =
                decode("update-issue-field-payload-description-null.json", GitHubUpdateIssueFieldPayload.class);

        assertThat(decoded.description()).isEqualTo(OptionalNull.ofNull());
    }
}
