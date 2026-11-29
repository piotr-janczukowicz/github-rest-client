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
class GitHubAzureHubConfigTest {

    private static GitHubAzureHubConfigBuilder valid() {
        return GitHubAzureHubConfigBuilder.builder(EnterpriseAdminCatalogFixtures.azureHubConfig());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("encryptedConnstring", valid().encryptedConnstring(null)),
                Arguments.of("keyId", valid().keyId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubAzureHubConfigBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenEncryptedConnstringIsACredential() {
        final GitHubAzureHubConfig value = GitHubAzureHubConfigBuilder.builder(
                        EnterpriseAdminCatalogFixtures.azureHubConfig())
                .encryptedConnstring("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("encryptedConnstring=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.encryptedConnstring()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
