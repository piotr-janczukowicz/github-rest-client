package io.github.piotr_janczukowicz.github.api.gists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubGistSimpleForkOfTest {

    private static GitHubGistSimpleForkOfBuilder valid() {
        return GitHubGistSimpleForkOfBuilder.builder(GistsCatalogFixtures.gistSimpleForkOf());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("url", valid().url(null)),
                Arguments.of("forksUrl", valid().forksUrl(null)),
                Arguments.of("commitsUrl", valid().commitsUrl(null)),
                Arguments.of("id", valid().id(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("gitPullUrl", valid().gitPullUrl(null)),
                Arguments.of("gitPushUrl", valid().gitPushUrl(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("files", valid().files(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("commentsUrl", valid().commentsUrl(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubGistSimpleForkOfBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
