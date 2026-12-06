package io.github.piotr_janczukowicz.github.api.oauthauthorizations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class OauthAuthorizationsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenApplicationGrantIsCopied() {
        final GitHubApplicationGrant fixture = OauthAuthorizationsCatalogFixtures.applicationGrant();

        assertThat(GitHubApplicationGrantBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationGrantAppIsCopied() {
        final GitHubApplicationGrantApp fixture = OauthAuthorizationsCatalogFixtures.applicationGrantApp();

        assertThat(GitHubApplicationGrantAppBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateAuthorizationPayloadIsCopied() {
        final GitHubCreateAuthorizationPayload fixture =
                OauthAuthorizationsCatalogFixtures.createAuthorizationPayload();

        assertThat(GitHubCreateAuthorizationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetOrCreateAuthorizationForAppAndFingerprintPayloadIsCopied() {
        final GitHubGetOrCreateAuthorizationForAppAndFingerprintPayload fixture =
                OauthAuthorizationsCatalogFixtures.getOrCreateAuthorizationForAppAndFingerprintPayload();

        assertThat(GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetOrCreateAuthorizationForAppPayloadIsCopied() {
        final GitHubGetOrCreateAuthorizationForAppPayload fixture =
                OauthAuthorizationsCatalogFixtures.getOrCreateAuthorizationForAppPayload();

        assertThat(GitHubGetOrCreateAuthorizationForAppPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAuthorizationsFilterIsCopied() {
        final GitHubListAuthorizationsFilter fixture = OauthAuthorizationsCatalogFixtures.listAuthorizationsFilter();

        assertThat(GitHubListAuthorizationsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListGrantsFilterIsCopied() {
        final GitHubListGrantsFilter fixture = OauthAuthorizationsCatalogFixtures.listGrantsFilter();

        assertThat(GitHubListGrantsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateAuthorizationPayloadIsCopied() {
        final GitHubUpdateAuthorizationPayload fixture =
                OauthAuthorizationsCatalogFixtures.updateAuthorizationPayload();

        assertThat(GitHubUpdateAuthorizationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
