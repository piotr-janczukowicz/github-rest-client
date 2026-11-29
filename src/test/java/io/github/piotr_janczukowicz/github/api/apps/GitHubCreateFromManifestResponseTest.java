package io.github.piotr_janczukowicz.github.api.apps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCreateFromManifestResponseTest {

    private static GitHubCreateFromManifestResponseBuilder valid() {
        return GitHubCreateFromManifestResponseBuilder.builder(AppsCatalogFixtures.createFromManifestResponse());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("clientId", valid().clientId(null)),
                Arguments.of("owner", valid().owner(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("externalUrl", valid().externalUrl(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("permissions", valid().permissions(null)),
                Arguments.of("events", valid().events(null)),
                Arguments.of("clientSecret", valid().clientSecret(null)),
                Arguments.of("pem", valid().pem(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCreateFromManifestResponseBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final GitHubCreateFromManifestResponse value = GitHubCreateFromManifestResponseBuilder.builder(
                        AppsCatalogFixtures.createFromManifestResponse())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }

    @Test
    void toString_shouldMaskTheValue_whenClientSecretIsACredential() {
        final GitHubCreateFromManifestResponse value = GitHubCreateFromManifestResponseBuilder.builder(
                        AppsCatalogFixtures.createFromManifestResponse())
                .clientSecret("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("clientSecret=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.clientSecret()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenWebhookSecretIsACredential() {
        final GitHubCreateFromManifestResponse value = GitHubCreateFromManifestResponseBuilder.builder(
                        AppsCatalogFixtures.createFromManifestResponse())
                .webhookSecret("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("webhookSecret=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.webhookSecret()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenPemIsACredential() {
        final GitHubCreateFromManifestResponse value = GitHubCreateFromManifestResponseBuilder.builder(
                        AppsCatalogFixtures.createFromManifestResponse())
                .pem("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("pem=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.pem()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
