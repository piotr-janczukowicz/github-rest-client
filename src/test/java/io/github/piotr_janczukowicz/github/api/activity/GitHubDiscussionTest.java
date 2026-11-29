package io.github.piotr_janczukowicz.github.api.activity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubDiscussionTest {

    private static GitHubDiscussionBuilder valid() {
        return GitHubDiscussionBuilder.builder(ActivityCatalogFixtures.discussion());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("body", valid().body(null)),
                Arguments.of("category", valid().category(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("repositoryUrl", valid().repositoryUrl(null)),
                Arguments.of("state", valid().state(null)),
                Arguments.of("title", valid().title(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubDiscussionBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
