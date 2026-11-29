package io.github.piotr_janczukowicz.github.api.branches;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubProtectedBranchPullRequestReviewTest {

    @Test
    void constructor_shouldRefuse_whenRequiredApprovingReviewCountIsBelowTheMinimum() {
        final GitHubProtectedBranchPullRequestReviewBuilder builder =
                GitHubProtectedBranchPullRequestReviewBuilder.builder(
                                BranchesCatalogFixtures.protectedBranchPullRequestReview())
                        .requiredApprovingReviewCount(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenRequiredApprovingReviewCountIsTheMinimum() {
        final GitHubProtectedBranchPullRequestReviewBuilder builder =
                GitHubProtectedBranchPullRequestReviewBuilder.builder(
                                BranchesCatalogFixtures.protectedBranchPullRequestReview())
                        .requiredApprovingReviewCount(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenRequiredApprovingReviewCountIsAboveTheMaximum() {
        final GitHubProtectedBranchPullRequestReviewBuilder builder =
                GitHubProtectedBranchPullRequestReviewBuilder.builder(
                                BranchesCatalogFixtures.protectedBranchPullRequestReview())
                        .requiredApprovingReviewCount(7);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenRequiredApprovingReviewCountIsTheMaximum() {
        final GitHubProtectedBranchPullRequestReviewBuilder builder =
                GitHubProtectedBranchPullRequestReviewBuilder.builder(
                                BranchesCatalogFixtures.protectedBranchPullRequestReview())
                        .requiredApprovingReviewCount(6);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
