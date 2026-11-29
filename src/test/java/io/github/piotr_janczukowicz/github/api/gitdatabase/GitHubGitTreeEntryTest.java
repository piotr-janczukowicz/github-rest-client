package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubGitTreeEntryTest {

    private static GitHubGitTreeEntryBuilder valid() {
        return GitHubGitTreeEntryBuilder.builder(GitDatabaseCatalogFixtures.gitTreeEntry());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("path", valid().path(null)),
                Arguments.of("mode", valid().mode(null)),
                Arguments.of("type", valid().type(null)),
                Arguments.of("sha", valid().sha(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubGitTreeEntryBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
