package io.github.piotr_janczukowicz.github.api.branches;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateBranchProtectionRequiredPullRequestReviewsTest {

    @Test
    void constructor_shouldRefuse_whenRequiredApprovingReviewCountIsBelowTheMinimum() {
        final GitHubUpdateBranchProtectionRequiredPullRequestReviewsBuilder builder =
                GitHubUpdateBranchProtectionRequiredPullRequestReviewsBuilder.builder(
                                BranchesCatalogFixtures.updateBranchProtectionRequiredPullRequestReviews())
                        .requiredApprovingReviewCount(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenRequiredApprovingReviewCountIsTheMinimum() {
        final GitHubUpdateBranchProtectionRequiredPullRequestReviewsBuilder builder =
                GitHubUpdateBranchProtectionRequiredPullRequestReviewsBuilder.builder(
                                BranchesCatalogFixtures.updateBranchProtectionRequiredPullRequestReviews())
                        .requiredApprovingReviewCount(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenRequiredApprovingReviewCountIsAboveTheMaximum() {
        final GitHubUpdateBranchProtectionRequiredPullRequestReviewsBuilder builder =
                GitHubUpdateBranchProtectionRequiredPullRequestReviewsBuilder.builder(
                                BranchesCatalogFixtures.updateBranchProtectionRequiredPullRequestReviews())
                        .requiredApprovingReviewCount(7);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenRequiredApprovingReviewCountIsTheMaximum() {
        final GitHubUpdateBranchProtectionRequiredPullRequestReviewsBuilder builder =
                GitHubUpdateBranchProtectionRequiredPullRequestReviewsBuilder.builder(
                                BranchesCatalogFixtures.updateBranchProtectionRequiredPullRequestReviews())
                        .requiredApprovingReviewCount(6);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
