package io.github.piotr_janczukowicz.github.api.activity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubReleaseEventReleaseTest {

    private static GitHubReleaseEventReleaseBuilder valid() {
        return GitHubReleaseEventReleaseBuilder.builder(ActivityCatalogFixtures.releaseEventRelease());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("url", valid().url(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("assetsUrl", valid().assetsUrl(null)),
                Arguments.of("uploadUrl", valid().uploadUrl(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("tagName", valid().tagName(null)),
                Arguments.of("targetCommitish", valid().targetCommitish(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("author", valid().author(null)),
                Arguments.of("assets", valid().assets(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubReleaseEventReleaseBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
