package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubSpdxSbomTest {

    private static GitHubSpdxSbomBuilder valid() {
        return GitHubSpdxSbomBuilder.builder(DependencyGraphCatalogFixtures.spdxSbom());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("spdxId", valid().spdxId(null)),
                Arguments.of("spdxVersion", valid().spdxVersion(null)),
                Arguments.of("creationInfo", valid().creationInfo(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("dataLicense", valid().dataLicense(null)),
                Arguments.of("documentNamespace", valid().documentNamespace(null)),
                Arguments.of("packages", valid().packages(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubSpdxSbomBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
