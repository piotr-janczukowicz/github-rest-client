package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubPullRequestReviewTest {

    private static GitHubPullRequestReviewBuilder valid() {
        return GitHubPullRequestReviewBuilder.builder(PullrequestsCatalogFixtures.pullRequestReview());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("body", valid().body(null)),
                Arguments.of("state", valid().state(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("pullRequestUrl", valid().pullRequestUrl(null)),
                Arguments.of("links", valid().links(null)),
                Arguments.of("authorAssociation", valid().authorAssociation(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubPullRequestReviewBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
