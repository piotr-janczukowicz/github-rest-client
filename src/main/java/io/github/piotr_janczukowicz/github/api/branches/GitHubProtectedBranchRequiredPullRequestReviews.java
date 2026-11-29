package io.github.piotr_janczukowicz.github.api.branches;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubProtectedBranchRequiredPullRequestReviews(
        String url,
        @Nullable Boolean dismissStaleReviews,
        @Nullable Boolean requireCodeOwnerReviews,
        @Nullable Integer requiredApprovingReviewCount,
        @Nullable Boolean requireLastPushApproval,
        @Nullable GitHubProtectedBranchDismissalRestrictions dismissalRestrictions,
        @Nullable GitHubProtectedBranchBypassPullRequestAllowances bypassPullRequestAllowances) {
    public GitHubProtectedBranchRequiredPullRequestReviews {
        requireNonNull(url, "url");
    }
}
