package io.github.piotr_janczukowicz.github.api.oauthauthorizations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubGetOrCreateAuthorizationForAppPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutScopes_whenItIsNull() {
        final GitHubGetOrCreateAuthorizationForAppPayload value =
                GitHubGetOrCreateAuthorizationForAppPayloadBuilder.builder(
                                OauthAuthorizationsCatalogFixtures.getOrCreateAuthorizationForAppPayload())
                        .scopes(null)
                        .build();
        final JsonNode expected = tree("get-or-create-authorization-for-app-payload-scopes-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenScopesIsAbsent() {
        final GitHubGetOrCreateAuthorizationForAppPayload decoded = decode(
                "get-or-create-authorization-for-app-payload-scopes-absent.json",
                GitHubGetOrCreateAuthorizationForAppPayload.class);

        assertThat(decoded.scopes()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenScopesIsOfNull() {
        final GitHubGetOrCreateAuthorizationForAppPayload value =
                GitHubGetOrCreateAuthorizationForAppPayloadBuilder.builder(
                                OauthAuthorizationsCatalogFixtures.getOrCreateAuthorizationForAppPayload())
                        .scopes(OptionalNull.ofNull())
                        .build();
        final JsonNode expected = tree("get-or-create-authorization-for-app-payload-scopes-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenScopesIsJsonNull() {
        final GitHubGetOrCreateAuthorizationForAppPayload decoded = decode(
                "get-or-create-authorization-for-app-payload-scopes-null.json",
                GitHubGetOrCreateAuthorizationForAppPayload.class);

        assertThat(decoded.scopes()).isEqualTo(OptionalNull.ofNull());
    }
}
