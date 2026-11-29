package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubTimelineCommitTreeTest {

    @Test
    void constructor_shouldRefuseNull_whenShaIsNull() {
        final GitHubTimelineCommitTreeBuilder builder = GitHubTimelineCommitTreeBuilder.builder(
                        IssuesCatalogFixtures.timelineCommitTree())
                .sha(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sha");
    }

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitHubTimelineCommitTreeBuilder builder = GitHubTimelineCommitTreeBuilder.builder(
                        IssuesCatalogFixtures.timelineCommitTree())
                .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }
}
