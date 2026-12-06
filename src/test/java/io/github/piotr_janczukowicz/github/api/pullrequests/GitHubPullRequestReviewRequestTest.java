package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPullRequestReviewRequestTest {

    @Test
    void constructor_shouldRefuseNull_whenUsersIsNull() {
        final GitHubPullRequestReviewRequestBuilder builder = GitHubPullRequestReviewRequestBuilder.builder(
                        PullRequestsCatalogFixtures.pullRequestReviewRequest())
                .users(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("users");
    }

    @Test
    void constructor_shouldRefuseNull_whenTeamsIsNull() {
        final GitHubPullRequestReviewRequestBuilder builder = GitHubPullRequestReviewRequestBuilder.builder(
                        PullRequestsCatalogFixtures.pullRequestReviewRequest())
                .teams(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("teams");
    }
}
