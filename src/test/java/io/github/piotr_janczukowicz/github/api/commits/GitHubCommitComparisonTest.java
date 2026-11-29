package io.github.piotr_janczukowicz.github.api.commits;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCommitComparisonTest {

    private static GitHubCommitComparisonBuilder valid() {
        return GitHubCommitComparisonBuilder.builder(CommitsCatalogFixtures.commitComparison());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("url", valid().url(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("permalinkUrl", valid().permalinkUrl(null)),
                Arguments.of("diffUrl", valid().diffUrl(null)),
                Arguments.of("patchUrl", valid().patchUrl(null)),
                Arguments.of("baseCommit", valid().baseCommit(null)),
                Arguments.of("mergeBaseCommit", valid().mergeBaseCommit(null)),
                Arguments.of("status", valid().status(null)),
                Arguments.of("commits", valid().commits(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCommitComparisonBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
