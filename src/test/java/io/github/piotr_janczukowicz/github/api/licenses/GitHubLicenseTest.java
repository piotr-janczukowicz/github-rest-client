package io.github.piotr_janczukowicz.github.api.licenses;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubLicenseTest {

    private static GitHubLicenseBuilder valid() {
        return GitHubLicenseBuilder.builder(LicensesCatalogFixtures.license());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("key", valid().key(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("description", valid().description(null)),
                Arguments.of("implementation", valid().implementation(null)),
                Arguments.of("permissions", valid().permissions(null)),
                Arguments.of("conditions", valid().conditions(null)),
                Arguments.of("limitations", valid().limitations(null)),
                Arguments.of("body", valid().body(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubLicenseBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
