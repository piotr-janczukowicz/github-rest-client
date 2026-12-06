package io.github.piotr_janczukowicz.github.api.branches;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BranchesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAppAccessRestrictionsPayloadIsCopied() {
        final GitHubAppAccessRestrictionsPayload fixture = BranchesCatalogFixtures.appAccessRestrictionsPayload();

        assertThat(GitHubAppAccessRestrictionsPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchProtectionIsCopied() {
        final GitHubBranchProtection fixture = BranchesCatalogFixtures.branchProtection();

        assertThat(GitHubBranchProtectionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchProtectionSettingIsCopied() {
        final GitHubBranchProtectionSetting fixture = BranchesCatalogFixtures.branchProtectionSetting();

        assertThat(GitHubBranchProtectionSettingBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchRestrictionPolicyIsCopied() {
        final GitHubBranchRestrictionPolicy fixture = BranchesCatalogFixtures.branchRestrictionPolicy();

        assertThat(GitHubBranchRestrictionPolicyBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchRestrictionPolicyAppIsCopied() {
        final GitHubBranchRestrictionPolicyApp fixture = BranchesCatalogFixtures.branchRestrictionPolicyApp();

        assertThat(GitHubBranchRestrictionPolicyAppBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchRestrictionPolicyAppOwnerIsCopied() {
        final GitHubBranchRestrictionPolicyAppOwner fixture = BranchesCatalogFixtures.branchRestrictionPolicyAppOwner();

        assertThat(GitHubBranchRestrictionPolicyAppOwnerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchRestrictionPolicyAppPermissionsIsCopied() {
        final GitHubBranchRestrictionPolicyAppPermissions fixture =
                BranchesCatalogFixtures.branchRestrictionPolicyAppPermissions();

        assertThat(GitHubBranchRestrictionPolicyAppPermissionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchRestrictionPolicyUserIsCopied() {
        final GitHubBranchRestrictionPolicyUser fixture = BranchesCatalogFixtures.branchRestrictionPolicyUser();

        assertThat(GitHubBranchRestrictionPolicyUserBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchWithProtectionIsCopied() {
        final GitHubBranchWithProtection fixture = BranchesCatalogFixtures.branchWithProtection();

        assertThat(GitHubBranchWithProtectionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchWithProtectionLinksIsCopied() {
        final GitHubBranchWithProtectionLinks fixture = BranchesCatalogFixtures.branchWithProtectionLinks();

        assertThat(GitHubBranchWithProtectionLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListBranchesFilterIsCopied() {
        final GitHubListBranchesFilter fixture = BranchesCatalogFixtures.listBranchesFilter();

        assertThat(GitHubListBranchesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeBranchPayloadIsCopied() {
        final GitHubMergeBranchPayload fixture = BranchesCatalogFixtures.mergeBranchPayload();

        assertThat(GitHubMergeBranchPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeUpstreamPayloadIsCopied() {
        final GitHubMergeUpstreamPayload fixture = BranchesCatalogFixtures.mergeUpstreamPayload();

        assertThat(GitHubMergeUpstreamPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergedUpstreamIsCopied() {
        final GitHubMergedUpstream fixture = BranchesCatalogFixtures.mergedUpstream();

        assertThat(GitHubMergedUpstreamBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProtectedBranchIsCopied() {
        final GitHubProtectedBranch fixture = BranchesCatalogFixtures.protectedBranch();

        assertThat(GitHubProtectedBranchBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProtectedBranchAdminEnforcedIsCopied() {
        final GitHubProtectedBranchAdminEnforced fixture = BranchesCatalogFixtures.protectedBranchAdminEnforced();

        assertThat(GitHubProtectedBranchAdminEnforcedBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProtectedBranchBypassPullRequestAllowancesIsCopied() {
        final GitHubProtectedBranchBypassPullRequestAllowances fixture =
                BranchesCatalogFixtures.protectedBranchBypassPullRequestAllowances();

        assertThat(GitHubProtectedBranchBypassPullRequestAllowancesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProtectedBranchDismissalRestrictionsIsCopied() {
        final GitHubProtectedBranchDismissalRestrictions fixture =
                BranchesCatalogFixtures.protectedBranchDismissalRestrictions();

        assertThat(GitHubProtectedBranchDismissalRestrictionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProtectedBranchEnforceAdminsIsCopied() {
        final GitHubProtectedBranchEnforceAdmins fixture = BranchesCatalogFixtures.protectedBranchEnforceAdmins();

        assertThat(GitHubProtectedBranchEnforceAdminsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProtectedBranchPullRequestReviewIsCopied() {
        final GitHubProtectedBranchPullRequestReview fixture =
                BranchesCatalogFixtures.protectedBranchPullRequestReview();

        assertThat(GitHubProtectedBranchPullRequestReviewBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProtectedBranchPullRequestReviewBypassPullRequestAllowancesIsCopied() {
        final GitHubProtectedBranchPullRequestReviewBypassPullRequestAllowances fixture =
                BranchesCatalogFixtures.protectedBranchPullRequestReviewBypassPullRequestAllowances();

        assertThat(GitHubProtectedBranchPullRequestReviewBypassPullRequestAllowancesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProtectedBranchPullRequestReviewDismissalRestrictionsIsCopied() {
        final GitHubProtectedBranchPullRequestReviewDismissalRestrictions fixture =
                BranchesCatalogFixtures.protectedBranchPullRequestReviewDismissalRestrictions();

        assertThat(GitHubProtectedBranchPullRequestReviewDismissalRestrictionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProtectedBranchRequiredPullRequestReviewsIsCopied() {
        final GitHubProtectedBranchRequiredPullRequestReviews fixture =
                BranchesCatalogFixtures.protectedBranchRequiredPullRequestReviews();

        assertThat(GitHubProtectedBranchRequiredPullRequestReviewsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProtectedBranchRequiredSignaturesIsCopied() {
        final GitHubProtectedBranchRequiredSignatures fixture =
                BranchesCatalogFixtures.protectedBranchRequiredSignatures();

        assertThat(GitHubProtectedBranchRequiredSignaturesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProtectedBranchRequiredStatusCheckIsCopied() {
        final GitHubProtectedBranchRequiredStatusCheck fixture =
                BranchesCatalogFixtures.protectedBranchRequiredStatusCheck();

        assertThat(GitHubProtectedBranchRequiredStatusCheckBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProtectedBranchSettingIsCopied() {
        final GitHubProtectedBranchSetting fixture = BranchesCatalogFixtures.protectedBranchSetting();

        assertThat(GitHubProtectedBranchSettingBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRenameBranchPayloadIsCopied() {
        final GitHubRenameBranchPayload fixture = BranchesCatalogFixtures.renameBranchPayload();

        assertThat(GitHubRenameBranchPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenShortBranchIsCopied() {
        final GitHubShortBranch fixture = BranchesCatalogFixtures.shortBranch();

        assertThat(GitHubShortBranchBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenShortBranchCommitIsCopied() {
        final GitHubShortBranchCommit fixture = BranchesCatalogFixtures.shortBranchCommit();

        assertThat(GitHubShortBranchCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenStatusCheckContextsPayloadIsCopied() {
        final GitHubStatusCheckContextsPayload fixture = BranchesCatalogFixtures.statusCheckContextsPayload();

        assertThat(GitHubStatusCheckContextsPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenStatusCheckPolicyIsCopied() {
        final GitHubStatusCheckPolicy fixture = BranchesCatalogFixtures.statusCheckPolicy();

        assertThat(GitHubStatusCheckPolicyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenStatusCheckPolicyCheckIsCopied() {
        final GitHubStatusCheckPolicyCheck fixture = BranchesCatalogFixtures.statusCheckPolicyCheck();

        assertThat(GitHubStatusCheckPolicyCheckBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTeamAccessRestrictionsPayloadIsCopied() {
        final GitHubTeamAccessRestrictionsPayload fixture = BranchesCatalogFixtures.teamAccessRestrictionsPayload();

        assertThat(GitHubTeamAccessRestrictionsPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateBranchProtectionBypassPullRequestAllowancesIsCopied() {
        final GitHubUpdateBranchProtectionBypassPullRequestAllowances fixture =
                BranchesCatalogFixtures.updateBranchProtectionBypassPullRequestAllowances();

        assertThat(GitHubUpdateBranchProtectionBypassPullRequestAllowancesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateBranchProtectionDismissalRestrictionsIsCopied() {
        final GitHubUpdateBranchProtectionDismissalRestrictions fixture =
                BranchesCatalogFixtures.updateBranchProtectionDismissalRestrictions();

        assertThat(GitHubUpdateBranchProtectionDismissalRestrictionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateBranchProtectionPayloadIsCopied() {
        final GitHubUpdateBranchProtectionPayload fixture = BranchesCatalogFixtures.updateBranchProtectionPayload();

        assertThat(GitHubUpdateBranchProtectionPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateBranchProtectionRequiredPullRequestReviewsIsCopied() {
        final GitHubUpdateBranchProtectionRequiredPullRequestReviews fixture =
                BranchesCatalogFixtures.updateBranchProtectionRequiredPullRequestReviews();

        assertThat(GitHubUpdateBranchProtectionRequiredPullRequestReviewsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateBranchProtectionRequiredStatusCheckIsCopied() {
        final GitHubUpdateBranchProtectionRequiredStatusCheck fixture =
                BranchesCatalogFixtures.updateBranchProtectionRequiredStatusCheck();

        assertThat(GitHubUpdateBranchProtectionRequiredStatusCheckBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateBranchProtectionRequiredStatusChecksIsCopied() {
        final GitHubUpdateBranchProtectionRequiredStatusChecks fixture =
                BranchesCatalogFixtures.updateBranchProtectionRequiredStatusChecks();

        assertThat(GitHubUpdateBranchProtectionRequiredStatusChecksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateBranchProtectionRestrictionsIsCopied() {
        final GitHubUpdateBranchProtectionRestrictions fixture =
                BranchesCatalogFixtures.updateBranchProtectionRestrictions();

        assertThat(GitHubUpdateBranchProtectionRestrictionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePullRequestReviewProtectionPayloadIsCopied() {
        final GitHubUpdatePullRequestReviewProtectionPayload fixture =
                BranchesCatalogFixtures.updatePullRequestReviewProtectionPayload();

        assertThat(GitHubUpdatePullRequestReviewProtectionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateStatusCheckProtectionPayloadIsCopied() {
        final GitHubUpdateStatusCheckProtectionPayload fixture =
                BranchesCatalogFixtures.updateStatusCheckProtectionPayload();

        assertThat(GitHubUpdateStatusCheckProtectionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserAccessRestrictionsPayloadIsCopied() {
        final GitHubUserAccessRestrictionsPayload fixture = BranchesCatalogFixtures.userAccessRestrictionsPayload();

        assertThat(GitHubUserAccessRestrictionsPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
