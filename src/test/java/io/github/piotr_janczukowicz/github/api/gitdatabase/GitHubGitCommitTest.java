package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubGitCommitTest {

    private static GitHubGitCommitBuilder valid() {
        return GitHubGitCommitBuilder.builder(GitDatabaseCatalogFixtures.gitCommit());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("sha", valid().sha(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("author", valid().author(null)),
                Arguments.of("committer", valid().committer(null)),
                Arguments.of("message", valid().message(null)),
                Arguments.of("tree", valid().tree(null)),
                Arguments.of("parents", valid().parents(null)),
                Arguments.of("verification", valid().verification(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubGitCommitBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
