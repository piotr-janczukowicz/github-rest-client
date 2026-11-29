package io.github.piotr_janczukowicz.github.api.branches;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdateBranchProtectionPayload(
        OptionalNull<GitHubUpdateBranchProtectionRequiredStatusChecks> requiredStatusChecks,
        OptionalNull<Boolean> enforceAdmins,
        OptionalNull<GitHubUpdateBranchProtectionRequiredPullRequestReviews> requiredPullRequestReviews,
        OptionalNull<GitHubUpdateBranchProtectionRestrictions> restrictions,
        @Nullable Boolean requiredLinearHistory,
        @Nullable OptionalNull<Boolean> allowForcePushes,
        @Nullable Boolean allowDeletions,
        @Nullable Boolean blockCreations,
        @Nullable Boolean requiredConversationResolution,
        @Nullable Boolean lockBranch,
        @Nullable Boolean allowForkSyncing) {
    public GitHubUpdateBranchProtectionPayload {
        requireNonNull(requiredStatusChecks, "requiredStatusChecks");
        requireNonNull(enforceAdmins, "enforceAdmins");
        requireNonNull(requiredPullRequestReviews, "requiredPullRequestReviews");
        requireNonNull(restrictions, "restrictions");
    }
}
