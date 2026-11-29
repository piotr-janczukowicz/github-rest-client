package io.github.piotr_janczukowicz.github.api.branches;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdateBranchProtectionRequiredPullRequestReviews(
        @Nullable GitHubUpdateBranchProtectionDismissalRestrictions dismissalRestrictions,
        @Nullable Boolean dismissStaleReviews,
        @Nullable Boolean requireCodeOwnerReviews,
        @Nullable Integer requiredApprovingReviewCount,
        @Nullable Boolean requireLastPushApproval,
        @Nullable GitHubUpdateBranchProtectionBypassPullRequestAllowances bypassPullRequestAllowances) {
    public GitHubUpdateBranchProtectionRequiredPullRequestReviews {
        requireBetween(requiredApprovingReviewCount, 0, 6, "requiredApprovingReviewCount");
    }
}
