package io.github.piotr_janczukowicz.github.api.branches;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BranchesCatalogFixturesTest {

    @Test
    void appAccessRestrictionsPayload_shouldEqualItsBuilderCopy() {
        final GitHubAppAccessRestrictionsPayload fixture = BranchesCatalogFixtures.appAccessRestrictionsPayload();

        assertThat(GitHubAppAccessRestrictionsPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void branchProtection_shouldEqualItsBuilderCopy() {
        final GitHubBranchProtection fixture = BranchesCatalogFixtures.branchProtection();

        assertThat(GitHubBranchProtectionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void branchProtectionSetting_shouldEqualItsBuilderCopy() {
        final GitHubBranchProtectionSetting fixture = BranchesCatalogFixtures.branchProtectionSetting();

        assertThat(GitHubBranchProtectionSettingBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void branchRestrictionPolicy_shouldEqualItsBuilderCopy() {
        final GitHubBranchRestrictionPolicy fixture = BranchesCatalogFixtures.branchRestrictionPolicy();

        assertThat(GitHubBranchRestrictionPolicyBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void branchRestrictionPolicyApp_shouldEqualItsBuilderCopy() {
        final GitHubBranchRestrictionPolicyApp fixture = BranchesCatalogFixtures.branchRestrictionPolicyApp();

        assertThat(GitHubBranchRestrictionPolicyAppBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void branchRestrictionPolicyAppOwner_shouldEqualItsBuilderCopy() {
        final GitHubBranchRestrictionPolicyAppOwner fixture = BranchesCatalogFixtures.branchRestrictionPolicyAppOwner();

        assertThat(GitHubBranchRestrictionPolicyAppOwnerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void branchRestrictionPolicyAppPermissions_shouldEqualItsBuilderCopy() {
        final GitHubBranchRestrictionPolicyAppPermissions fixture =
                BranchesCatalogFixtures.branchRestrictionPolicyAppPermissions();

        assertThat(GitHubBranchRestrictionPolicyAppPermissionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void branchRestrictionPolicyUser_shouldEqualItsBuilderCopy() {
        final GitHubBranchRestrictionPolicyUser fixture = BranchesCatalogFixtures.branchRestrictionPolicyUser();

        assertThat(GitHubBranchRestrictionPolicyUserBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void branchWithProtection_shouldEqualItsBuilderCopy() {
        final GitHubBranchWithProtection fixture = BranchesCatalogFixtures.branchWithProtection();

        assertThat(GitHubBranchWithProtectionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void branchWithProtectionLinks_shouldEqualItsBuilderCopy() {
        final GitHubBranchWithProtectionLinks fixture = BranchesCatalogFixtures.branchWithProtectionLinks();

        assertThat(GitHubBranchWithProtectionLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listBranchesFilter_shouldEqualItsBuilderCopy() {
        final GitHubListBranchesFilter fixture = BranchesCatalogFixtures.listBranchesFilter();

        assertThat(GitHubListBranchesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void mergeBranchPayload_shouldEqualItsBuilderCopy() {
        final GitHubMergeBranchPayload fixture = BranchesCatalogFixtures.mergeBranchPayload();

        assertThat(GitHubMergeBranchPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void mergeUpstreamPayload_shouldEqualItsBuilderCopy() {
        final GitHubMergeUpstreamPayload fixture = BranchesCatalogFixtures.mergeUpstreamPayload();

        assertThat(GitHubMergeUpstreamPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void mergedUpstream_shouldEqualItsBuilderCopy() {
        final GitHubMergedUpstream fixture = BranchesCatalogFixtures.mergedUpstream();

        assertThat(GitHubMergedUpstreamBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void protectedBranch_shouldEqualItsBuilderCopy() {
        final GitHubProtectedBranch fixture = BranchesCatalogFixtures.protectedBranch();

        assertThat(GitHubProtectedBranchBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void protectedBranchAdminEnforced_shouldEqualItsBuilderCopy() {
        final GitHubProtectedBranchAdminEnforced fixture = BranchesCatalogFixtures.protectedBranchAdminEnforced();

        assertThat(GitHubProtectedBranchAdminEnforcedBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void protectedBranchBypassPullRequestAllowances_shouldEqualItsBuilderCopy() {
        final GitHubProtectedBranchBypassPullRequestAllowances fixture =
                BranchesCatalogFixtures.protectedBranchBypassPullRequestAllowances();

        assertThat(GitHubProtectedBranchBypassPullRequestAllowancesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void protectedBranchDismissalRestrictions_shouldEqualItsBuilderCopy() {
        final GitHubProtectedBranchDismissalRestrictions fixture =
                BranchesCatalogFixtures.protectedBranchDismissalRestrictions();

        assertThat(GitHubProtectedBranchDismissalRestrictionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void protectedBranchEnforceAdmins_shouldEqualItsBuilderCopy() {
        final GitHubProtectedBranchEnforceAdmins fixture = BranchesCatalogFixtures.protectedBranchEnforceAdmins();

        assertThat(GitHubProtectedBranchEnforceAdminsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void protectedBranchPullRequestReview_shouldEqualItsBuilderCopy() {
        final GitHubProtectedBranchPullRequestReview fixture =
                BranchesCatalogFixtures.protectedBranchPullRequestReview();

        assertThat(GitHubProtectedBranchPullRequestReviewBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void protectedBranchPullRequestReviewBypassPullRequestAllowances_shouldEqualItsBuilderCopy() {
        final GitHubProtectedBranchPullRequestReviewBypassPullRequestAllowances fixture =
                BranchesCatalogFixtures.protectedBranchPullRequestReviewBypassPullRequestAllowances();

        assertThat(GitHubProtectedBranchPullRequestReviewBypassPullRequestAllowancesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void protectedBranchPullRequestReviewDismissalRestrictions_shouldEqualItsBuilderCopy() {
        final GitHubProtectedBranchPullRequestReviewDismissalRestrictions fixture =
                BranchesCatalogFixtures.protectedBranchPullRequestReviewDismissalRestrictions();

        assertThat(GitHubProtectedBranchPullRequestReviewDismissalRestrictionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void protectedBranchRequiredPullRequestReviews_shouldEqualItsBuilderCopy() {
        final GitHubProtectedBranchRequiredPullRequestReviews fixture =
                BranchesCatalogFixtures.protectedBranchRequiredPullRequestReviews();

        assertThat(GitHubProtectedBranchRequiredPullRequestReviewsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void protectedBranchRequiredSignatures_shouldEqualItsBuilderCopy() {
        final GitHubProtectedBranchRequiredSignatures fixture =
                BranchesCatalogFixtures.protectedBranchRequiredSignatures();

        assertThat(GitHubProtectedBranchRequiredSignaturesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void protectedBranchRequiredStatusCheck_shouldEqualItsBuilderCopy() {
        final GitHubProtectedBranchRequiredStatusCheck fixture =
                BranchesCatalogFixtures.protectedBranchRequiredStatusCheck();

        assertThat(GitHubProtectedBranchRequiredStatusCheckBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void protectedBranchSetting_shouldEqualItsBuilderCopy() {
        final GitHubProtectedBranchSetting fixture = BranchesCatalogFixtures.protectedBranchSetting();

        assertThat(GitHubProtectedBranchSettingBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void renameBranchPayload_shouldEqualItsBuilderCopy() {
        final GitHubRenameBranchPayload fixture = BranchesCatalogFixtures.renameBranchPayload();

        assertThat(GitHubRenameBranchPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void shortBranch_shouldEqualItsBuilderCopy() {
        final GitHubShortBranch fixture = BranchesCatalogFixtures.shortBranch();

        assertThat(GitHubShortBranchBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void shortBranchCommit_shouldEqualItsBuilderCopy() {
        final GitHubShortBranchCommit fixture = BranchesCatalogFixtures.shortBranchCommit();

        assertThat(GitHubShortBranchCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void statusCheckContextsPayload_shouldEqualItsBuilderCopy() {
        final GitHubStatusCheckContextsPayload fixture = BranchesCatalogFixtures.statusCheckContextsPayload();

        assertThat(GitHubStatusCheckContextsPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void statusCheckPolicy_shouldEqualItsBuilderCopy() {
        final GitHubStatusCheckPolicy fixture = BranchesCatalogFixtures.statusCheckPolicy();

        assertThat(GitHubStatusCheckPolicyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void statusCheckPolicyCheck_shouldEqualItsBuilderCopy() {
        final GitHubStatusCheckPolicyCheck fixture = BranchesCatalogFixtures.statusCheckPolicyCheck();

        assertThat(GitHubStatusCheckPolicyCheckBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void teamAccessRestrictionsPayload_shouldEqualItsBuilderCopy() {
        final GitHubTeamAccessRestrictionsPayload fixture = BranchesCatalogFixtures.teamAccessRestrictionsPayload();

        assertThat(GitHubTeamAccessRestrictionsPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateBranchProtectionBypassPullRequestAllowances_shouldEqualItsBuilderCopy() {
        final GitHubUpdateBranchProtectionBypassPullRequestAllowances fixture =
                BranchesCatalogFixtures.updateBranchProtectionBypassPullRequestAllowances();

        assertThat(GitHubUpdateBranchProtectionBypassPullRequestAllowancesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateBranchProtectionDismissalRestrictions_shouldEqualItsBuilderCopy() {
        final GitHubUpdateBranchProtectionDismissalRestrictions fixture =
                BranchesCatalogFixtures.updateBranchProtectionDismissalRestrictions();

        assertThat(GitHubUpdateBranchProtectionDismissalRestrictionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateBranchProtectionPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateBranchProtectionPayload fixture = BranchesCatalogFixtures.updateBranchProtectionPayload();

        assertThat(GitHubUpdateBranchProtectionPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateBranchProtectionRequiredPullRequestReviews_shouldEqualItsBuilderCopy() {
        final GitHubUpdateBranchProtectionRequiredPullRequestReviews fixture =
                BranchesCatalogFixtures.updateBranchProtectionRequiredPullRequestReviews();

        assertThat(GitHubUpdateBranchProtectionRequiredPullRequestReviewsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateBranchProtectionRequiredStatusCheck_shouldEqualItsBuilderCopy() {
        final GitHubUpdateBranchProtectionRequiredStatusCheck fixture =
                BranchesCatalogFixtures.updateBranchProtectionRequiredStatusCheck();

        assertThat(GitHubUpdateBranchProtectionRequiredStatusCheckBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateBranchProtectionRequiredStatusChecks_shouldEqualItsBuilderCopy() {
        final GitHubUpdateBranchProtectionRequiredStatusChecks fixture =
                BranchesCatalogFixtures.updateBranchProtectionRequiredStatusChecks();

        assertThat(GitHubUpdateBranchProtectionRequiredStatusChecksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateBranchProtectionRestrictions_shouldEqualItsBuilderCopy() {
        final GitHubUpdateBranchProtectionRestrictions fixture =
                BranchesCatalogFixtures.updateBranchProtectionRestrictions();

        assertThat(GitHubUpdateBranchProtectionRestrictionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updatePullRequestReviewProtectionPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdatePullRequestReviewProtectionPayload fixture =
                BranchesCatalogFixtures.updatePullRequestReviewProtectionPayload();

        assertThat(GitHubUpdatePullRequestReviewProtectionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateStatusCheckProtectionPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateStatusCheckProtectionPayload fixture =
                BranchesCatalogFixtures.updateStatusCheckProtectionPayload();

        assertThat(GitHubUpdateStatusCheckProtectionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void userAccessRestrictionsPayload_shouldEqualItsBuilderCopy() {
        final GitHubUserAccessRestrictionsPayload fixture = BranchesCatalogFixtures.userAccessRestrictionsPayload();

        assertThat(GitHubUserAccessRestrictionsPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
