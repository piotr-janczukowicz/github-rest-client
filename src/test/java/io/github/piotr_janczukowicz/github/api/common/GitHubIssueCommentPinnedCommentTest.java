package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssueCommentPinnedCommentTest {

    @Test
    void constructor_shouldRefuseNull_whenPinnedAtIsNull() {
        final GitHubIssueCommentPinnedCommentBuilder builder = GitHubIssueCommentPinnedCommentBuilder.builder(
                        CommonCatalogFixtures.issueCommentPinnedComment())
                .pinnedAt(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pinnedAt");
    }
}
