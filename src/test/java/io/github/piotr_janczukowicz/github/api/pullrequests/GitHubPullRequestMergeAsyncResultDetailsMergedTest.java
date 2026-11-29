package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPullRequestMergeAsyncResultDetailsMergedTest {

    @Test
    void constructor_shouldRefuseNull_whenMessageIsNull() {
        final GitHubPullRequestMergeAsyncResultDetailsMergedBuilder builder =
                GitHubPullRequestMergeAsyncResultDetailsMergedBuilder.builder(
                                PullrequestsCatalogFixtures.pullRequestMergeAsyncResultDetailsMerged())
                        .message(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("message");
    }

    @Test
    void constructor_shouldRefuseNull_whenShaIsNull() {
        final GitHubPullRequestMergeAsyncResultDetailsMergedBuilder builder =
                GitHubPullRequestMergeAsyncResultDetailsMergedBuilder.builder(
                                PullrequestsCatalogFixtures.pullRequestMergeAsyncResultDetailsMerged())
                        .sha(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sha");
    }
}
