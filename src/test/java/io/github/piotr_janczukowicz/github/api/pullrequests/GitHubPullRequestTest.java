package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubPullRequestTest {

    private static GitHubPullRequestBuilder valid() {
        return GitHubPullRequestBuilder.builder(PullRequestsCatalogFixtures.pullRequest());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("url", valid().url(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("diffUrl", valid().diffUrl(null)),
                Arguments.of("patchUrl", valid().patchUrl(null)),
                Arguments.of("issueUrl", valid().issueUrl(null)),
                Arguments.of("commitsUrl", valid().commitsUrl(null)),
                Arguments.of("reviewCommentsUrl", valid().reviewCommentsUrl(null)),
                Arguments.of("reviewCommentUrl", valid().reviewCommentUrl(null)),
                Arguments.of("commentsUrl", valid().commentsUrl(null)),
                Arguments.of("statusesUrl", valid().statusesUrl(null)),
                Arguments.of("state", valid().state(null)),
                Arguments.of("title", valid().title(null)),
                Arguments.of("user", valid().user(null)),
                Arguments.of("labels", valid().labels(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("head", valid().head(null)),
                Arguments.of("base", valid().base(null)),
                Arguments.of("links", valid().links(null)),
                Arguments.of("authorAssociation", valid().authorAssociation(null)),
                Arguments.of("mergeableState", valid().mergeableState(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubPullRequestBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
