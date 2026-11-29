package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubPullRequestSimpleLinksTest {

    private static GitHubPullRequestSimpleLinksBuilder valid() {
        return GitHubPullRequestSimpleLinksBuilder.builder(CommonCatalogFixtures.pullRequestSimpleLinks());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("comments", valid().comments(null)),
                Arguments.of("commits", valid().commits(null)),
                Arguments.of("statuses", valid().statuses(null)),
                Arguments.of("html", valid().html(null)),
                Arguments.of("issue", valid().issue(null)),
                Arguments.of("reviewComments", valid().reviewComments(null)),
                Arguments.of("reviewComment", valid().reviewComment(null)),
                Arguments.of("selfLink", valid().selfLink(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubPullRequestSimpleLinksBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
