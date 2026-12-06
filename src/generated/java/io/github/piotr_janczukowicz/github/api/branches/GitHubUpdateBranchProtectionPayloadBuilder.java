package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubUpdateBranchProtectionPayloadBuilder {

    private OptionalNull<GitHubUpdateBranchProtectionRequiredStatusChecks> requiredStatusChecks;
    private OptionalNull<Boolean> enforceAdmins;
    private OptionalNull<GitHubUpdateBranchProtectionRequiredPullRequestReviews> requiredPullRequestReviews;
    private OptionalNull<GitHubUpdateBranchProtectionRestrictions> restrictions;
    private Boolean requiredLinearHistory;
    private OptionalNull<Boolean> allowForcePushes;
    private Boolean allowDeletions;
    private Boolean blockCreations;
    private Boolean requiredConversationResolution;
    private Boolean lockBranch;
    private Boolean allowForkSyncing;

    private GitHubUpdateBranchProtectionPayloadBuilder() {}

    public static GitHubUpdateBranchProtectionPayloadBuilder builder() {
        return new GitHubUpdateBranchProtectionPayloadBuilder();
    }

    public static GitHubUpdateBranchProtectionPayloadBuilder builder(final GitHubUpdateBranchProtectionPayload from) {
        return new GitHubUpdateBranchProtectionPayloadBuilder()
                .requiredStatusChecks(from.requiredStatusChecks())
                .enforceAdmins(from.enforceAdmins())
                .requiredPullRequestReviews(from.requiredPullRequestReviews())
                .restrictions(from.restrictions())
                .requiredLinearHistory(from.requiredLinearHistory())
                .allowForcePushes(from.allowForcePushes())
                .allowDeletions(from.allowDeletions())
                .blockCreations(from.blockCreations())
                .requiredConversationResolution(from.requiredConversationResolution())
                .lockBranch(from.lockBranch())
                .allowForkSyncing(from.allowForkSyncing());
    }

    public GitHubUpdateBranchProtectionPayloadBuilder requiredStatusChecks(final OptionalNull<GitHubUpdateBranchProtectionRequiredStatusChecks> requiredStatusChecks) {
        this.requiredStatusChecks = requiredStatusChecks;
        return this;
    }

    public GitHubUpdateBranchProtectionPayloadBuilder enforceAdmins(final OptionalNull<Boolean> enforceAdmins) {
        this.enforceAdmins = enforceAdmins;
        return this;
    }

    public GitHubUpdateBranchProtectionPayloadBuilder requiredPullRequestReviews(final OptionalNull<GitHubUpdateBranchProtectionRequiredPullRequestReviews> requiredPullRequestReviews) {
        this.requiredPullRequestReviews = requiredPullRequestReviews;
        return this;
    }

    public GitHubUpdateBranchProtectionPayloadBuilder restrictions(final OptionalNull<GitHubUpdateBranchProtectionRestrictions> restrictions) {
        this.restrictions = restrictions;
        return this;
    }

    public GitHubUpdateBranchProtectionPayloadBuilder requiredLinearHistory(final Boolean requiredLinearHistory) {
        this.requiredLinearHistory = requiredLinearHistory;
        return this;
    }

    public GitHubUpdateBranchProtectionPayloadBuilder allowForcePushes(final OptionalNull<Boolean> allowForcePushes) {
        this.allowForcePushes = allowForcePushes;
        return this;
    }

    public GitHubUpdateBranchProtectionPayloadBuilder allowDeletions(final Boolean allowDeletions) {
        this.allowDeletions = allowDeletions;
        return this;
    }

    public GitHubUpdateBranchProtectionPayloadBuilder blockCreations(final Boolean blockCreations) {
        this.blockCreations = blockCreations;
        return this;
    }

    public GitHubUpdateBranchProtectionPayloadBuilder requiredConversationResolution(final Boolean requiredConversationResolution) {
        this.requiredConversationResolution = requiredConversationResolution;
        return this;
    }

    public GitHubUpdateBranchProtectionPayloadBuilder lockBranch(final Boolean lockBranch) {
        this.lockBranch = lockBranch;
        return this;
    }

    public GitHubUpdateBranchProtectionPayloadBuilder allowForkSyncing(final Boolean allowForkSyncing) {
        this.allowForkSyncing = allowForkSyncing;
        return this;
    }

    public GitHubUpdateBranchProtectionPayload build() {
        return new GitHubUpdateBranchProtectionPayload(requiredStatusChecks, enforceAdmins, requiredPullRequestReviews, restrictions, requiredLinearHistory, allowForcePushes, allowDeletions, blockCreations, requiredConversationResolution, lockBranch, allowForkSyncing);
    }
}
