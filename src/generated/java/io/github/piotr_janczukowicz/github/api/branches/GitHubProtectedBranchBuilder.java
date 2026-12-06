package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProtectedBranchBuilder {

    private String url;
    private GitHubStatusCheckPolicy requiredStatusChecks;
    private GitHubProtectedBranchRequiredPullRequestReviews requiredPullRequestReviews;
    private GitHubProtectedBranchRequiredSignatures requiredSignatures;
    private GitHubProtectedBranchEnforceAdmins enforceAdmins;
    private GitHubProtectedBranchSetting requiredLinearHistory;
    private GitHubProtectedBranchSetting allowForcePushes;
    private GitHubProtectedBranchSetting allowDeletions;
    private GitHubBranchRestrictionPolicy restrictions;
    private GitHubBranchProtectionSetting requiredConversationResolution;
    private GitHubProtectedBranchSetting blockCreations;
    private GitHubBranchProtectionSetting lockBranch;
    private GitHubBranchProtectionSetting allowForkSyncing;

    private GitHubProtectedBranchBuilder() {}

    public static GitHubProtectedBranchBuilder builder() {
        return new GitHubProtectedBranchBuilder();
    }

    public static GitHubProtectedBranchBuilder builder(final GitHubProtectedBranch from) {
        return new GitHubProtectedBranchBuilder()
                .url(from.url())
                .requiredStatusChecks(from.requiredStatusChecks())
                .requiredPullRequestReviews(from.requiredPullRequestReviews())
                .requiredSignatures(from.requiredSignatures())
                .enforceAdmins(from.enforceAdmins())
                .requiredLinearHistory(from.requiredLinearHistory())
                .allowForcePushes(from.allowForcePushes())
                .allowDeletions(from.allowDeletions())
                .restrictions(from.restrictions())
                .requiredConversationResolution(from.requiredConversationResolution())
                .blockCreations(from.blockCreations())
                .lockBranch(from.lockBranch())
                .allowForkSyncing(from.allowForkSyncing());
    }

    public GitHubProtectedBranchBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubProtectedBranchBuilder requiredStatusChecks(final GitHubStatusCheckPolicy requiredStatusChecks) {
        this.requiredStatusChecks = requiredStatusChecks;
        return this;
    }

    public GitHubProtectedBranchBuilder requiredPullRequestReviews(final GitHubProtectedBranchRequiredPullRequestReviews requiredPullRequestReviews) {
        this.requiredPullRequestReviews = requiredPullRequestReviews;
        return this;
    }

    public GitHubProtectedBranchBuilder requiredSignatures(final GitHubProtectedBranchRequiredSignatures requiredSignatures) {
        this.requiredSignatures = requiredSignatures;
        return this;
    }

    public GitHubProtectedBranchBuilder enforceAdmins(final GitHubProtectedBranchEnforceAdmins enforceAdmins) {
        this.enforceAdmins = enforceAdmins;
        return this;
    }

    public GitHubProtectedBranchBuilder requiredLinearHistory(final GitHubProtectedBranchSetting requiredLinearHistory) {
        this.requiredLinearHistory = requiredLinearHistory;
        return this;
    }

    public GitHubProtectedBranchBuilder allowForcePushes(final GitHubProtectedBranchSetting allowForcePushes) {
        this.allowForcePushes = allowForcePushes;
        return this;
    }

    public GitHubProtectedBranchBuilder allowDeletions(final GitHubProtectedBranchSetting allowDeletions) {
        this.allowDeletions = allowDeletions;
        return this;
    }

    public GitHubProtectedBranchBuilder restrictions(final GitHubBranchRestrictionPolicy restrictions) {
        this.restrictions = restrictions;
        return this;
    }

    public GitHubProtectedBranchBuilder requiredConversationResolution(final GitHubBranchProtectionSetting requiredConversationResolution) {
        this.requiredConversationResolution = requiredConversationResolution;
        return this;
    }

    public GitHubProtectedBranchBuilder blockCreations(final GitHubProtectedBranchSetting blockCreations) {
        this.blockCreations = blockCreations;
        return this;
    }

    public GitHubProtectedBranchBuilder lockBranch(final GitHubBranchProtectionSetting lockBranch) {
        this.lockBranch = lockBranch;
        return this;
    }

    public GitHubProtectedBranchBuilder allowForkSyncing(final GitHubBranchProtectionSetting allowForkSyncing) {
        this.allowForkSyncing = allowForkSyncing;
        return this;
    }

    public GitHubProtectedBranch build() {
        return new GitHubProtectedBranch(url, requiredStatusChecks, requiredPullRequestReviews, requiredSignatures, enforceAdmins, requiredLinearHistory, allowForcePushes, allowDeletions, restrictions, requiredConversationResolution, blockCreations, lockBranch, allowForkSyncing);
    }
}
