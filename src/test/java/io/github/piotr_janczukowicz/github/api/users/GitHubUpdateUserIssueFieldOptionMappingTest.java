package io.github.piotr_janczukowicz.github.api.users;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateUserIssueFieldOptionMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutDescription_whenItIsNull() {
        final GitHubUpdateUserIssueFieldOption value = GitHubUpdateUserIssueFieldOptionBuilder.builder(
                        UsersCatalogFixtures.updateUserIssueFieldOption())
                .description(null)
                .build();
        final JsonNode expected = tree("update-user-issue-field-option-description-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenDescriptionIsAbsent() {
        final GitHubUpdateUserIssueFieldOption decoded = decode(
                "update-user-issue-field-option-description-absent.json", GitHubUpdateUserIssueFieldOption.class);

        assertThat(decoded.description()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenDescriptionIsOfNull() {
        final GitHubUpdateUserIssueFieldOption value = GitHubUpdateUserIssueFieldOptionBuilder.builder(
                        UsersCatalogFixtures.updateUserIssueFieldOption())
                .description(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-user-issue-field-option-description-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenDescriptionIsJsonNull() {
        final GitHubUpdateUserIssueFieldOption decoded =
                decode("update-user-issue-field-option-description-null.json", GitHubUpdateUserIssueFieldOption.class);

        assertThat(decoded.description()).isEqualTo(OptionalNull.ofNull());
    }
}
