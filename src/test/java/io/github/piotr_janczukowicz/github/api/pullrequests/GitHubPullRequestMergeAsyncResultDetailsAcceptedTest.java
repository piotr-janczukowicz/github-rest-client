package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubPullRequestMergeAsyncResultDetailsAcceptedTest {

    private static GitHubPullRequestMergeAsyncResultDetailsAcceptedBuilder valid() {
        return GitHubPullRequestMergeAsyncResultDetailsAcceptedBuilder.builder(
                PullrequestsCatalogFixtures.pullRequestMergeAsyncResultDetailsAccepted());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("message", valid().message(null)),
                Arguments.of("uuid", valid().uuid(null)),
                Arguments.of("mergeMethod", valid().mergeMethod(null)),
                Arguments.of("mergeAction", valid().mergeAction(null)),
                Arguments.of("expectedHeadSha", valid().expectedHeadSha(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubPullRequestMergeAsyncResultDetailsAcceptedBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
