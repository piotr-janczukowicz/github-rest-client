package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPullRequestReviewLinksTest {

    @Test
    void constructor_shouldRefuseNull_whenHtmlIsNull() {
        final GitHubPullRequestReviewLinksBuilder builder = GitHubPullRequestReviewLinksBuilder.builder(
                        PullrequestsCatalogFixtures.pullRequestReviewLinks())
                .html(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("html");
    }

    @Test
    void constructor_shouldRefuseNull_whenPullRequestIsNull() {
        final GitHubPullRequestReviewLinksBuilder builder = GitHubPullRequestReviewLinksBuilder.builder(
                        PullrequestsCatalogFixtures.pullRequestReviewLinks())
                .pullRequest(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pullRequest");
    }
}
