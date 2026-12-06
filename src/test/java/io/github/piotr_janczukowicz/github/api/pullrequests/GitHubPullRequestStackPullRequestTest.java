package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubPullRequestStackPullRequestTest {

    private static GitHubPullRequestStackPullRequestBuilder valid() {
        return GitHubPullRequestStackPullRequestBuilder.builder(
                PullRequestsCatalogFixtures.pullRequestStackPullRequest());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("url", valid().url(null)),
                Arguments.of("head", valid().head(null)),
                Arguments.of("base", valid().base(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("title", valid().title(null)),
                Arguments.of("state", valid().state(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubPullRequestStackPullRequestBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
