package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubSpdxSbomExternalRefTest {

    private static GitHubSpdxSbomExternalRefBuilder valid() {
        return GitHubSpdxSbomExternalRefBuilder.builder(DependencyGraphCatalogFixtures.spdxSbomExternalRef());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("referenceCategory", valid().referenceCategory(null)),
                Arguments.of("referenceLocator", valid().referenceLocator(null)),
                Arguments.of("referenceType", valid().referenceType(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubSpdxSbomExternalRefBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
