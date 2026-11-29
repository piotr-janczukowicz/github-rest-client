package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubRepositoryRulePullRequestParameters(
        @Nullable List<GitHubRepositoryRulePullRequestAllowedMergeMethod> allowedMergeMethods,
        boolean dismissStaleReviewsOnPush,
        @Nullable GitHubRepositoryRuleParamsDismissalRestriction dismissalRestriction,
        boolean requireCodeOwnerReview,
        @Nullable Boolean requireExtraApprovalForUnattributedChanges,
        boolean requireLastPushApproval,
        int requiredApprovingReviewCount,
        boolean requiredReviewThreadResolution,
        @Nullable List<GitHubRepositoryRuleParamsRequiredReviewerConfiguration> requiredReviewers) {
    public GitHubRepositoryRulePullRequestParameters {
        allowedMergeMethods = ListUtils.copy(allowedMergeMethods);
        requireBetween(requiredApprovingReviewCount, 0, 10, "requiredApprovingReviewCount");
        requiredReviewers = ListUtils.copy(requiredReviewers);
    }
}
