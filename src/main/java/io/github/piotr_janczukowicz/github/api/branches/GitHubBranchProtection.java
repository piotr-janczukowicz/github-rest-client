package io.github.piotr_janczukowicz.github.api.branches;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubBranchProtection(
        @Nullable String url,
        @Nullable Boolean enabled,
        @Nullable GitHubProtectedBranchRequiredStatusCheck requiredStatusChecks,
        @Nullable GitHubProtectedBranchAdminEnforced enforceAdmins,
        @Nullable GitHubProtectedBranchPullRequestReview requiredPullRequestReviews,
        @Nullable GitHubBranchRestrictionPolicy restrictions,
        @Nullable GitHubBranchProtectionSetting requiredLinearHistory,
        @Nullable GitHubBranchProtectionSetting allowForcePushes,
        @Nullable GitHubBranchProtectionSetting allowDeletions,
        @Nullable GitHubBranchProtectionSetting blockCreations,
        @Nullable GitHubBranchProtectionSetting requiredConversationResolution,
        @Nullable String name,
        @Nullable String protectionUrl,
        @Nullable GitHubProtectedBranchRequiredSignatures requiredSignatures,
        @Nullable GitHubBranchProtectionSetting lockBranch,
        @Nullable GitHubBranchProtectionSetting allowForkSyncing) {}
