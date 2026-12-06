package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateReviewCommentItemPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenPathIsNull() {
        final GitHubCreateReviewCommentItemPayloadBuilder builder = GitHubCreateReviewCommentItemPayloadBuilder.builder(
                        PullRequestsCatalogFixtures.createReviewCommentItemPayload())
                .path(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("path");
    }

    @Test
    void constructor_shouldRefuseNull_whenBodyIsNull() {
        final GitHubCreateReviewCommentItemPayloadBuilder builder = GitHubCreateReviewCommentItemPayloadBuilder.builder(
                        PullRequestsCatalogFixtures.createReviewCommentItemPayload())
                .body(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("body");
    }
}
