package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateReviewCommentReplyPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenBodyIsNull() {
        final GitHubCreateReviewCommentReplyPayloadBuilder builder =
                GitHubCreateReviewCommentReplyPayloadBuilder.builder(
                                PullrequestsCatalogFixtures.createReviewCommentReplyPayload())
                        .body(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("body");
    }

    @Test
    void constructor_shouldRefuseBlank_whenBodyIsBlank() {
        final GitHubCreateReviewCommentReplyPayloadBuilder builder =
                GitHubCreateReviewCommentReplyPayloadBuilder.builder(
                                PullrequestsCatalogFixtures.createReviewCommentReplyPayload())
                        .body(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("body");
    }
}
