package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCreateRepositorySnapshotResponseTest {

    private static GitHubCreateRepositorySnapshotResponseBuilder valid() {
        return GitHubCreateRepositorySnapshotResponseBuilder.builder(
                DependencyGraphCatalogFixtures.createRepositorySnapshotResponse());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("result", valid().result(null)),
                Arguments.of("message", valid().message(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCreateRepositorySnapshotResponseBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
