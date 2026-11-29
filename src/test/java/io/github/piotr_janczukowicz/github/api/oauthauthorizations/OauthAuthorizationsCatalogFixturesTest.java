package io.github.piotr_janczukowicz.github.api.oauthauthorizations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class OauthAuthorizationsCatalogFixturesTest {

    @Test
    void applicationGrant_shouldEqualItsBuilderCopy() {
        final GitHubApplicationGrant fixture = OauthAuthorizationsCatalogFixtures.applicationGrant();

        assertThat(GitHubApplicationGrantBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void applicationGrantApp_shouldEqualItsBuilderCopy() {
        final GitHubApplicationGrantApp fixture = OauthAuthorizationsCatalogFixtures.applicationGrantApp();

        assertThat(GitHubApplicationGrantAppBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createAuthorizationPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateAuthorizationPayload fixture =
                OauthAuthorizationsCatalogFixtures.createAuthorizationPayload();

        assertThat(GitHubCreateAuthorizationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getOrCreateAuthorizationForAppAndFingerprintPayload_shouldEqualItsBuilderCopy() {
        final GitHubGetOrCreateAuthorizationForAppAndFingerprintPayload fixture =
                OauthAuthorizationsCatalogFixtures.getOrCreateAuthorizationForAppAndFingerprintPayload();

        assertThat(GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getOrCreateAuthorizationForAppPayload_shouldEqualItsBuilderCopy() {
        final GitHubGetOrCreateAuthorizationForAppPayload fixture =
                OauthAuthorizationsCatalogFixtures.getOrCreateAuthorizationForAppPayload();

        assertThat(GitHubGetOrCreateAuthorizationForAppPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listAuthorizationsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListAuthorizationsFilter fixture = OauthAuthorizationsCatalogFixtures.listAuthorizationsFilter();

        assertThat(GitHubListAuthorizationsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listGrantsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListGrantsFilter fixture = OauthAuthorizationsCatalogFixtures.listGrantsFilter();

        assertThat(GitHubListGrantsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateAuthorizationPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateAuthorizationPayload fixture =
                OauthAuthorizationsCatalogFixtures.updateAuthorizationPayload();

        assertThat(GitHubUpdateAuthorizationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
