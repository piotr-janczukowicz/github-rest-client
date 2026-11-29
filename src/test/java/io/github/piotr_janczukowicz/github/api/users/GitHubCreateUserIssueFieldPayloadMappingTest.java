package io.github.piotr_janczukowicz.github.api.users;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCreateUserIssueFieldPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutDescription_whenItIsNull() {
        final GitHubCreateUserIssueFieldPayload value = GitHubCreateUserIssueFieldPayloadBuilder.builder(
                        UsersCatalogFixtures.createUserIssueFieldPayload())
                .description(null)
                .build();
        final JsonNode expected = tree("create-user-issue-field-payload-description-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenDescriptionIsAbsent() {
        final GitHubCreateUserIssueFieldPayload decoded = decode(
                "create-user-issue-field-payload-description-absent.json", GitHubCreateUserIssueFieldPayload.class);

        assertThat(decoded.description()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenDescriptionIsOfNull() {
        final GitHubCreateUserIssueFieldPayload value = GitHubCreateUserIssueFieldPayloadBuilder.builder(
                        UsersCatalogFixtures.createUserIssueFieldPayload())
                .description(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-user-issue-field-payload-description-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenDescriptionIsJsonNull() {
        final GitHubCreateUserIssueFieldPayload decoded = decode(
                "create-user-issue-field-payload-description-null.json", GitHubCreateUserIssueFieldPayload.class);

        assertThat(decoded.description()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutOptions_whenItIsNull() {
        final GitHubCreateUserIssueFieldPayload value = GitHubCreateUserIssueFieldPayloadBuilder.builder(
                        UsersCatalogFixtures.createUserIssueFieldPayload())
                .options(null)
                .build();
        final JsonNode expected = tree("create-user-issue-field-payload-options-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenOptionsIsAbsent() {
        final GitHubCreateUserIssueFieldPayload decoded =
                decode("create-user-issue-field-payload-options-absent.json", GitHubCreateUserIssueFieldPayload.class);

        assertThat(decoded.options()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenOptionsIsOfNull() {
        final GitHubCreateUserIssueFieldPayload value = GitHubCreateUserIssueFieldPayloadBuilder.builder(
                        UsersCatalogFixtures.createUserIssueFieldPayload())
                .options(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-user-issue-field-payload-options-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenOptionsIsJsonNull() {
        final GitHubCreateUserIssueFieldPayload decoded =
                decode("create-user-issue-field-payload-options-null.json", GitHubCreateUserIssueFieldPayload.class);

        assertThat(decoded.options()).isEqualTo(OptionalNull.ofNull());
    }
}
