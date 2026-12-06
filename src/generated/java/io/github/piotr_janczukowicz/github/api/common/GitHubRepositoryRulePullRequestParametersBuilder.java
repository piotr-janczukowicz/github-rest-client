package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryRulePullRequestParametersBuilder {

    private List<GitHubRepositoryRulePullRequestAllowedMergeMethod> allowedMergeMethods;
    private boolean dismissStaleReviewsOnPush;
    private GitHubRepositoryRuleParamsDismissalRestriction dismissalRestriction;
    private boolean requireCodeOwnerReview;
    private Boolean requireExtraApprovalForUnattributedChanges;
    private boolean requireLastPushApproval;
    private int requiredApprovingReviewCount;
    private boolean requiredReviewThreadResolution;
    private List<GitHubRepositoryRuleParamsRequiredReviewerConfiguration> requiredReviewers;

    private GitHubRepositoryRulePullRequestParametersBuilder() {}

    public static GitHubRepositoryRulePullRequestParametersBuilder builder() {
        return new GitHubRepositoryRulePullRequestParametersBuilder();
    }

    public static GitHubRepositoryRulePullRequestParametersBuilder builder(final GitHubRepositoryRulePullRequestParameters from) {
        return new GitHubRepositoryRulePullRequestParametersBuilder()
                .allowedMergeMethods(from.allowedMergeMethods())
                .dismissStaleReviewsOnPush(from.dismissStaleReviewsOnPush())
                .dismissalRestriction(from.dismissalRestriction())
                .requireCodeOwnerReview(from.requireCodeOwnerReview())
                .requireExtraApprovalForUnattributedChanges(from.requireExtraApprovalForUnattributedChanges())
                .requireLastPushApproval(from.requireLastPushApproval())
                .requiredApprovingReviewCount(from.requiredApprovingReviewCount())
                .requiredReviewThreadResolution(from.requiredReviewThreadResolution())
                .requiredReviewers(from.requiredReviewers());
    }

    public GitHubRepositoryRulePullRequestParametersBuilder allowedMergeMethods(final List<GitHubRepositoryRulePullRequestAllowedMergeMethod> allowedMergeMethods) {
        this.allowedMergeMethods = allowedMergeMethods;
        return this;
    }

    public GitHubRepositoryRulePullRequestParametersBuilder dismissStaleReviewsOnPush(final boolean dismissStaleReviewsOnPush) {
        this.dismissStaleReviewsOnPush = dismissStaleReviewsOnPush;
        return this;
    }

    public GitHubRepositoryRulePullRequestParametersBuilder dismissalRestriction(final GitHubRepositoryRuleParamsDismissalRestriction dismissalRestriction) {
        this.dismissalRestriction = dismissalRestriction;
        return this;
    }

    public GitHubRepositoryRulePullRequestParametersBuilder requireCodeOwnerReview(final boolean requireCodeOwnerReview) {
        this.requireCodeOwnerReview = requireCodeOwnerReview;
        return this;
    }

    public GitHubRepositoryRulePullRequestParametersBuilder requireExtraApprovalForUnattributedChanges(final Boolean requireExtraApprovalForUnattributedChanges) {
        this.requireExtraApprovalForUnattributedChanges = requireExtraApprovalForUnattributedChanges;
        return this;
    }

    public GitHubRepositoryRulePullRequestParametersBuilder requireLastPushApproval(final boolean requireLastPushApproval) {
        this.requireLastPushApproval = requireLastPushApproval;
        return this;
    }

    public GitHubRepositoryRulePullRequestParametersBuilder requiredApprovingReviewCount(final int requiredApprovingReviewCount) {
        this.requiredApprovingReviewCount = requiredApprovingReviewCount;
        return this;
    }

    public GitHubRepositoryRulePullRequestParametersBuilder requiredReviewThreadResolution(final boolean requiredReviewThreadResolution) {
        this.requiredReviewThreadResolution = requiredReviewThreadResolution;
        return this;
    }

    public GitHubRepositoryRulePullRequestParametersBuilder requiredReviewers(final List<GitHubRepositoryRuleParamsRequiredReviewerConfiguration> requiredReviewers) {
        this.requiredReviewers = requiredReviewers;
        return this;
    }

    public GitHubRepositoryRulePullRequestParameters build() {
        return new GitHubRepositoryRulePullRequestParameters(allowedMergeMethods, dismissStaleReviewsOnPush, dismissalRestriction, requireCodeOwnerReview, requireExtraApprovalForUnattributedChanges, requireLastPushApproval, requiredApprovingReviewCount, requiredReviewThreadResolution, requiredReviewers);
    }
}
