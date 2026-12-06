package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPullRequestStackMinimalPullRequestTest {

    @Test
    void constructor_shouldRefuseNull_whenStateIsNull() {
        final GitHubPullRequestStackMinimalPullRequestBuilder builder =
                GitHubPullRequestStackMinimalPullRequestBuilder.builder(
                                PullRequestsCatalogFixtures.pullRequestStackMinimalPullRequest())
                        .state(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("state");
    }

    @Test
    void constructor_shouldRefuseNull_whenHeadIsNull() {
        final GitHubPullRequestStackMinimalPullRequestBuilder builder =
                GitHubPullRequestStackMinimalPullRequestBuilder.builder(
                                PullRequestsCatalogFixtures.pullRequestStackMinimalPullRequest())
                        .head(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("head");
    }
}
