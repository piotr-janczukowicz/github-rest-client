package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateOrUpdateEnvironmentSecretPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenEncryptedValueIsNull() {
        final GitHubCreateOrUpdateEnvironmentSecretPayloadBuilder builder =
                GitHubCreateOrUpdateEnvironmentSecretPayloadBuilder.builder(
                                ActionsCatalogFixtures.createOrUpdateEnvironmentSecretPayload())
                        .encryptedValue(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("encryptedValue");
    }

    @Test
    void constructor_shouldRefuse_whenEncryptedValueDoesNotMatchThePattern() {
        final GitHubCreateOrUpdateEnvironmentSecretPayloadBuilder builder =
                GitHubCreateOrUpdateEnvironmentSecretPayloadBuilder.builder(
                                ActionsCatalogFixtures.createOrUpdateEnvironmentSecretPayload())
                        .encryptedValue("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("encryptedValue");
    }

    @Test
    void constructor_shouldRefuseNull_whenKeyIdIsNull() {
        final GitHubCreateOrUpdateEnvironmentSecretPayloadBuilder builder =
                GitHubCreateOrUpdateEnvironmentSecretPayloadBuilder.builder(
                                ActionsCatalogFixtures.createOrUpdateEnvironmentSecretPayload())
                        .keyId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("keyId");
    }

    @Test
    void toString_shouldMaskTheValue_whenEncryptedValueIsACredential() {
        final GitHubCreateOrUpdateEnvironmentSecretPayload value =
                GitHubCreateOrUpdateEnvironmentSecretPayloadBuilder.builder(
                                ActionsCatalogFixtures.createOrUpdateEnvironmentSecretPayload())
                        .encryptedValue("s3cr3tPr0be=")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("encryptedValue=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3tPr0be=");
            softly.assertThat(value.encryptedValue()).isEqualTo("s3cr3tPr0be=");
        });
    }
}
