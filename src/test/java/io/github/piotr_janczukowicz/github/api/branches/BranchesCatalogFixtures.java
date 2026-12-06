package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;

public final class BranchesCatalogFixtures {

    private BranchesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubAppAccessRestrictionsPayload appAccessRestrictionsPayload() {
        return GitHubAppAccessRestrictionsPayloadBuilder.builder()
                .apps(List.of("app"))
                .build();
    }

    public static GitHubBranchProtection branchProtection() {
        return GitHubBranchProtectionBuilder.builder()
                .url("url")
                .enabled(true)
                .requiredStatusChecks(protectedBranchRequiredStatusCheck())
                .enforceAdmins(protectedBranchAdminEnforced())
                .requiredPullRequestReviews(protectedBranchPullRequestReview())
                .restrictions(branchRestrictionPolicy())
                .requiredLinearHistory(branchProtectionSetting())
                .allowForcePushes(branchProtectionSetting())
                .allowDeletions(branchProtectionSetting())
                .blockCreations(branchProtectionSetting())
                .requiredConversationResolution(branchProtectionSetting())
                .name("\"branch/with/protection\"")
                .protectionUrl(
                        "\"https://api.github.com/repos/owner-79e94e2d36b3fd06a32bb213/AAA_Public_Repo/branches/branch/with/protection/protection\"")
                .requiredSignatures(protectedBranchRequiredSignatures())
                .lockBranch(branchProtectionSetting())
                .allowForkSyncing(branchProtectionSetting())
                .build();
    }

    public static GitHubBranchProtectionSetting branchProtectionSetting() {
        return GitHubBranchProtectionSettingBuilder.builder().enabled(true).build();
    }

    public static GitHubBranchRestrictionPolicy branchRestrictionPolicy() {
        return GitHubBranchRestrictionPolicyBuilder.builder()
                .url("url")
                .usersUrl("users_url")
                .teamsUrl("teams_url")
                .appsUrl("apps_url")
                .users(List.of(branchRestrictionPolicyUser()))
                .teams(List.of(CommonCatalogFixtures.team()))
                .apps(List.of(branchRestrictionPolicyApp()))
                .build();
    }

    public static GitHubBranchRestrictionPolicyApp branchRestrictionPolicyApp() {
        return GitHubBranchRestrictionPolicyAppBuilder.builder()
                .id(3_000_000_000L)
                .slug("slug")
                .nodeId("node_id")
                .owner(branchRestrictionPolicyAppOwner())
                .name("name")
                .clientId("client_id")
                .description("description")
                .externalUrl("external_url")
                .htmlUrl("html_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .permissions(branchRestrictionPolicyAppPermissions())
                .events(List.of("event"))
                .build();
    }

    public static GitHubBranchRestrictionPolicyAppOwner branchRestrictionPolicyAppOwner() {
        return GitHubBranchRestrictionPolicyAppOwnerBuilder.builder()
                .login("login")
                .id(3_000_000_000L)
                .nodeId("node_id")
                .url("url")
                .reposUrl("repos_url")
                .eventsUrl("events_url")
                .hooksUrl("hooks_url")
                .issuesUrl("issues_url")
                .membersUrl("members_url")
                .publicMembersUrl("public_members_url")
                .avatarUrl("avatar_url")
                .description("description")
                .gravatarId("\"\"")
                .htmlUrl("\"https://github.com/testorg-ea8ec76d71c3af4b\"")
                .followersUrl("\"https://api.github.com/users/testorg-ea8ec76d71c3af4b/followers\"")
                .followingUrl("\"https://api.github.com/users/testorg-ea8ec76d71c3af4b/following{/other_user}\"")
                .gistsUrl("\"https://api.github.com/users/testorg-ea8ec76d71c3af4b/gists{/gist_id}\"")
                .starredUrl("\"https://api.github.com/users/testorg-ea8ec76d71c3af4b/starred{/owner}{/repo}\"")
                .subscriptionsUrl("\"https://api.github.com/users/testorg-ea8ec76d71c3af4b/subscriptions\"")
                .organizationsUrl("\"https://api.github.com/users/testorg-ea8ec76d71c3af4b/orgs\"")
                .receivedEventsUrl("\"https://api.github.com/users/testorg-ea8ec76d71c3af4b/received_events\"")
                .type("\"Organization\"")
                .siteAdmin(true)
                .userViewType("public")
                .build();
    }

    public static GitHubBranchRestrictionPolicyAppPermissions branchRestrictionPolicyAppPermissions() {
        return GitHubBranchRestrictionPolicyAppPermissionsBuilder.builder()
                .metadata("metadata")
                .contents("contents")
                .issues("issues")
                .singleFile("single_file")
                .build();
    }

    public static GitHubBranchRestrictionPolicyUser branchRestrictionPolicyUser() {
        return GitHubBranchRestrictionPolicyUserBuilder.builder()
                .login("login")
                .id(3_000_000_000L)
                .nodeId("node_id")
                .avatarUrl("avatar_url")
                .gravatarId("gravatar_id")
                .url("url")
                .htmlUrl("html_url")
                .followersUrl("followers_url")
                .followingUrl("following_url")
                .gistsUrl("gists_url")
                .starredUrl("starred_url")
                .subscriptionsUrl("subscriptions_url")
                .organizationsUrl("organizations_url")
                .reposUrl("repos_url")
                .eventsUrl("events_url")
                .receivedEventsUrl("received_events_url")
                .type("type")
                .siteAdmin(true)
                .userViewType("user_view_type")
                .build();
    }

    public static GitHubBranchWithProtection branchWithProtection() {
        return GitHubBranchWithProtectionBuilder.builder()
                .name("name")
                .commit(CommonCatalogFixtures.commit())
                .links(branchWithProtectionLinks())
                .isProtected(true)
                .protection(branchProtection())
                .protectionUrl("protection_url")
                .pattern("\"mas*\"")
                .requiredApprovingReviewCount(1)
                .build();
    }

    public static GitHubBranchWithProtectionLinks branchWithProtectionLinks() {
        return GitHubBranchWithProtectionLinksBuilder.builder()
                .html("html")
                .self("self")
                .build();
    }

    public static GitHubListBranchesFilter listBranchesFilter() {
        return GitHubListBranchesFilterBuilder.builder().isProtected(true).build();
    }

    public static GitHubMergeBranchPayload mergeBranchPayload() {
        return GitHubMergeBranchPayloadBuilder.builder()
                .base("base")
                .head("head")
                .commitMessage("commit_message")
                .build();
    }

    public static GitHubMergeUpstreamPayload mergeUpstreamPayload() {
        return GitHubMergeUpstreamPayloadBuilder.builder().branch("branch").build();
    }

    public static GitHubMergedUpstream mergedUpstream() {
        return GitHubMergedUpstreamBuilder.builder()
                .message("message")
                .mergeType(GitHubMergedUpstreamMergeType.MERGE)
                .baseBranch("base_branch")
                .build();
    }

    public static GitHubProtectedBranch protectedBranch() {
        return GitHubProtectedBranchBuilder.builder()
                .url("url")
                .requiredStatusChecks(statusCheckPolicy())
                .requiredPullRequestReviews(protectedBranchRequiredPullRequestReviews())
                .requiredSignatures(protectedBranchRequiredSignatures())
                .enforceAdmins(protectedBranchEnforceAdmins())
                .requiredLinearHistory(protectedBranchSetting())
                .allowForcePushes(protectedBranchSetting())
                .allowDeletions(protectedBranchSetting())
                .restrictions(branchRestrictionPolicy())
                .requiredConversationResolution(branchProtectionSetting())
                .blockCreations(protectedBranchSetting())
                .lockBranch(branchProtectionSetting())
                .allowForkSyncing(branchProtectionSetting())
                .build();
    }

    public static GitHubProtectedBranchAdminEnforced protectedBranchAdminEnforced() {
        return GitHubProtectedBranchAdminEnforcedBuilder.builder()
                .url("https://api.github.com/repos/octocat/Hello-World/branches/master/protection/enforce_admins")
                .enabled(true)
                .build();
    }

    public static GitHubProtectedBranchBypassPullRequestAllowances protectedBranchBypassPullRequestAllowances() {
        return GitHubProtectedBranchBypassPullRequestAllowancesBuilder.builder()
                .users(List.of(CommonCatalogFixtures.simpleUser()))
                .teams(List.of(CommonCatalogFixtures.team()))
                .apps(List.of(CommonCatalogFixtures.integration()))
                .build();
    }

    public static GitHubProtectedBranchDismissalRestrictions protectedBranchDismissalRestrictions() {
        return GitHubProtectedBranchDismissalRestrictionsBuilder.builder()
                .url("url")
                .usersUrl("users_url")
                .teamsUrl("teams_url")
                .users(List.of(CommonCatalogFixtures.simpleUser()))
                .teams(List.of(CommonCatalogFixtures.team()))
                .apps(List.of(CommonCatalogFixtures.integration()))
                .build();
    }

    public static GitHubProtectedBranchEnforceAdmins protectedBranchEnforceAdmins() {
        return GitHubProtectedBranchEnforceAdminsBuilder.builder()
                .url("url")
                .enabled(true)
                .build();
    }

    public static GitHubProtectedBranchPullRequestReview protectedBranchPullRequestReview() {
        return GitHubProtectedBranchPullRequestReviewBuilder.builder()
                .url(
                        "https://api.github.com/repos/octocat/Hello-World/branches/master/protection/dismissal_restrictions")
                .dismissalRestrictions(protectedBranchPullRequestReviewDismissalRestrictions())
                .bypassPullRequestAllowances(protectedBranchPullRequestReviewBypassPullRequestAllowances())
                .dismissStaleReviews(true)
                .requireCodeOwnerReviews(true)
                .requiredApprovingReviewCount(1)
                .requireLastPushApproval(true)
                .build();
    }

    public static GitHubProtectedBranchPullRequestReviewBypassPullRequestAllowances
            protectedBranchPullRequestReviewBypassPullRequestAllowances() {
        return GitHubProtectedBranchPullRequestReviewBypassPullRequestAllowancesBuilder.builder()
                .users(List.of(CommonCatalogFixtures.simpleUser()))
                .teams(List.of(CommonCatalogFixtures.team()))
                .apps(List.of(CommonCatalogFixtures.integration()))
                .build();
    }

    public static GitHubProtectedBranchPullRequestReviewDismissalRestrictions
            protectedBranchPullRequestReviewDismissalRestrictions() {
        return GitHubProtectedBranchPullRequestReviewDismissalRestrictionsBuilder.builder()
                .users(List.of(CommonCatalogFixtures.simpleUser()))
                .teams(List.of(CommonCatalogFixtures.team()))
                .apps(List.of(CommonCatalogFixtures.integration()))
                .url(
                        "\"https://api.github.com/repos/the-org/an-org-repo/branches/master/protection/dismissal_restrictions\"")
                .usersUrl(
                        "\"https://api.github.com/repos/the-org/an-org-repo/branches/master/protection/dismissal_restrictions/users\"")
                .teamsUrl(
                        "\"https://api.github.com/repos/the-org/an-org-repo/branches/master/protection/dismissal_restrictions/teams\"")
                .build();
    }

    public static GitHubProtectedBranchRequiredPullRequestReviews protectedBranchRequiredPullRequestReviews() {
        return GitHubProtectedBranchRequiredPullRequestReviewsBuilder.builder()
                .url("url")
                .dismissStaleReviews(true)
                .requireCodeOwnerReviews(true)
                .requiredApprovingReviewCount(1)
                .requireLastPushApproval(true)
                .dismissalRestrictions(protectedBranchDismissalRestrictions())
                .bypassPullRequestAllowances(protectedBranchBypassPullRequestAllowances())
                .build();
    }

    public static GitHubProtectedBranchRequiredSignatures protectedBranchRequiredSignatures() {
        return GitHubProtectedBranchRequiredSignaturesBuilder.builder()
                .url("https://api.github.com/repos/octocat/Hello-World/branches/master/protection/required_signatures")
                .enabled(true)
                .build();
    }

    public static GitHubProtectedBranchRequiredStatusCheck protectedBranchRequiredStatusCheck() {
        return GitHubProtectedBranchRequiredStatusCheckBuilder.builder()
                .url("url")
                .enforcementLevel("enforcement_level")
                .contexts(List.of("context"))
                .checks(List.of(statusCheckPolicyCheck()))
                .contextsUrl("contexts_url")
                .strict(true)
                .build();
    }

    public static GitHubProtectedBranchSetting protectedBranchSetting() {
        return GitHubProtectedBranchSettingBuilder.builder().enabled(true).build();
    }

    public static GitHubRenameBranchPayload renameBranchPayload() {
        return GitHubRenameBranchPayloadBuilder.builder().newName("new_name").build();
    }

    public static GitHubShortBranch shortBranch() {
        return GitHubShortBranchBuilder.builder()
                .name("name")
                .commit(shortBranchCommit())
                .isProtected(true)
                .protection(branchProtection())
                .protectionUrl("protection_url")
                .build();
    }

    public static GitHubShortBranchCommit shortBranchCommit() {
        return GitHubShortBranchCommitBuilder.builder().sha("sha").url("url").build();
    }

    public static GitHubStatusCheckContextsPayload statusCheckContextsPayload() {
        return GitHubStatusCheckContextsPayloadBuilder.builder()
                .contexts(List.of("context"))
                .build();
    }

    public static GitHubStatusCheckPolicy statusCheckPolicy() {
        return GitHubStatusCheckPolicyBuilder.builder()
                .url(
                        "https://api.github.com/repos/octocat/Hello-World/branches/master/protection/required_status_checks")
                .strict(true)
                .contexts(List.of("context"))
                .checks(List.of(statusCheckPolicyCheck()))
                .contextsUrl(
                        "https://api.github.com/repos/octocat/Hello-World/branches/master/protection/required_status_checks/contexts")
                .build();
    }

    public static GitHubStatusCheckPolicyCheck statusCheckPolicyCheck() {
        return GitHubStatusCheckPolicyCheckBuilder.builder()
                .context("continuous-integration/travis-ci")
                .appId(3_000_000_000L)
                .build();
    }

    public static GitHubTeamAccessRestrictionsPayload teamAccessRestrictionsPayload() {
        return GitHubTeamAccessRestrictionsPayloadBuilder.builder()
                .teams(List.of("team"))
                .build();
    }

    public static GitHubUpdateBranchProtectionBypassPullRequestAllowances
            updateBranchProtectionBypassPullRequestAllowances() {
        return GitHubUpdateBranchProtectionBypassPullRequestAllowancesBuilder.builder()
                .users(List.of("user"))
                .teams(List.of("team"))
                .apps(List.of("app"))
                .build();
    }

    public static GitHubUpdateBranchProtectionDismissalRestrictions updateBranchProtectionDismissalRestrictions() {
        return GitHubUpdateBranchProtectionDismissalRestrictionsBuilder.builder()
                .users(List.of("user"))
                .teams(List.of("team"))
                .apps(List.of("app"))
                .build();
    }

    public static GitHubUpdateBranchProtectionPayload updateBranchProtectionPayload() {
        return GitHubUpdateBranchProtectionPayloadBuilder.builder()
                .requiredStatusChecks(OptionalNull.of(updateBranchProtectionRequiredStatusChecks()))
                .enforceAdmins(OptionalNull.of(true))
                .requiredPullRequestReviews(OptionalNull.of(updateBranchProtectionRequiredPullRequestReviews()))
                .restrictions(OptionalNull.of(updateBranchProtectionRestrictions()))
                .requiredLinearHistory(true)
                .allowForcePushes(OptionalNull.of(true))
                .allowDeletions(true)
                .blockCreations(true)
                .requiredConversationResolution(true)
                .lockBranch(true)
                .allowForkSyncing(true)
                .build();
    }

    public static GitHubUpdateBranchProtectionRequiredPullRequestReviews
            updateBranchProtectionRequiredPullRequestReviews() {
        return GitHubUpdateBranchProtectionRequiredPullRequestReviewsBuilder.builder()
                .dismissalRestrictions(updateBranchProtectionDismissalRestrictions())
                .dismissStaleReviews(true)
                .requireCodeOwnerReviews(true)
                .requiredApprovingReviewCount(1)
                .requireLastPushApproval(true)
                .bypassPullRequestAllowances(updateBranchProtectionBypassPullRequestAllowances())
                .build();
    }

    public static GitHubUpdateBranchProtectionRequiredStatusCheck updateBranchProtectionRequiredStatusCheck() {
        return GitHubUpdateBranchProtectionRequiredStatusCheckBuilder.builder()
                .context("context")
                .appId(3_000_000_000L)
                .build();
    }

    public static GitHubUpdateBranchProtectionRequiredStatusChecks updateBranchProtectionRequiredStatusChecks() {
        return GitHubUpdateBranchProtectionRequiredStatusChecksBuilder.builder()
                .strict(true)
                .contexts(List.of("context"))
                .checks(List.of(updateBranchProtectionRequiredStatusCheck()))
                .build();
    }

    public static GitHubUpdateBranchProtectionRestrictions updateBranchProtectionRestrictions() {
        return GitHubUpdateBranchProtectionRestrictionsBuilder.builder()
                .users(List.of("user"))
                .teams(List.of("team"))
                .apps(List.of("app"))
                .build();
    }

    public static GitHubUpdatePullRequestReviewProtectionPayload updatePullRequestReviewProtectionPayload() {
        return GitHubUpdatePullRequestReviewProtectionPayloadBuilder.builder()
                .dismissalRestrictions(updateBranchProtectionDismissalRestrictions())
                .dismissStaleReviews(true)
                .requireCodeOwnerReviews(true)
                .requiredApprovingReviewCount(1)
                .requireLastPushApproval(true)
                .bypassPullRequestAllowances(updateBranchProtectionBypassPullRequestAllowances())
                .build();
    }

    public static GitHubUpdateStatusCheckProtectionPayload updateStatusCheckProtectionPayload() {
        return GitHubUpdateStatusCheckProtectionPayloadBuilder.builder()
                .strict(true)
                .contexts(List.of("context"))
                .checks(List.of(updateBranchProtectionRequiredStatusCheck()))
                .build();
    }

    public static GitHubUserAccessRestrictionsPayload userAccessRestrictionsPayload() {
        return GitHubUserAccessRestrictionsPayloadBuilder.builder()
                .users(List.of("user"))
                .build();
    }
}
