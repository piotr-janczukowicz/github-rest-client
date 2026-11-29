package io.github.piotr_janczukowicz.github.api.activity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubPullRequestReviewCommentEventCommentLinksTest {

    private static GitHubPullRequestReviewCommentEventCommentLinksBuilder valid() {
        return GitHubPullRequestReviewCommentEventCommentLinksBuilder.builder(
                ActivityCatalogFixtures.pullRequestReviewCommentEventCommentLinks());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("html", valid().html(null)),
                Arguments.of("pullRequest", valid().pullRequest(null)),
                Arguments.of("self", valid().self(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubPullRequestReviewCommentEventCommentLinksBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
