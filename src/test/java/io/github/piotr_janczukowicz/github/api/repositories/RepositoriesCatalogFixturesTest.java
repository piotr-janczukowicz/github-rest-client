package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RepositoriesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAutolinkIsCopied() {
        final GitHubAutolink fixture = RepositoriesCatalogFixtures.autolink();

        assertThat(GitHubAutolinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutomatedSecurityFixesStatusIsCopied() {
        final GitHubAutomatedSecurityFixesStatus fixture = RepositoriesCatalogFixtures.automatedSecurityFixesStatus();

        assertThat(GitHubAutomatedSecurityFixesStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeownersErrorIsCopied() {
        final GitHubCodeownersError fixture = RepositoriesCatalogFixtures.codeownersError();

        assertThat(GitHubCodeownersErrorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeownersErrorsIsCopied() {
        final GitHubCodeownersErrors fixture = RepositoriesCatalogFixtures.codeownersErrors();

        assertThat(GitHubCodeownersErrorsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeownersErrorsFilterIsCopied() {
        final GitHubCodeownersErrorsFilter fixture = RepositoriesCatalogFixtures.codeownersErrorsFilter();

        assertThat(GitHubCodeownersErrorsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContentDirectoryEntryIsCopied() {
        final GitHubContentDirectoryEntry fixture = RepositoriesCatalogFixtures.contentDirectoryEntry();

        assertThat(GitHubContentDirectoryEntryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContentFileIsCopied() {
        final GitHubContentFile fixture = RepositoriesCatalogFixtures.contentFile();

        assertThat(GitHubContentFileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContentLinksIsCopied() {
        final GitHubContentLinks fixture = RepositoriesCatalogFixtures.contentLinks();

        assertThat(GitHubContentLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContentSubmoduleIsCopied() {
        final GitHubContentSubmodule fixture = RepositoriesCatalogFixtures.contentSubmodule();

        assertThat(GitHubContentSubmoduleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContentSymlinkIsCopied() {
        final GitHubContentSymlink fixture = RepositoriesCatalogFixtures.contentSymlink();

        assertThat(GitHubContentSymlinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContributorIsCopied() {
        final GitHubContributor fixture = RepositoriesCatalogFixtures.contributor();

        assertThat(GitHubContributorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateAttestationPayloadIsCopied() {
        final GitHubCreateAttestationPayload fixture = RepositoriesCatalogFixtures.createAttestationPayload();

        assertThat(GitHubCreateAttestationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateAttestationPayloadCreateAttestationBundleIsCopied() {
        final GitHubCreateAttestationPayloadCreateAttestationBundle fixture =
                RepositoriesCatalogFixtures.createAttestationPayloadCreateAttestationBundle();

        assertThat(GitHubCreateAttestationPayloadCreateAttestationBundleBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateAutolinkPayloadIsCopied() {
        final GitHubCreateAutolinkPayload fixture = RepositoriesCatalogFixtures.createAutolinkPayload();

        assertThat(GitHubCreateAutolinkPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateDispatchEventPayloadIsCopied() {
        final GitHubCreateDispatchEventPayload fixture = RepositoriesCatalogFixtures.createDispatchEventPayload();

        assertThat(GitHubCreateDispatchEventPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateForkPayloadIsCopied() {
        final GitHubCreateForkPayload fixture = RepositoriesCatalogFixtures.createForkPayload();

        assertThat(GitHubCreateForkPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrUpdateFileContentsPayloadIsCopied() {
        final GitHubCreateOrUpdateFileContentsPayload fixture =
                RepositoriesCatalogFixtures.createOrUpdateFileContentsPayload();

        assertThat(GitHubCreateOrUpdateFileContentsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepoRulesetPayloadIsCopied() {
        final GitHubCreateRepoRulesetPayload fixture = RepositoriesCatalogFixtures.createRepoRulesetPayload();

        assertThat(GitHubCreateRepoRulesetPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepositoryForAuthenticatedUserPayloadIsCopied() {
        final GitHubCreateRepositoryForAuthenticatedUserPayload fixture =
                RepositoriesCatalogFixtures.createRepositoryForAuthenticatedUserPayload();

        assertThat(GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepositoryInOrgPayloadIsCopied() {
        final GitHubCreateRepositoryInOrgPayload fixture = RepositoriesCatalogFixtures.createRepositoryInOrgPayload();

        assertThat(GitHubCreateRepositoryInOrgPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepositoryUsingTemplatePayloadIsCopied() {
        final GitHubCreateRepositoryUsingTemplatePayload fixture =
                RepositoriesCatalogFixtures.createRepositoryUsingTemplatePayload();

        assertThat(GitHubCreateRepositoryUsingTemplatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateWebhookPayloadIsCopied() {
        final GitHubCreateWebhookPayload fixture = RepositoriesCatalogFixtures.createWebhookPayload();

        assertThat(GitHubCreateWebhookPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreatedAttestationIsCopied() {
        final GitHubCreatedAttestation fixture = RepositoriesCatalogFixtures.createdAttestation();

        assertThat(GitHubCreatedAttestationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCustomPropertiesForReposCreateOrUpdateRepositoryValuesPayloadIsCopied() {
        final GitHubCustomPropertiesForReposCreateOrUpdateRepositoryValuesPayload fixture =
                RepositoriesCatalogFixtures.customPropertiesForReposCreateOrUpdateRepositoryValuesPayload();

        assertThat(GitHubCustomPropertiesForReposCreateOrUpdateRepositoryValuesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteFileAuthorIsCopied() {
        final GitHubDeleteFileAuthor fixture = RepositoriesCatalogFixtures.deleteFileAuthor();

        assertThat(GitHubDeleteFileAuthorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteFilePayloadIsCopied() {
        final GitHubDeleteFilePayload fixture = RepositoriesCatalogFixtures.deleteFilePayload();

        assertThat(GitHubDeleteFilePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFileCommitIsCopied() {
        final GitHubFileCommit fixture = RepositoriesCatalogFixtures.fileCommit();

        assertThat(GitHubFileCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFileCommitContentIsCopied() {
        final GitHubFileCommitContent fixture = RepositoriesCatalogFixtures.fileCommitContent();

        assertThat(GitHubFileCommitContentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFileCommitContentLinksIsCopied() {
        final GitHubFileCommitContentLinks fixture = RepositoriesCatalogFixtures.fileCommitContentLinks();

        assertThat(GitHubFileCommitContentLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFileCommitParentIsCopied() {
        final GitHubFileCommitParent fixture = RepositoriesCatalogFixtures.fileCommitParent();

        assertThat(GitHubFileCommitParentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFileCommitPersonIsCopied() {
        final GitHubFileCommitPerson fixture = RepositoriesCatalogFixtures.fileCommitPerson();

        assertThat(GitHubFileCommitPersonBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFileCommitResultIsCopied() {
        final GitHubFileCommitResult fixture = RepositoriesCatalogFixtures.fileCommitResult();

        assertThat(GitHubFileCommitResultBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFileCommitResultVerificationIsCopied() {
        final GitHubFileCommitResultVerification fixture = RepositoriesCatalogFixtures.fileCommitResultVerification();

        assertThat(GitHubFileCommitResultVerificationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFileCommitTreeIsCopied() {
        final GitHubFileCommitTree fixture = RepositoriesCatalogFixtures.fileCommitTree();

        assertThat(GitHubFileCommitTreeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFileContentsAuthorIsCopied() {
        final GitHubFileContentsAuthor fixture = RepositoriesCatalogFixtures.fileContentsAuthor();

        assertThat(GitHubFileContentsAuthorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetContentFilterIsCopied() {
        final GitHubGetContentFilter fixture = RepositoriesCatalogFixtures.getContentFilter();

        assertThat(GitHubGetContentFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetRepoRuleSuiteFilterIsCopied() {
        final GitHubGetRepoRuleSuiteFilter fixture = RepositoriesCatalogFixtures.getRepoRuleSuiteFilter();

        assertThat(GitHubGetRepoRuleSuiteFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetRepoRuleSuitesFilterIsCopied() {
        final GitHubGetRepoRuleSuitesFilter fixture = RepositoriesCatalogFixtures.getRepoRuleSuitesFilter();

        assertThat(GitHubGetRepoRuleSuitesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetRepoRulesetFilterIsCopied() {
        final GitHubGetRepoRulesetFilter fixture = RepositoriesCatalogFixtures.getRepoRulesetFilter();

        assertThat(GitHubGetRepoRulesetFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetRepoRulesetsFilterIsCopied() {
        final GitHubGetRepoRulesetsFilter fixture = RepositoriesCatalogFixtures.getRepoRulesetsFilter();

        assertThat(GitHubGetRepoRulesetsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenHookIsCopied() {
        final GitHubHook fixture = RepositoriesCatalogFixtures.hook();

        assertThat(GitHubHookBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenHookResponseIsCopied() {
        final GitHubHookResponse fixture = RepositoriesCatalogFixtures.hookResponse();

        assertThat(GitHubHookResponseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenImmutableReleasesStatusIsCopied() {
        final GitHubImmutableReleasesStatus fixture = RepositoriesCatalogFixtures.immutableReleasesStatus();

        assertThat(GitHubImmutableReleasesStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListActivitiesFilterIsCopied() {
        final GitHubListActivitiesFilter fixture = RepositoriesCatalogFixtures.listActivitiesFilter();

        assertThat(GitHubListActivitiesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAttestationsFilterIsCopied() {
        final GitHubListAttestationsFilter fixture = RepositoriesCatalogFixtures.listAttestationsFilter();

        assertThat(GitHubListAttestationsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListCacheInfoItemIsCopied() {
        final GitHubListCacheInfoItem fixture = RepositoriesCatalogFixtures.listCacheInfoItem();

        assertThat(GitHubListCacheInfoItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListCacheInfoItemGitIsCopied() {
        final GitHubListCacheInfoItemGit fixture = RepositoriesCatalogFixtures.listCacheInfoItemGit();

        assertThat(GitHubListCacheInfoItemGitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListContributorsFilterIsCopied() {
        final GitHubListContributorsFilter fixture = RepositoriesCatalogFixtures.listContributorsFilter();

        assertThat(GitHubListContributorsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListForksFilterIsCopied() {
        final GitHubListForksFilter fixture = RepositoriesCatalogFixtures.listForksFilter();

        assertThat(GitHubListForksFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListPublicRepositoriesFilterIsCopied() {
        final GitHubListPublicRepositoriesFilter fixture = RepositoriesCatalogFixtures.listPublicRepositoriesFilter();

        assertThat(GitHubListPublicRepositoriesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepoPushBypassRequestsFilterIsCopied() {
        final GitHubListRepoPushBypassRequestsFilter fixture =
                RepositoriesCatalogFixtures.listRepoPushBypassRequestsFilter();

        assertThat(GitHubListRepoPushBypassRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepositoriesForAuthenticatedUserFilterIsCopied() {
        final GitHubListRepositoriesForAuthenticatedUserFilter fixture =
                RepositoriesCatalogFixtures.listRepositoriesForAuthenticatedUserFilter();

        assertThat(GitHubListRepositoriesForAuthenticatedUserFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepositoriesForOrgFilterIsCopied() {
        final GitHubListRepositoriesForOrgFilter fixture = RepositoriesCatalogFixtures.listRepositoriesForOrgFilter();

        assertThat(GitHubListRepositoriesForOrgFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepositoriesForUserFilterIsCopied() {
        final GitHubListRepositoriesForUserFilter fixture = RepositoriesCatalogFixtures.listRepositoriesForUserFilter();

        assertThat(GitHubListRepositoriesForUserFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPlanningStatusIsCopied() {
        final GitHubPlanningStatus fixture = RepositoriesCatalogFixtures.planningStatus();

        assertThat(GitHubPlanningStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPrivateVulnerabilityReportingStatusIsCopied() {
        final GitHubPrivateVulnerabilityReportingStatus fixture =
                RepositoriesCatalogFixtures.privateVulnerabilityReportingStatus();

        assertThat(GitHubPrivateVulnerabilityReportingStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReplaceAllTopicsPayloadIsCopied() {
        final GitHubReplaceAllTopicsPayload fixture = RepositoriesCatalogFixtures.replaceAllTopicsPayload();

        assertThat(GitHubReplaceAllTopicsPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryActivityIsCopied() {
        final GitHubRepositoryActivity fixture = RepositoriesCatalogFixtures.repositoryActivity();

        assertThat(GitHubRepositoryActivityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryHashAlgorithmResponseIsCopied() {
        final GitHubRepositoryHashAlgorithmResponse fixture =
                RepositoriesCatalogFixtures.repositoryHashAlgorithmResponse();

        assertThat(GitHubRepositoryHashAlgorithmResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleBranchNamePatternDetailedIsCopied() {
        final GitHubRepositoryRuleBranchNamePatternDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleBranchNamePatternDetailed();

        assertThat(GitHubRepositoryRuleBranchNamePatternDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleCodeCoverageDetailedIsCopied() {
        final GitHubRepositoryRuleCodeCoverageDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleCodeCoverageDetailed();

        assertThat(GitHubRepositoryRuleCodeCoverageDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleCodeQualityDetailedIsCopied() {
        final GitHubRepositoryRuleCodeQualityDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleCodeQualityDetailed();

        assertThat(GitHubRepositoryRuleCodeQualityDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleCodeScanningDetailedIsCopied() {
        final GitHubRepositoryRuleCodeScanningDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleCodeScanningDetailed();

        assertThat(GitHubRepositoryRuleCodeScanningDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleCommitAuthorEmailPatternDetailedIsCopied() {
        final GitHubRepositoryRuleCommitAuthorEmailPatternDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleCommitAuthorEmailPatternDetailed();

        assertThat(GitHubRepositoryRuleCommitAuthorEmailPatternDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleCommitMessagePatternDetailedIsCopied() {
        final GitHubRepositoryRuleCommitMessagePatternDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleCommitMessagePatternDetailed();

        assertThat(GitHubRepositoryRuleCommitMessagePatternDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleCommitterEmailPatternDetailedIsCopied() {
        final GitHubRepositoryRuleCommitterEmailPatternDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleCommitterEmailPatternDetailed();

        assertThat(GitHubRepositoryRuleCommitterEmailPatternDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleCopilotCodeReviewDetailedIsCopied() {
        final GitHubRepositoryRuleCopilotCodeReviewDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleCopilotCodeReviewDetailed();

        assertThat(GitHubRepositoryRuleCopilotCodeReviewDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleCreationDetailedIsCopied() {
        final GitHubRepositoryRuleCreationDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleCreationDetailed();

        assertThat(GitHubRepositoryRuleCreationDetailedBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleDeletionDetailedIsCopied() {
        final GitHubRepositoryRuleDeletionDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleDeletionDetailed();

        assertThat(GitHubRepositoryRuleDeletionDetailedBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleFileExtensionRestrictionDetailedIsCopied() {
        final GitHubRepositoryRuleFileExtensionRestrictionDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleFileExtensionRestrictionDetailed();

        assertThat(GitHubRepositoryRuleFileExtensionRestrictionDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleFilePathRestrictionDetailedIsCopied() {
        final GitHubRepositoryRuleFilePathRestrictionDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleFilePathRestrictionDetailed();

        assertThat(GitHubRepositoryRuleFilePathRestrictionDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleLicenseComplianceScanningDetailedIsCopied() {
        final GitHubRepositoryRuleLicenseComplianceScanningDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleLicenseComplianceScanningDetailed();

        assertThat(GitHubRepositoryRuleLicenseComplianceScanningDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleMaxFilePathLengthDetailedIsCopied() {
        final GitHubRepositoryRuleMaxFilePathLengthDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleMaxFilePathLengthDetailed();

        assertThat(GitHubRepositoryRuleMaxFilePathLengthDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleMaxFileSizeDetailedIsCopied() {
        final GitHubRepositoryRuleMaxFileSizeDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleMaxFileSizeDetailed();

        assertThat(GitHubRepositoryRuleMaxFileSizeDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleMergeQueueDetailedIsCopied() {
        final GitHubRepositoryRuleMergeQueueDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleMergeQueueDetailed();

        assertThat(GitHubRepositoryRuleMergeQueueDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleNonFastForwardDetailedIsCopied() {
        final GitHubRepositoryRuleNonFastForwardDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleNonFastForwardDetailed();

        assertThat(GitHubRepositoryRuleNonFastForwardDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRulePullRequestDetailedIsCopied() {
        final GitHubRepositoryRulePullRequestDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRulePullRequestDetailed();

        assertThat(GitHubRepositoryRulePullRequestDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleRequiredDeploymentsDetailedIsCopied() {
        final GitHubRepositoryRuleRequiredDeploymentsDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleRequiredDeploymentsDetailed();

        assertThat(GitHubRepositoryRuleRequiredDeploymentsDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleRequiredLinearHistoryDetailedIsCopied() {
        final GitHubRepositoryRuleRequiredLinearHistoryDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleRequiredLinearHistoryDetailed();

        assertThat(GitHubRepositoryRuleRequiredLinearHistoryDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleRequiredSignaturesDetailedIsCopied() {
        final GitHubRepositoryRuleRequiredSignaturesDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleRequiredSignaturesDetailed();

        assertThat(GitHubRepositoryRuleRequiredSignaturesDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleRequiredStatusChecksDetailedIsCopied() {
        final GitHubRepositoryRuleRequiredStatusChecksDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleRequiredStatusChecksDetailed();

        assertThat(GitHubRepositoryRuleRequiredStatusChecksDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleRulesetInfoIsCopied() {
        final GitHubRepositoryRuleRulesetInfo fixture = RepositoriesCatalogFixtures.repositoryRuleRulesetInfo();

        assertThat(GitHubRepositoryRuleRulesetInfoBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleTagNamePatternDetailedIsCopied() {
        final GitHubRepositoryRuleTagNamePatternDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleTagNamePatternDetailed();

        assertThat(GitHubRepositoryRuleTagNamePatternDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleUpdateDetailedIsCopied() {
        final GitHubRepositoryRuleUpdateDetailed fixture = RepositoriesCatalogFixtures.repositoryRuleUpdateDetailed();

        assertThat(GitHubRepositoryRuleUpdateDetailedBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleWorkflowsDetailedIsCopied() {
        final GitHubRepositoryRuleWorkflowsDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleWorkflowsDetailed();

        assertThat(GitHubRepositoryRuleWorkflowsDetailedBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryTagIsCopied() {
        final GitHubRepositoryTag fixture = RepositoriesCatalogFixtures.repositoryTag();

        assertThat(GitHubRepositoryTagBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryTagCommitIsCopied() {
        final GitHubRepositoryTagCommit fixture = RepositoriesCatalogFixtures.repositoryTagCommit();

        assertThat(GitHubRepositoryTagCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryTopicsIsCopied() {
        final GitHubRepositoryTopics fixture = RepositoriesCatalogFixtures.repositoryTopics();

        assertThat(GitHubRepositoryTopicsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTransferRepositoryPayloadIsCopied() {
        final GitHubTransferRepositoryPayload fixture = RepositoriesCatalogFixtures.transferRepositoryPayload();

        assertThat(GitHubTransferRepositoryPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepoRulesetPayloadIsCopied() {
        final GitHubUpdateRepoRulesetPayload fixture = RepositoriesCatalogFixtures.updateRepoRulesetPayload();

        assertThat(GitHubUpdateRepoRulesetPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepositoryPayloadIsCopied() {
        final GitHubUpdateRepositoryPayload fixture = RepositoriesCatalogFixtures.updateRepositoryPayload();

        assertThat(GitHubUpdateRepositoryPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepositorySecurityAndAnalysisIsCopied() {
        final GitHubUpdateRepositorySecurityAndAnalysis fixture =
                RepositoriesCatalogFixtures.updateRepositorySecurityAndAnalysis();

        assertThat(GitHubUpdateRepositorySecurityAndAnalysisBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateWebhookPayloadIsCopied() {
        final GitHubUpdateWebhookPayload fixture = RepositoriesCatalogFixtures.updateWebhookPayload();

        assertThat(GitHubUpdateWebhookPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
