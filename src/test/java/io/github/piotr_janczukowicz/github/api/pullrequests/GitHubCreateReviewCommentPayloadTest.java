package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCreateReviewCommentPayloadTest {

    private static GitHubCreateReviewCommentPayloadBuilder valid() {
        return GitHubCreateReviewCommentPayloadBuilder.builder(
                PullrequestsCatalogFixtures.createReviewCommentPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("body", valid().body(null)),
                Arguments.of("commitId", valid().commitId(null)),
                Arguments.of("path", valid().path(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCreateReviewCommentPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuseBlank_whenBodyIsBlank() {
        final GitHubCreateReviewCommentPayloadBuilder builder = GitHubCreateReviewCommentPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.createReviewCommentPayload())
                .body(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("body");
    }

    @Test
    void constructor_shouldRefuseBlank_whenCommitIdIsBlank() {
        final GitHubCreateReviewCommentPayloadBuilder builder = GitHubCreateReviewCommentPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.createReviewCommentPayload())
                .commitId(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("commitId");
    }

    @Test
    void constructor_shouldRefuseBlank_whenPathIsBlank() {
        final GitHubCreateReviewCommentPayloadBuilder builder = GitHubCreateReviewCommentPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.createReviewCommentPayload())
                .path(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("path");
    }
}
