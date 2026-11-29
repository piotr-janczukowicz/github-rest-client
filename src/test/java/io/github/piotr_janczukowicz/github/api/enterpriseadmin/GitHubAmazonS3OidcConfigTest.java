package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubAmazonS3OidcConfigTest {

    private static GitHubAmazonS3OidcConfigBuilder valid() {
        return GitHubAmazonS3OidcConfigBuilder.builder(EnterpriseAdminCatalogFixtures.amazonS3OidcConfig());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("bucket", valid().bucket(null)),
                Arguments.of("region", valid().region(null)),
                Arguments.of("keyId", valid().keyId(null)),
                Arguments.of("authenticationType", valid().authenticationType(null)),
                Arguments.of("arnRole", valid().arnRole(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubAmazonS3OidcConfigBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
