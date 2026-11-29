package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubDependencyGraphDiffEntryTest {

    private static GitHubDependencyGraphDiffEntryBuilder valid() {
        return GitHubDependencyGraphDiffEntryBuilder.builder(DependencyGraphCatalogFixtures.dependencyGraphDiffEntry());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("changeType", valid().changeType(null)),
                Arguments.of("manifest", valid().manifest(null)),
                Arguments.of("ecosystem", valid().ecosystem(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("version", valid().version(null)),
                Arguments.of("vulnerabilities", valid().vulnerabilities(null)),
                Arguments.of("scope", valid().scope(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubDependencyGraphDiffEntryBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
