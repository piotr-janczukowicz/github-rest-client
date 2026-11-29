package io.github.piotr_janczukowicz.github.api.branches;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubProtectedBranch(
        String url,
        @Nullable GitHubStatusCheckPolicy requiredStatusChecks,
        @Nullable GitHubProtectedBranchRequiredPullRequestReviews requiredPullRequestReviews,
        @Nullable GitHubProtectedBranchRequiredSignatures requiredSignatures,
        @Nullable GitHubProtectedBranchEnforceAdmins enforceAdmins,
        @Nullable GitHubProtectedBranchSetting requiredLinearHistory,
        @Nullable GitHubProtectedBranchSetting allowForcePushes,
        @Nullable GitHubProtectedBranchSetting allowDeletions,
        @Nullable GitHubBranchRestrictionPolicy restrictions,
        @Nullable GitHubBranchProtectionSetting requiredConversationResolution,
        @Nullable GitHubProtectedBranchSetting blockCreations,
        @Nullable GitHubBranchProtectionSetting lockBranch,
        @Nullable GitHubBranchProtectionSetting allowForkSyncing) {
    public GitHubProtectedBranch {
        requireNonNull(url, "url");
    }
}
