package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPullRequestMergeResultTest {

    @Test
    void constructor_shouldRefuseNull_whenShaIsNull() {
        final GitHubPullRequestMergeResultBuilder builder = GitHubPullRequestMergeResultBuilder.builder(
                        PullrequestsCatalogFixtures.pullRequestMergeResult())
                .sha(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sha");
    }

    @Test
    void constructor_shouldRefuseNull_whenMessageIsNull() {
        final GitHubPullRequestMergeResultBuilder builder = GitHubPullRequestMergeResultBuilder.builder(
                        PullrequestsCatalogFixtures.pullRequestMergeResult())
                .message(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("message");
    }
}
