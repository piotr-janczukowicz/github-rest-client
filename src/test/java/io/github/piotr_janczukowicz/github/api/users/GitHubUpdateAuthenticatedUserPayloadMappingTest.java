package io.github.piotr_janczukowicz.github.api.users;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateAuthenticatedUserPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutTwitterUsername_whenItIsNull() {
        final GitHubUpdateAuthenticatedUserPayload value = GitHubUpdateAuthenticatedUserPayloadBuilder.builder(
                        UsersCatalogFixtures.updateAuthenticatedUserPayload())
                .twitterUsername(null)
                .build();
        final JsonNode expected = tree("update-authenticated-user-payload-twitter-username-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenTwitterUsernameIsAbsent() {
        final GitHubUpdateAuthenticatedUserPayload decoded = decode(
                "update-authenticated-user-payload-twitter-username-absent.json",
                GitHubUpdateAuthenticatedUserPayload.class);

        assertThat(decoded.twitterUsername()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenTwitterUsernameIsOfNull() {
        final GitHubUpdateAuthenticatedUserPayload value = GitHubUpdateAuthenticatedUserPayloadBuilder.builder(
                        UsersCatalogFixtures.updateAuthenticatedUserPayload())
                .twitterUsername(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-authenticated-user-payload-twitter-username-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenTwitterUsernameIsJsonNull() {
        final GitHubUpdateAuthenticatedUserPayload decoded = decode(
                "update-authenticated-user-payload-twitter-username-null.json",
                GitHubUpdateAuthenticatedUserPayload.class);

        assertThat(decoded.twitterUsername()).isEqualTo(OptionalNull.ofNull());
    }
}
