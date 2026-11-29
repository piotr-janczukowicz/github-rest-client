package io.github.piotr_janczukowicz.github.api.checks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCheckRunTest {

    private static GitHubCheckRunBuilder valid() {
        return GitHubCheckRunBuilder.builder(ChecksCatalogFixtures.checkRun());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("headSha", valid().headSha(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("status", valid().status(null)),
                Arguments.of("output", valid().output(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("pullRequests", valid().pullRequests(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCheckRunBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
