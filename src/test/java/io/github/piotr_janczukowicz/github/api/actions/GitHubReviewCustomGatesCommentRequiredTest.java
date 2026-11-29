package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubReviewCustomGatesCommentRequiredTest {

    @Test
    void constructor_shouldRefuseNull_whenEnvironmentNameIsNull() {
        final GitHubReviewCustomGatesCommentRequiredBuilder builder =
                GitHubReviewCustomGatesCommentRequiredBuilder.builder(
                                ActionsCatalogFixtures.reviewCustomGatesCommentRequired())
                        .environmentName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("environmentName");
    }

    @Test
    void constructor_shouldRefuseNull_whenCommentIsNull() {
        final GitHubReviewCustomGatesCommentRequiredBuilder builder =
                GitHubReviewCustomGatesCommentRequiredBuilder.builder(
                                ActionsCatalogFixtures.reviewCustomGatesCommentRequired())
                        .comment(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("comment");
    }
}
