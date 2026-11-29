package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateOrUpdateRepoSecretPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenEncryptedValueIsNull() {
        final GitHubCreateOrUpdateRepoSecretPayloadBuilder builder =
                GitHubCreateOrUpdateRepoSecretPayloadBuilder.builder(
                                ActionsCatalogFixtures.createOrUpdateRepoSecretPayload())
                        .encryptedValue(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("encryptedValue");
    }

    @Test
    void constructor_shouldRefuse_whenEncryptedValueDoesNotMatchThePattern() {
        final GitHubCreateOrUpdateRepoSecretPayloadBuilder builder =
                GitHubCreateOrUpdateRepoSecretPayloadBuilder.builder(
                                ActionsCatalogFixtures.createOrUpdateRepoSecretPayload())
                        .encryptedValue("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("encryptedValue");
    }

    @Test
    void constructor_shouldRefuseNull_whenKeyIdIsNull() {
        final GitHubCreateOrUpdateRepoSecretPayloadBuilder builder =
                GitHubCreateOrUpdateRepoSecretPayloadBuilder.builder(
                                ActionsCatalogFixtures.createOrUpdateRepoSecretPayload())
                        .keyId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("keyId");
    }

    @Test
    void toString_shouldMaskTheValue_whenEncryptedValueIsACredential() {
        final GitHubCreateOrUpdateRepoSecretPayload value = GitHubCreateOrUpdateRepoSecretPayloadBuilder.builder(
                        ActionsCatalogFixtures.createOrUpdateRepoSecretPayload())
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
