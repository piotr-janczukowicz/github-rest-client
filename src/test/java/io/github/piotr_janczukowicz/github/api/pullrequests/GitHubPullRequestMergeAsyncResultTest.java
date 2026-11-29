package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPullRequestMergeAsyncResultTest {

    @Test
    void constructor_shouldRefuseNull_whenStatusIsNull() {
        final GitHubPullRequestMergeAsyncResultBuilder builder = GitHubPullRequestMergeAsyncResultBuilder.builder(
                        PullrequestsCatalogFixtures.pullRequestMergeAsyncResult())
                .status(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("status");
    }

    @Test
    void constructor_shouldRefuseNull_whenDetailsIsNull() {
        final GitHubPullRequestMergeAsyncResultBuilder builder = GitHubPullRequestMergeAsyncResultBuilder.builder(
                        PullrequestsCatalogFixtures.pullRequestMergeAsyncResult())
                .details(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("details");
    }
}
