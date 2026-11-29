package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubSpdxSbomPackageTest {

    private static GitHubSpdxSbomPackageBuilder valid() {
        return GitHubSpdxSbomPackageBuilder.builder(DependencyGraphCatalogFixtures.spdxSbomPackage());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("spdxId", valid().spdxId(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("versionInfo", valid().versionInfo(null)),
                Arguments.of("downloadLocation", valid().downloadLocation(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubSpdxSbomPackageBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
