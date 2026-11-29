package io.github.piotr_janczukowicz.github.api.activity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubPullRequestReviewCommentEventTest {

    private static GitHubPullRequestReviewCommentEventBuilder valid() {
        return GitHubPullRequestReviewCommentEventBuilder.builder(
                ActivityCatalogFixtures.pullRequestReviewCommentEvent());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("action", valid().action(null)),
                Arguments.of("pullRequest", valid().pullRequest(null)),
                Arguments.of("comment", valid().comment(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubPullRequestReviewCommentEventBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
