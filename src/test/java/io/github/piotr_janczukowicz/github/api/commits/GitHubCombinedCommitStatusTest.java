package io.github.piotr_janczukowicz.github.api.commits;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCombinedCommitStatusTest {

    private static GitHubCombinedCommitStatusBuilder valid() {
        return GitHubCombinedCommitStatusBuilder.builder(CommitsCatalogFixtures.combinedCommitStatus());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("state", valid().state(null)),
                Arguments.of("statuses", valid().statuses(null)),
                Arguments.of("sha", valid().sha(null)),
                Arguments.of("repository", valid().repository(null)),
                Arguments.of("commitUrl", valid().commitUrl(null)),
                Arguments.of("url", valid().url(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCombinedCommitStatusBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
