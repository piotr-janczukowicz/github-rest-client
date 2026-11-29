package io.github.piotr_janczukowicz.github.api.oauthauthorizations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutScopes_whenItIsNull() {
        final GitHubGetOrCreateAuthorizationForAppAndFingerprintPayload value =
                GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadBuilder.builder(
                                OauthAuthorizationsCatalogFixtures
                                        .getOrCreateAuthorizationForAppAndFingerprintPayload())
                        .scopes(null)
                        .build();
        final JsonNode expected =
                tree("get-or-create-authorization-for-app-and-fingerprint-payload-scopes-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenScopesIsAbsent() {
        final GitHubGetOrCreateAuthorizationForAppAndFingerprintPayload decoded = decode(
                "get-or-create-authorization-for-app-and-fingerprint-payload-scopes-absent.json",
                GitHubGetOrCreateAuthorizationForAppAndFingerprintPayload.class);

        assertThat(decoded.scopes()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenScopesIsOfNull() {
        final GitHubGetOrCreateAuthorizationForAppAndFingerprintPayload value =
                GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadBuilder.builder(
                                OauthAuthorizationsCatalogFixtures
                                        .getOrCreateAuthorizationForAppAndFingerprintPayload())
                        .scopes(OptionalNull.ofNull())
                        .build();
        final JsonNode expected = tree("get-or-create-authorization-for-app-and-fingerprint-payload-scopes-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenScopesIsJsonNull() {
        final GitHubGetOrCreateAuthorizationForAppAndFingerprintPayload decoded = decode(
                "get-or-create-authorization-for-app-and-fingerprint-payload-scopes-null.json",
                GitHubGetOrCreateAuthorizationForAppAndFingerprintPayload.class);

        assertThat(decoded.scopes()).isEqualTo(OptionalNull.ofNull());
    }
}
