package io.github.piotr_janczukowicz.github.api.users;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCreateUserIssueFieldOptionMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutDescription_whenItIsNull() {
        final GitHubCreateUserIssueFieldOption value = GitHubCreateUserIssueFieldOptionBuilder.builder(
                        UsersCatalogFixtures.createUserIssueFieldOption())
                .description(null)
                .build();
        final JsonNode expected = tree("create-user-issue-field-option-description-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenDescriptionIsAbsent() {
        final GitHubCreateUserIssueFieldOption decoded = decode(
                "create-user-issue-field-option-description-absent.json", GitHubCreateUserIssueFieldOption.class);

        assertThat(decoded.description()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenDescriptionIsOfNull() {
        final GitHubCreateUserIssueFieldOption value = GitHubCreateUserIssueFieldOptionBuilder.builder(
                        UsersCatalogFixtures.createUserIssueFieldOption())
                .description(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-user-issue-field-option-description-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenDescriptionIsJsonNull() {
        final GitHubCreateUserIssueFieldOption decoded =
                decode("create-user-issue-field-option-description-null.json", GitHubCreateUserIssueFieldOption.class);

        assertThat(decoded.description()).isEqualTo(OptionalNull.ofNull());
    }
}
