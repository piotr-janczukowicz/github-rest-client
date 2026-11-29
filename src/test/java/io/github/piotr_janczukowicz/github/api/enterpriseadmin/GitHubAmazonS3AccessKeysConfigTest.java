package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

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
class GitHubAmazonS3AccessKeysConfigTest {

    private static GitHubAmazonS3AccessKeysConfigBuilder valid() {
        return GitHubAmazonS3AccessKeysConfigBuilder.builder(EnterpriseAdminCatalogFixtures.amazonS3AccessKeysConfig());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("bucket", valid().bucket(null)),
                Arguments.of("region", valid().region(null)),
                Arguments.of("keyId", valid().keyId(null)),
                Arguments.of("authenticationType", valid().authenticationType(null)),
                Arguments.of("encryptedSecretKey", valid().encryptedSecretKey(null)),
                Arguments.of("encryptedAccessKeyId", valid().encryptedAccessKeyId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubAmazonS3AccessKeysConfigBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenEncryptedSecretKeyIsACredential() {
        final GitHubAmazonS3AccessKeysConfig value = GitHubAmazonS3AccessKeysConfigBuilder.builder(
                        EnterpriseAdminCatalogFixtures.amazonS3AccessKeysConfig())
                .encryptedSecretKey("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("encryptedSecretKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.encryptedSecretKey()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenEncryptedAccessKeyIdIsACredential() {
        final GitHubAmazonS3AccessKeysConfig value = GitHubAmazonS3AccessKeysConfigBuilder.builder(
                        EnterpriseAdminCatalogFixtures.amazonS3AccessKeysConfig())
                .encryptedAccessKeyId("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("encryptedAccessKeyId=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.encryptedAccessKeyId()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
