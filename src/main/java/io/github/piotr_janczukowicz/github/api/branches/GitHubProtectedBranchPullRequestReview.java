package io.github.piotr_janczukowicz.github.api.branches;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubProtectedBranchPullRequestReview(
        @Nullable String url,
        @Nullable GitHubProtectedBranchPullRequestReviewDismissalRestrictions dismissalRestrictions,
        @Nullable GitHubProtectedBranchPullRequestReviewBypassPullRequestAllowances bypassPullRequestAllowances,
        boolean dismissStaleReviews,
        boolean requireCodeOwnerReviews,
        @Nullable Integer requiredApprovingReviewCount,
        @Nullable Boolean requireLastPushApproval) {
    public GitHubProtectedBranchPullRequestReview {
        requireBetween(requiredApprovingReviewCount, 0, 6, "requiredApprovingReviewCount");
    }
}
