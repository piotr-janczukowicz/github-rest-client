package io.github.piotr_janczukowicz.github.api.dependabot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubDependabotUpdateJobTest {

    private static GitHubDependabotUpdateJobBuilder valid() {
        return GitHubDependabotUpdateJobBuilder.builder(DependabotCatalogFixtures.dependabotUpdateJob());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("status", valid().status(null)),
                Arguments.of("trigger", valid().trigger(null)),
                Arguments.of("directories", valid().directories(null)),
                Arguments.of("targetBranch", valid().targetBranch(null)),
                Arguments.of("pullRequests", valid().pullRequests(null)),
                Arguments.of("errors", valid().errors(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubDependabotUpdateJobBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
