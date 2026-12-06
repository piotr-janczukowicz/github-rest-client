package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBranchProtectionBuilder {

    private String url;
    private Boolean enabled;
    private GitHubProtectedBranchRequiredStatusCheck requiredStatusChecks;
    private GitHubProtectedBranchAdminEnforced enforceAdmins;
    private GitHubProtectedBranchPullRequestReview requiredPullRequestReviews;
    private GitHubBranchRestrictionPolicy restrictions;
    private GitHubBranchProtectionSetting requiredLinearHistory;
    private GitHubBranchProtectionSetting allowForcePushes;
    private GitHubBranchProtectionSetting allowDeletions;
    private GitHubBranchProtectionSetting blockCreations;
    private GitHubBranchProtectionSetting requiredConversationResolution;
    private String name;
    private String protectionUrl;
    private GitHubProtectedBranchRequiredSignatures requiredSignatures;
    private GitHubBranchProtectionSetting lockBranch;
    private GitHubBranchProtectionSetting allowForkSyncing;

    private GitHubBranchProtectionBuilder() {}

    public static GitHubBranchProtectionBuilder builder() {
        return new GitHubBranchProtectionBuilder();
    }

    public static GitHubBranchProtectionBuilder builder(final GitHubBranchProtection from) {
        return new GitHubBranchProtectionBuilder()
                .url(from.url())
                .enabled(from.enabled())
                .requiredStatusChecks(from.requiredStatusChecks())
                .enforceAdmins(from.enforceAdmins())
                .requiredPullRequestReviews(from.requiredPullRequestReviews())
                .restrictions(from.restrictions())
                .requiredLinearHistory(from.requiredLinearHistory())
                .allowForcePushes(from.allowForcePushes())
                .allowDeletions(from.allowDeletions())
                .blockCreations(from.blockCreations())
                .requiredConversationResolution(from.requiredConversationResolution())
                .name(from.name())
                .protectionUrl(from.protectionUrl())
                .requiredSignatures(from.requiredSignatures())
                .lockBranch(from.lockBranch())
                .allowForkSyncing(from.allowForkSyncing());
    }

    public GitHubBranchProtectionBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubBranchProtectionBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubBranchProtectionBuilder requiredStatusChecks(final GitHubProtectedBranchRequiredStatusCheck requiredStatusChecks) {
        this.requiredStatusChecks = requiredStatusChecks;
        return this;
    }

    public GitHubBranchProtectionBuilder enforceAdmins(final GitHubProtectedBranchAdminEnforced enforceAdmins) {
        this.enforceAdmins = enforceAdmins;
        return this;
    }

    public GitHubBranchProtectionBuilder requiredPullRequestReviews(final GitHubProtectedBranchPullRequestReview requiredPullRequestReviews) {
        this.requiredPullRequestReviews = requiredPullRequestReviews;
        return this;
    }

    public GitHubBranchProtectionBuilder restrictions(final GitHubBranchRestrictionPolicy restrictions) {
        this.restrictions = restrictions;
        return this;
    }

    public GitHubBranchProtectionBuilder requiredLinearHistory(final GitHubBranchProtectionSetting requiredLinearHistory) {
        this.requiredLinearHistory = requiredLinearHistory;
        return this;
    }

    public GitHubBranchProtectionBuilder allowForcePushes(final GitHubBranchProtectionSetting allowForcePushes) {
        this.allowForcePushes = allowForcePushes;
        return this;
    }

    public GitHubBranchProtectionBuilder allowDeletions(final GitHubBranchProtectionSetting allowDeletions) {
        this.allowDeletions = allowDeletions;
        return this;
    }

    public GitHubBranchProtectionBuilder blockCreations(final GitHubBranchProtectionSetting blockCreations) {
        this.blockCreations = blockCreations;
        return this;
    }

    public GitHubBranchProtectionBuilder requiredConversationResolution(final GitHubBranchProtectionSetting requiredConversationResolution) {
        this.requiredConversationResolution = requiredConversationResolution;
        return this;
    }

    public GitHubBranchProtectionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubBranchProtectionBuilder protectionUrl(final String protectionUrl) {
        this.protectionUrl = protectionUrl;
        return this;
    }

    public GitHubBranchProtectionBuilder requiredSignatures(final GitHubProtectedBranchRequiredSignatures requiredSignatures) {
        this.requiredSignatures = requiredSignatures;
        return this;
    }

    public GitHubBranchProtectionBuilder lockBranch(final GitHubBranchProtectionSetting lockBranch) {
        this.lockBranch = lockBranch;
        return this;
    }

    public GitHubBranchProtectionBuilder allowForkSyncing(final GitHubBranchProtectionSetting allowForkSyncing) {
        this.allowForkSyncing = allowForkSyncing;
        return this;
    }

    public GitHubBranchProtection build() {
        return new GitHubBranchProtection(url, enabled, requiredStatusChecks, enforceAdmins, requiredPullRequestReviews, restrictions, requiredLinearHistory, allowForcePushes, allowDeletions, blockCreations, requiredConversationResolution, name, protectionUrl, requiredSignatures, lockBranch, allowForkSyncing);
    }
}
