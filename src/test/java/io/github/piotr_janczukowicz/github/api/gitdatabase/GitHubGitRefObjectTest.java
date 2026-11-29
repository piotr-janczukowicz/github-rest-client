package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubGitRefObjectTest {

    private static GitHubGitRefObjectBuilder valid() {
        return GitHubGitRefObjectBuilder.builder(GitDatabaseCatalogFixtures.gitRefObject());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("type", valid().type(null)),
                Arguments.of("sha", valid().sha(null)),
                Arguments.of("url", valid().url(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubGitRefObjectBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenShaIsTooShort() {
        final GitHubGitRefObjectBuilder builder = GitHubGitRefObjectBuilder.builder(
                        GitDatabaseCatalogFixtures.gitRefObject())
                .sha("x".repeat(39));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenShaHasTheExactLength() {
        final GitHubGitRefObjectBuilder builder = GitHubGitRefObjectBuilder.builder(
                        GitDatabaseCatalogFixtures.gitRefObject())
                .sha("x".repeat(40));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenShaIsTooLong() {
        final GitHubGitRefObjectBuilder builder = GitHubGitRefObjectBuilder.builder(
                        GitDatabaseCatalogFixtures.gitRefObject())
                .sha("x".repeat(41));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }
}
