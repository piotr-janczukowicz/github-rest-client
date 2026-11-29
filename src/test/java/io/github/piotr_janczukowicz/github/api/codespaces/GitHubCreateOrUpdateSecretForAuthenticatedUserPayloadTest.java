package io.github.piotr_janczukowicz.github.api.codespaces;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateOrUpdateSecretForAuthenticatedUserPayloadTest {

    @Test
    void constructor_shouldRefuse_whenEncryptedValueDoesNotMatchThePattern() {
        final GitHubCreateOrUpdateSecretForAuthenticatedUserPayloadBuilder builder =
                GitHubCreateOrUpdateSecretForAuthenticatedUserPayloadBuilder.builder(
                                CodespacesCatalogFixtures.createOrUpdateSecretForAuthenticatedUserPayload())
                        .encryptedValue("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("encryptedValue");
    }

    @Test
    void constructor_shouldRefuseNull_whenKeyIdIsNull() {
        final GitHubCreateOrUpdateSecretForAuthenticatedUserPayloadBuilder builder =
                GitHubCreateOrUpdateSecretForAuthenticatedUserPayloadBuilder.builder(
                                CodespacesCatalogFixtures.createOrUpdateSecretForAuthenticatedUserPayload())
                        .keyId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("keyId");
    }

    @Test
    void constructor_shouldCopySelectedRepositoryIds_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCreateOrUpdateSecretForAuthenticatedUserPayload value =
                GitHubCreateOrUpdateSecretForAuthenticatedUserPayloadBuilder.builder(
                                CodespacesCatalogFixtures.createOrUpdateSecretForAuthenticatedUserPayload())
                        .selectedRepositoryIds(source)
                        .build();

        source.clear();

        assertThat(value.selectedRepositoryIds()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toString_shouldMaskTheValue_whenEncryptedValueIsACredential() {
        final GitHubCreateOrUpdateSecretForAuthenticatedUserPayload value =
                GitHubCreateOrUpdateSecretForAuthenticatedUserPayloadBuilder.builder(
                                CodespacesCatalogFixtures.createOrUpdateSecretForAuthenticatedUserPayload())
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
