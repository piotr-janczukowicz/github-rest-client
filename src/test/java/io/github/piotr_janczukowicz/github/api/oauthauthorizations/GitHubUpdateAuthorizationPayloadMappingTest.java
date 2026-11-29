package io.github.piotr_janczukowicz.github.api.oauthauthorizations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateAuthorizationPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutScopes_whenItIsNull() {
        final GitHubUpdateAuthorizationPayload value = GitHubUpdateAuthorizationPayloadBuilder.builder(
                        OauthAuthorizationsCatalogFixtures.updateAuthorizationPayload())
                .scopes(null)
                .build();
        final JsonNode expected = tree("update-authorization-payload-scopes-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenScopesIsAbsent() {
        final GitHubUpdateAuthorizationPayload decoded =
                decode("update-authorization-payload-scopes-absent.json", GitHubUpdateAuthorizationPayload.class);

        assertThat(decoded.scopes()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenScopesIsOfNull() {
        final GitHubUpdateAuthorizationPayload value = GitHubUpdateAuthorizationPayloadBuilder.builder(
                        OauthAuthorizationsCatalogFixtures.updateAuthorizationPayload())
                .scopes(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-authorization-payload-scopes-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenScopesIsJsonNull() {
        final GitHubUpdateAuthorizationPayload decoded =
                decode("update-authorization-payload-scopes-null.json", GitHubUpdateAuthorizationPayload.class);

        assertThat(decoded.scopes()).isEqualTo(OptionalNull.ofNull());
    }
}
