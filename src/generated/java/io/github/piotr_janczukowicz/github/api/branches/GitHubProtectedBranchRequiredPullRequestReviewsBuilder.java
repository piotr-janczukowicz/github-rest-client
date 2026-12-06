package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProtectedBranchRequiredPullRequestReviewsBuilder {

    private String url;
    private Boolean dismissStaleReviews;
    private Boolean requireCodeOwnerReviews;
    private Integer requiredApprovingReviewCount;
    private Boolean requireLastPushApproval;
    private GitHubProtectedBranchDismissalRestrictions dismissalRestrictions;
    private GitHubProtectedBranchBypassPullRequestAllowances bypassPullRequestAllowances;

    private GitHubProtectedBranchRequiredPullRequestReviewsBuilder() {}

    public static GitHubProtectedBranchRequiredPullRequestReviewsBuilder builder() {
        return new GitHubProtectedBranchRequiredPullRequestReviewsBuilder();
    }

    public static GitHubProtectedBranchRequiredPullRequestReviewsBuilder builder(final GitHubProtectedBranchRequiredPullRequestReviews from) {
        return new GitHubProtectedBranchRequiredPullRequestReviewsBuilder()
                .url(from.url())
                .dismissStaleReviews(from.dismissStaleReviews())
                .requireCodeOwnerReviews(from.requireCodeOwnerReviews())
                .requiredApprovingReviewCount(from.requiredApprovingReviewCount())
                .requireLastPushApproval(from.requireLastPushApproval())
                .dismissalRestrictions(from.dismissalRestrictions())
                .bypassPullRequestAllowances(from.bypassPullRequestAllowances());
    }

    public GitHubProtectedBranchRequiredPullRequestReviewsBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubProtectedBranchRequiredPullRequestReviewsBuilder dismissStaleReviews(final Boolean dismissStaleReviews) {
        this.dismissStaleReviews = dismissStaleReviews;
        return this;
    }

    public GitHubProtectedBranchRequiredPullRequestReviewsBuilder requireCodeOwnerReviews(final Boolean requireCodeOwnerReviews) {
        this.requireCodeOwnerReviews = requireCodeOwnerReviews;
        return this;
    }

    public GitHubProtectedBranchRequiredPullRequestReviewsBuilder requiredApprovingReviewCount(final Integer requiredApprovingReviewCount) {
        this.requiredApprovingReviewCount = requiredApprovingReviewCount;
        return this;
    }

    public GitHubProtectedBranchRequiredPullRequestReviewsBuilder requireLastPushApproval(final Boolean requireLastPushApproval) {
        this.requireLastPushApproval = requireLastPushApproval;
        return this;
    }

    public GitHubProtectedBranchRequiredPullRequestReviewsBuilder dismissalRestrictions(final GitHubProtectedBranchDismissalRestrictions dismissalRestrictions) {
        this.dismissalRestrictions = dismissalRestrictions;
        return this;
    }

    public GitHubProtectedBranchRequiredPullRequestReviewsBuilder bypassPullRequestAllowances(final GitHubProtectedBranchBypassPullRequestAllowances bypassPullRequestAllowances) {
        this.bypassPullRequestAllowances = bypassPullRequestAllowances;
        return this;
    }

    public GitHubProtectedBranchRequiredPullRequestReviews build() {
        return new GitHubProtectedBranchRequiredPullRequestReviews(url, dismissStaleReviews, requireCodeOwnerReviews, requiredApprovingReviewCount, requireLastPushApproval, dismissalRestrictions, bypassPullRequestAllowances);
    }
}
