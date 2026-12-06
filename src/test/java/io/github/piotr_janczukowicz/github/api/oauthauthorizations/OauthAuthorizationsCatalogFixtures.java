package io.github.piotr_janczukowicz.github.api.oauthauthorizations;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;

public final class OauthAuthorizationsCatalogFixtures {

    private OauthAuthorizationsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubApplicationGrant applicationGrant() {
        return GitHubApplicationGrantBuilder.builder()
                .id(3_000_000_000L)
                .url("https://api.github.com/applications/grants/1")
                .app(applicationGrantApp())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .scopes(List.of("scope"))
                .user(CommonCatalogFixtures.simpleUser())
                .build();
    }

    public static GitHubApplicationGrantApp applicationGrantApp() {
        return GitHubApplicationGrantAppBuilder.builder()
                .clientId("client_id")
                .name("name")
                .url("url")
                .build();
    }

    public static GitHubCreateAuthorizationPayload createAuthorizationPayload() {
        return GitHubCreateAuthorizationPayloadBuilder.builder()
                .scopes(OptionalNull.of(List.of("scope")))
                .note("Update all gems")
                .noteUrl("note_url")
                .clientId("client_id")
                .clientSecret("client_secret")
                .fingerprint("fingerprint")
                .build();
    }

    public static GitHubGetOrCreateAuthorizationForAppAndFingerprintPayload
            getOrCreateAuthorizationForAppAndFingerprintPayload() {
        return GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadBuilder.builder()
                .clientSecret("client_secret")
                .scopes(OptionalNull.of(List.of("scope")))
                .note("Update all gems")
                .noteUrl("note_url")
                .build();
    }

    public static GitHubGetOrCreateAuthorizationForAppPayload getOrCreateAuthorizationForAppPayload() {
        return GitHubGetOrCreateAuthorizationForAppPayloadBuilder.builder()
                .clientSecret("client_secret")
                .scopes(OptionalNull.of(List.of("scope")))
                .note("Update all gems")
                .noteUrl("note_url")
                .fingerprint("fingerprint")
                .build();
    }

    public static GitHubListAuthorizationsFilter listAuthorizationsFilter() {
        return GitHubListAuthorizationsFilterBuilder.builder()
                .clientId("client_id")
                .build();
    }

    public static GitHubListGrantsFilter listGrantsFilter() {
        return GitHubListGrantsFilterBuilder.builder().clientId("client_id").build();
    }

    public static GitHubUpdateAuthorizationPayload updateAuthorizationPayload() {
        return GitHubUpdateAuthorizationPayloadBuilder.builder()
                .scopes(OptionalNull.of(List.of("scope")))
                .addScopes(List.of("add_scope"))
                .removeScopes(List.of("remove_scope"))
                .note("Update all gems")
                .noteUrl("note_url")
                .fingerprint("fingerprint")
                .build();
    }
}
