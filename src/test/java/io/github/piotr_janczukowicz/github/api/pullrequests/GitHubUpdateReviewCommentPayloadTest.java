package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateReviewCommentPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenBodyIsNull() {
        final GitHubUpdateReviewCommentPayloadBuilder builder = GitHubUpdateReviewCommentPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.updateReviewCommentPayload())
                .body(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("body");
    }

    @Test
    void constructor_shouldRefuseBlank_whenBodyIsBlank() {
        final GitHubUpdateReviewCommentPayloadBuilder builder = GitHubUpdateReviewCommentPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.updateReviewCommentPayload())
                .body(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("body");
    }
}
