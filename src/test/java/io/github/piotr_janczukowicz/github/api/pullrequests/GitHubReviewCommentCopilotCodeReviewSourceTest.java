package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubReviewCommentCopilotCodeReviewSourceTest {

    @Test
    void constructor_shouldRefuseNull_whenKindIsNull() {
        final GitHubReviewCommentCopilotCodeReviewSourceBuilder builder =
                GitHubReviewCommentCopilotCodeReviewSourceBuilder.builder(
                                PullRequestsCatalogFixtures.reviewCommentCopilotCodeReviewSource())
                        .kind(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("kind");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubReviewCommentCopilotCodeReviewSourceBuilder builder =
                GitHubReviewCommentCopilotCodeReviewSourceBuilder.builder(
                                PullRequestsCatalogFixtures.reviewCommentCopilotCodeReviewSource())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }
}
