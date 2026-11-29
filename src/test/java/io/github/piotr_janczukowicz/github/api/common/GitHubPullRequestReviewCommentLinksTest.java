package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubPullRequestReviewCommentLinksTest {

    private static GitHubPullRequestReviewCommentLinksBuilder valid() {
        return GitHubPullRequestReviewCommentLinksBuilder.builder(
                CommonCatalogFixtures.pullRequestReviewCommentLinks());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("self", valid().self(null)),
                Arguments.of("html", valid().html(null)),
                Arguments.of("pullRequest", valid().pullRequest(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubPullRequestReviewCommentLinksBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
