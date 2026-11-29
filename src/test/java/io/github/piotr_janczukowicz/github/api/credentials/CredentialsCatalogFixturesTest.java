package io.github.piotr_janczukowicz.github.api.credentials;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CredentialsCatalogFixturesTest {

    @Test
    void revokePayload_shouldEqualItsBuilderCopy() {
        final GitHubRevokePayload fixture = CredentialsCatalogFixtures.revokePayload();

        assertThat(GitHubRevokePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
