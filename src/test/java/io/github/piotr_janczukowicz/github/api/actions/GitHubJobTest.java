package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubJobTest {

    private static GitHubJobBuilder valid() {
        return GitHubJobBuilder.builder(ActionsCatalogFixtures.job());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("runUrl", valid().runUrl(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("headSha", valid().headSha(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("status", valid().status(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("startedAt", valid().startedAt(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("checkRunUrl", valid().checkRunUrl(null)),
                Arguments.of("labels", valid().labels(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubJobBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
