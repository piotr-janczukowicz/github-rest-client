package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdatePullRequestReviewProtectionPayloadBuilder {

    private GitHubUpdateBranchProtectionDismissalRestrictions dismissalRestrictions;
    private Boolean dismissStaleReviews;
    private Boolean requireCodeOwnerReviews;
    private Integer requiredApprovingReviewCount;
    private Boolean requireLastPushApproval;
    private GitHubUpdateBranchProtectionBypassPullRequestAllowances bypassPullRequestAllowances;

    private GitHubUpdatePullRequestReviewProtectionPayloadBuilder() {}

    public static GitHubUpdatePullRequestReviewProtectionPayloadBuilder builder() {
        return new GitHubUpdatePullRequestReviewProtectionPayloadBuilder();
    }

    public static GitHubUpdatePullRequestReviewProtectionPayloadBuilder builder(final GitHubUpdatePullRequestReviewProtectionPayload from) {
        return new GitHubUpdatePullRequestReviewProtectionPayloadBuilder()
                .dismissalRestrictions(from.dismissalRestrictions())
                .dismissStaleReviews(from.dismissStaleReviews())
                .requireCodeOwnerReviews(from.requireCodeOwnerReviews())
                .requiredApprovingReviewCount(from.requiredApprovingReviewCount())
                .requireLastPushApproval(from.requireLastPushApproval())
                .bypassPullRequestAllowances(from.bypassPullRequestAllowances());
    }

    public GitHubUpdatePullRequestReviewProtectionPayloadBuilder dismissalRestrictions(final GitHubUpdateBranchProtectionDismissalRestrictions dismissalRestrictions) {
        this.dismissalRestrictions = dismissalRestrictions;
        return this;
    }

    public GitHubUpdatePullRequestReviewProtectionPayloadBuilder dismissStaleReviews(final Boolean dismissStaleReviews) {
        this.dismissStaleReviews = dismissStaleReviews;
        return this;
    }

    public GitHubUpdatePullRequestReviewProtectionPayloadBuilder requireCodeOwnerReviews(final Boolean requireCodeOwnerReviews) {
        this.requireCodeOwnerReviews = requireCodeOwnerReviews;
        return this;
    }

    public GitHubUpdatePullRequestReviewProtectionPayloadBuilder requiredApprovingReviewCount(final Integer requiredApprovingReviewCount) {
        this.requiredApprovingReviewCount = requiredApprovingReviewCount;
        return this;
    }

    public GitHubUpdatePullRequestReviewProtectionPayloadBuilder requireLastPushApproval(final Boolean requireLastPushApproval) {
        this.requireLastPushApproval = requireLastPushApproval;
        return this;
    }

    public GitHubUpdatePullRequestReviewProtectionPayloadBuilder bypassPullRequestAllowances(final GitHubUpdateBranchProtectionBypassPullRequestAllowances bypassPullRequestAllowances) {
        this.bypassPullRequestAllowances = bypassPullRequestAllowances;
        return this;
    }

    public GitHubUpdatePullRequestReviewProtectionPayload build() {
        return new GitHubUpdatePullRequestReviewProtectionPayload(dismissalRestrictions, dismissStaleReviews, requireCodeOwnerReviews, requiredApprovingReviewCount, requireLastPushApproval, bypassPullRequestAllowances);
    }
}
