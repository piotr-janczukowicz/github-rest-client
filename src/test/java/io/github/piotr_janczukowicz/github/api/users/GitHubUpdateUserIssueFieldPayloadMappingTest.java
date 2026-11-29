package io.github.piotr_janczukowicz.github.api.users;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateUserIssueFieldPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutDescription_whenItIsNull() {
        final GitHubUpdateUserIssueFieldPayload value = GitHubUpdateUserIssueFieldPayloadBuilder.builder(
                        UsersCatalogFixtures.updateUserIssueFieldPayload())
                .description(null)
                .build();
        final JsonNode expected = tree("update-user-issue-field-payload-description-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenDescriptionIsAbsent() {
        final GitHubUpdateUserIssueFieldPayload decoded = decode(
                "update-user-issue-field-payload-description-absent.json", GitHubUpdateUserIssueFieldPayload.class);

        assertThat(decoded.description()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenDescriptionIsOfNull() {
        final GitHubUpdateUserIssueFieldPayload value = GitHubUpdateUserIssueFieldPayloadBuilder.builder(
                        UsersCatalogFixtures.updateUserIssueFieldPayload())
                .description(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-user-issue-field-payload-description-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenDescriptionIsJsonNull() {
        final GitHubUpdateUserIssueFieldPayload decoded = decode(
                "update-user-issue-field-payload-description-null.json", GitHubUpdateUserIssueFieldPayload.class);

        assertThat(decoded.description()).isEqualTo(OptionalNull.ofNull());
    }
}
