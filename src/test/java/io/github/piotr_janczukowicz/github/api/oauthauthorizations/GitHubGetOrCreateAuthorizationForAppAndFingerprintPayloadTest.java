package io.github.piotr_janczukowicz.github.api.oauthauthorizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenClientSecretIsNull() {
        final GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadBuilder builder =
                GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadBuilder.builder(
                                OauthAuthorizationsCatalogFixtures
                                        .getOrCreateAuthorizationForAppAndFingerprintPayload())
                        .clientSecret(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("clientSecret");
    }

    @Test
    void constructor_shouldRefuse_whenClientSecretIsTooLong() {
        final GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadBuilder builder =
                GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadBuilder.builder(
                                OauthAuthorizationsCatalogFixtures
                                        .getOrCreateAuthorizationForAppAndFingerprintPayload())
                        .clientSecret("x".repeat(41));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenClientSecretHasTheMaximumLength() {
        final GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadBuilder builder =
                GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadBuilder.builder(
                                OauthAuthorizationsCatalogFixtures
                                        .getOrCreateAuthorizationForAppAndFingerprintPayload())
                        .clientSecret("x".repeat(40));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyScopes_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubGetOrCreateAuthorizationForAppAndFingerprintPayload value =
                GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadBuilder.builder(
                                OauthAuthorizationsCatalogFixtures
                                        .getOrCreateAuthorizationForAppAndFingerprintPayload())
                        .scopes(OptionalNull.of(source))
                        .build();

        source.clear();

        assertThat(value.scopes()).isEqualTo(OptionalNull.of(List.of("item-0")));
    }

    @Test
    void constructor_shouldKeepScopesCleared_whenScopesIsOfNull() {
        final GitHubGetOrCreateAuthorizationForAppAndFingerprintPayload value =
                GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadBuilder.builder(
                                OauthAuthorizationsCatalogFixtures
                                        .getOrCreateAuthorizationForAppAndFingerprintPayload())
                        .scopes(OptionalNull.ofNull())
                        .build();

        assertThat(value.scopes()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void constructor_shouldLeaveScopesNull_whenScopesIsNull() {
        final GitHubGetOrCreateAuthorizationForAppAndFingerprintPayload value =
                GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadBuilder.builder(
                                OauthAuthorizationsCatalogFixtures
                                        .getOrCreateAuthorizationForAppAndFingerprintPayload())
                        .scopes(null)
                        .build();

        assertThat(value.scopes()).isNull();
    }

    @Test
    void toString_shouldMaskTheValue_whenClientSecretIsACredential() {
        final GitHubGetOrCreateAuthorizationForAppAndFingerprintPayload value =
                GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadBuilder.builder(
                                OauthAuthorizationsCatalogFixtures
                                        .getOrCreateAuthorizationForAppAndFingerprintPayload())
                        .clientSecret("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("clientSecret=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.clientSecret()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
