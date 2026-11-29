package io.github.piotr_janczukowicz.github.api.gists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateCommentPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenBodyIsNull() {
        final GitHubCreateCommentPayloadBuilder builder = GitHubCreateCommentPayloadBuilder.builder(
                        GistsCatalogFixtures.createCommentPayload())
                .body(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("body");
    }

    @Test
    void constructor_shouldRefuse_whenBodyIsTooLong() {
        final GitHubCreateCommentPayloadBuilder builder = GitHubCreateCommentPayloadBuilder.builder(
                        GistsCatalogFixtures.createCommentPayload())
                .body("x".repeat(65_536));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenBodyHasTheMaximumLength() {
        final GitHubCreateCommentPayloadBuilder builder = GitHubCreateCommentPayloadBuilder.builder(
                        GistsCatalogFixtures.createCommentPayload())
                .body("x".repeat(65_535));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
