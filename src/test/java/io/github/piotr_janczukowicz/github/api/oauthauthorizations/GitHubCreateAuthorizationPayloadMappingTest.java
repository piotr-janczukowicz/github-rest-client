package io.github.piotr_janczukowicz.github.api.oauthauthorizations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCreateAuthorizationPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutScopes_whenItIsNull() {
        final GitHubCreateAuthorizationPayload value = GitHubCreateAuthorizationPayloadBuilder.builder(
                        OauthAuthorizationsCatalogFixtures.createAuthorizationPayload())
                .scopes(null)
                .build();
        final JsonNode expected = tree("create-authorization-payload-scopes-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenScopesIsAbsent() {
        final GitHubCreateAuthorizationPayload decoded =
                decode("create-authorization-payload-scopes-absent.json", GitHubCreateAuthorizationPayload.class);

        assertThat(decoded.scopes()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenScopesIsOfNull() {
        final GitHubCreateAuthorizationPayload value = GitHubCreateAuthorizationPayloadBuilder.builder(
                        OauthAuthorizationsCatalogFixtures.createAuthorizationPayload())
                .scopes(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-authorization-payload-scopes-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenScopesIsJsonNull() {
        final GitHubCreateAuthorizationPayload decoded =
                decode("create-authorization-payload-scopes-null.json", GitHubCreateAuthorizationPayload.class);

        assertThat(decoded.scopes()).isEqualTo(OptionalNull.ofNull());
    }
}
