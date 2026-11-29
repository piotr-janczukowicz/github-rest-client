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
class GitHubGoogleCloudConfigTest {

    private static GitHubGoogleCloudConfigBuilder valid() {
        return GitHubGoogleCloudConfigBuilder.builder(EnterpriseAdminCatalogFixtures.googleCloudConfig());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("bucket", valid().bucket(null)),
                Arguments.of("keyId", valid().keyId(null)),
                Arguments.of("encryptedJsonCredentials", valid().encryptedJsonCredentials(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubGoogleCloudConfigBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenEncryptedJsonCredentialsIsACredential() {
        final GitHubGoogleCloudConfig value = GitHubGoogleCloudConfigBuilder.builder(
                        EnterpriseAdminCatalogFixtures.googleCloudConfig())
                .encryptedJsonCredentials("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("encryptedJsonCredentials=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.encryptedJsonCredentials()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
