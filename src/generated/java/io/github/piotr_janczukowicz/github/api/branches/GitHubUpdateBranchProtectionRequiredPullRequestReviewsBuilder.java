package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateBranchProtectionRequiredPullRequestReviewsBuilder {

    private GitHubUpdateBranchProtectionDismissalRestrictions dismissalRestrictions;
    private Boolean dismissStaleReviews;
    private Boolean requireCodeOwnerReviews;
    private Integer requiredApprovingReviewCount;
    private Boolean requireLastPushApproval;
    private GitHubUpdateBranchProtectionBypassPullRequestAllowances bypassPullRequestAllowances;

    private GitHubUpdateBranchProtectionRequiredPullRequestReviewsBuilder() {}

    public static GitHubUpdateBranchProtectionRequiredPullRequestReviewsBuilder builder() {
        return new GitHubUpdateBranchProtectionRequiredPullRequestReviewsBuilder();
    }

    public static GitHubUpdateBranchProtectionRequiredPullRequestReviewsBuilder builder(final GitHubUpdateBranchProtectionRequiredPullRequestReviews from) {
        return new GitHubUpdateBranchProtectionRequiredPullRequestReviewsBuilder()
                .dismissalRestrictions(from.dismissalRestrictions())
                .dismissStaleReviews(from.dismissStaleReviews())
                .requireCodeOwnerReviews(from.requireCodeOwnerReviews())
                .requiredApprovingReviewCount(from.requiredApprovingReviewCount())
                .requireLastPushApproval(from.requireLastPushApproval())
                .bypassPullRequestAllowances(from.bypassPullRequestAllowances());
    }

    public GitHubUpdateBranchProtectionRequiredPullRequestReviewsBuilder dismissalRestrictions(final GitHubUpdateBranchProtectionDismissalRestrictions dismissalRestrictions) {
        this.dismissalRestrictions = dismissalRestrictions;
        return this;
    }

    public GitHubUpdateBranchProtectionRequiredPullRequestReviewsBuilder dismissStaleReviews(final Boolean dismissStaleReviews) {
        this.dismissStaleReviews = dismissStaleReviews;
        return this;
    }

    public GitHubUpdateBranchProtectionRequiredPullRequestReviewsBuilder requireCodeOwnerReviews(final Boolean requireCodeOwnerReviews) {
        this.requireCodeOwnerReviews = requireCodeOwnerReviews;
        return this;
    }

    public GitHubUpdateBranchProtectionRequiredPullRequestReviewsBuilder requiredApprovingReviewCount(final Integer requiredApprovingReviewCount) {
        this.requiredApprovingReviewCount = requiredApprovingReviewCount;
        return this;
    }

    public GitHubUpdateBranchProtectionRequiredPullRequestReviewsBuilder requireLastPushApproval(final Boolean requireLastPushApproval) {
        this.requireLastPushApproval = requireLastPushApproval;
        return this;
    }

    public GitHubUpdateBranchProtectionRequiredPullRequestReviewsBuilder bypassPullRequestAllowances(final GitHubUpdateBranchProtectionBypassPullRequestAllowances bypassPullRequestAllowances) {
        this.bypassPullRequestAllowances = bypassPullRequestAllowances;
        return this;
    }

    public GitHubUpdateBranchProtectionRequiredPullRequestReviews build() {
        return new GitHubUpdateBranchProtectionRequiredPullRequestReviews(dismissalRestrictions, dismissStaleReviews, requireCodeOwnerReviews, requiredApprovingReviewCount, requireLastPushApproval, bypassPullRequestAllowances);
    }
}
