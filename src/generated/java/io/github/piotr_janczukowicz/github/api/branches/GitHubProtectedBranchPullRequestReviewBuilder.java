package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProtectedBranchPullRequestReviewBuilder {

    private String url;
    private GitHubProtectedBranchPullRequestReviewDismissalRestrictions dismissalRestrictions;
    private GitHubProtectedBranchPullRequestReviewBypassPullRequestAllowances bypassPullRequestAllowances;
    private boolean dismissStaleReviews;
    private boolean requireCodeOwnerReviews;
    private Integer requiredApprovingReviewCount;
    private Boolean requireLastPushApproval;

    private GitHubProtectedBranchPullRequestReviewBuilder() {}

    public static GitHubProtectedBranchPullRequestReviewBuilder builder() {
        return new GitHubProtectedBranchPullRequestReviewBuilder();
    }

    public static GitHubProtectedBranchPullRequestReviewBuilder builder(final GitHubProtectedBranchPullRequestReview from) {
        return new GitHubProtectedBranchPullRequestReviewBuilder()
                .url(from.url())
                .dismissalRestrictions(from.dismissalRestrictions())
                .bypassPullRequestAllowances(from.bypassPullRequestAllowances())
                .dismissStaleReviews(from.dismissStaleReviews())
                .requireCodeOwnerReviews(from.requireCodeOwnerReviews())
                .requiredApprovingReviewCount(from.requiredApprovingReviewCount())
                .requireLastPushApproval(from.requireLastPushApproval());
    }

    public GitHubProtectedBranchPullRequestReviewBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubProtectedBranchPullRequestReviewBuilder dismissalRestrictions(final GitHubProtectedBranchPullRequestReviewDismissalRestrictions dismissalRestrictions) {
        this.dismissalRestrictions = dismissalRestrictions;
        return this;
    }

    public GitHubProtectedBranchPullRequestReviewBuilder bypassPullRequestAllowances(final GitHubProtectedBranchPullRequestReviewBypassPullRequestAllowances bypassPullRequestAllowances) {
        this.bypassPullRequestAllowances = bypassPullRequestAllowances;
        return this;
    }

    public GitHubProtectedBranchPullRequestReviewBuilder dismissStaleReviews(final boolean dismissStaleReviews) {
        this.dismissStaleReviews = dismissStaleReviews;
        return this;
    }

    public GitHubProtectedBranchPullRequestReviewBuilder requireCodeOwnerReviews(final boolean requireCodeOwnerReviews) {
        this.requireCodeOwnerReviews = requireCodeOwnerReviews;
        return this;
    }

    public GitHubProtectedBranchPullRequestReviewBuilder requiredApprovingReviewCount(final Integer requiredApprovingReviewCount) {
        this.requiredApprovingReviewCount = requiredApprovingReviewCount;
        return this;
    }

    public GitHubProtectedBranchPullRequestReviewBuilder requireLastPushApproval(final Boolean requireLastPushApproval) {
        this.requireLastPushApproval = requireLastPushApproval;
        return this;
    }

    public GitHubProtectedBranchPullRequestReview build() {
        return new GitHubProtectedBranchPullRequestReview(url, dismissalRestrictions, bypassPullRequestAllowances, dismissStaleReviews, requireCodeOwnerReviews, requiredApprovingReviewCount, requireLastPushApproval);
    }
}
