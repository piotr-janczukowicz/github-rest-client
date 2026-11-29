package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubGitCommitUserTest {

    private static GitHubGitCommitUserBuilder valid() {
        return GitHubGitCommitUserBuilder.builder(GitDatabaseCatalogFixtures.gitCommitUser());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("date", valid().date(null)),
                Arguments.of("email", valid().email(null)),
                Arguments.of("name", valid().name(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubGitCommitUserBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
