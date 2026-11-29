package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RepositoriesCatalogFixturesTest {

    @Test
    void autolink_shouldEqualItsBuilderCopy() {
        final GitHubAutolink fixture = RepositoriesCatalogFixtures.autolink();

        assertThat(GitHubAutolinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void automatedSecurityFixesStatus_shouldEqualItsBuilderCopy() {
        final GitHubAutomatedSecurityFixesStatus fixture = RepositoriesCatalogFixtures.automatedSecurityFixesStatus();

        assertThat(GitHubAutomatedSecurityFixesStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void codeownersError_shouldEqualItsBuilderCopy() {
        final GitHubCodeownersError fixture = RepositoriesCatalogFixtures.codeownersError();

        assertThat(GitHubCodeownersErrorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codeownersErrors_shouldEqualItsBuilderCopy() {
        final GitHubCodeownersErrors fixture = RepositoriesCatalogFixtures.codeownersErrors();

        assertThat(GitHubCodeownersErrorsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codeownersErrorsFilter_shouldEqualItsBuilderCopy() {
        final GitHubCodeownersErrorsFilter fixture = RepositoriesCatalogFixtures.codeownersErrorsFilter();

        assertThat(GitHubCodeownersErrorsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void contentDirectoryEntry_shouldEqualItsBuilderCopy() {
        final GitHubContentDirectoryEntry fixture = RepositoriesCatalogFixtures.contentDirectoryEntry();

        assertThat(GitHubContentDirectoryEntryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void contentFile_shouldEqualItsBuilderCopy() {
        final GitHubContentFile fixture = RepositoriesCatalogFixtures.contentFile();

        assertThat(GitHubContentFileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void contentLinks_shouldEqualItsBuilderCopy() {
        final GitHubContentLinks fixture = RepositoriesCatalogFixtures.contentLinks();

        assertThat(GitHubContentLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void contentSubmodule_shouldEqualItsBuilderCopy() {
        final GitHubContentSubmodule fixture = RepositoriesCatalogFixtures.contentSubmodule();

        assertThat(GitHubContentSubmoduleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void contentSymlink_shouldEqualItsBuilderCopy() {
        final GitHubContentSymlink fixture = RepositoriesCatalogFixtures.contentSymlink();

        assertThat(GitHubContentSymlinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void contributor_shouldEqualItsBuilderCopy() {
        final GitHubContributor fixture = RepositoriesCatalogFixtures.contributor();

        assertThat(GitHubContributorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createAttestationPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateAttestationPayload fixture = RepositoriesCatalogFixtures.createAttestationPayload();

        assertThat(GitHubCreateAttestationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createAttestationPayloadCreateAttestationBundle_shouldEqualItsBuilderCopy() {
        final GitHubCreateAttestationPayloadCreateAttestationBundle fixture =
                RepositoriesCatalogFixtures.createAttestationPayloadCreateAttestationBundle();

        assertThat(GitHubCreateAttestationPayloadCreateAttestationBundleBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createAutolinkPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateAutolinkPayload fixture = RepositoriesCatalogFixtures.createAutolinkPayload();

        assertThat(GitHubCreateAutolinkPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createDispatchEventPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateDispatchEventPayload fixture = RepositoriesCatalogFixtures.createDispatchEventPayload();

        assertThat(GitHubCreateDispatchEventPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createForAuthenticatedUserPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateForAuthenticatedUserPayload fixture =
                RepositoriesCatalogFixtures.createForAuthenticatedUserPayload();

        assertThat(GitHubCreateForAuthenticatedUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createForkPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateForkPayload fixture = RepositoriesCatalogFixtures.createForkPayload();

        assertThat(GitHubCreateForkPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createInOrgPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateInOrgPayload fixture = RepositoriesCatalogFixtures.createInOrgPayload();

        assertThat(GitHubCreateInOrgPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createOrUpdateFileContentsPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrUpdateFileContentsPayload fixture =
                RepositoriesCatalogFixtures.createOrUpdateFileContentsPayload();

        assertThat(GitHubCreateOrUpdateFileContentsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createRepoRulesetPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateRepoRulesetPayload fixture = RepositoriesCatalogFixtures.createRepoRulesetPayload();

        assertThat(GitHubCreateRepoRulesetPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createUsingTemplatePayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateUsingTemplatePayload fixture = RepositoriesCatalogFixtures.createUsingTemplatePayload();

        assertThat(GitHubCreateUsingTemplatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createWebhookPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateWebhookPayload fixture = RepositoriesCatalogFixtures.createWebhookPayload();

        assertThat(GitHubCreateWebhookPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createdAttestation_shouldEqualItsBuilderCopy() {
        final GitHubCreatedAttestation fixture = RepositoriesCatalogFixtures.createdAttestation();

        assertThat(GitHubCreatedAttestationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void customPropertiesForReposCreateOrUpdateRepositoryValuesPayload_shouldEqualItsBuilderCopy() {
        final GitHubCustomPropertiesForReposCreateOrUpdateRepositoryValuesPayload fixture =
                RepositoriesCatalogFixtures.customPropertiesForReposCreateOrUpdateRepositoryValuesPayload();

        assertThat(GitHubCustomPropertiesForReposCreateOrUpdateRepositoryValuesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void deleteFileAuthor_shouldEqualItsBuilderCopy() {
        final GitHubDeleteFileAuthor fixture = RepositoriesCatalogFixtures.deleteFileAuthor();

        assertThat(GitHubDeleteFileAuthorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deleteFilePayload_shouldEqualItsBuilderCopy() {
        final GitHubDeleteFilePayload fixture = RepositoriesCatalogFixtures.deleteFilePayload();

        assertThat(GitHubDeleteFilePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void fileCommit_shouldEqualItsBuilderCopy() {
        final GitHubFileCommit fixture = RepositoriesCatalogFixtures.fileCommit();

        assertThat(GitHubFileCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void fileCommitContent_shouldEqualItsBuilderCopy() {
        final GitHubFileCommitContent fixture = RepositoriesCatalogFixtures.fileCommitContent();

        assertThat(GitHubFileCommitContentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void fileCommitContentLinks_shouldEqualItsBuilderCopy() {
        final GitHubFileCommitContentLinks fixture = RepositoriesCatalogFixtures.fileCommitContentLinks();

        assertThat(GitHubFileCommitContentLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void fileCommitParent_shouldEqualItsBuilderCopy() {
        final GitHubFileCommitParent fixture = RepositoriesCatalogFixtures.fileCommitParent();

        assertThat(GitHubFileCommitParentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void fileCommitPerson_shouldEqualItsBuilderCopy() {
        final GitHubFileCommitPerson fixture = RepositoriesCatalogFixtures.fileCommitPerson();

        assertThat(GitHubFileCommitPersonBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void fileCommitResult_shouldEqualItsBuilderCopy() {
        final GitHubFileCommitResult fixture = RepositoriesCatalogFixtures.fileCommitResult();

        assertThat(GitHubFileCommitResultBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void fileCommitResultVerification_shouldEqualItsBuilderCopy() {
        final GitHubFileCommitResultVerification fixture = RepositoriesCatalogFixtures.fileCommitResultVerification();

        assertThat(GitHubFileCommitResultVerificationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void fileCommitTree_shouldEqualItsBuilderCopy() {
        final GitHubFileCommitTree fixture = RepositoriesCatalogFixtures.fileCommitTree();

        assertThat(GitHubFileCommitTreeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void fileContentsAuthor_shouldEqualItsBuilderCopy() {
        final GitHubFileContentsAuthor fixture = RepositoriesCatalogFixtures.fileContentsAuthor();

        assertThat(GitHubFileContentsAuthorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getContentFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetContentFilter fixture = RepositoriesCatalogFixtures.getContentFilter();

        assertThat(GitHubGetContentFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getRepoRuleSuiteFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetRepoRuleSuiteFilter fixture = RepositoriesCatalogFixtures.getRepoRuleSuiteFilter();

        assertThat(GitHubGetRepoRuleSuiteFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getRepoRuleSuitesFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetRepoRuleSuitesFilter fixture = RepositoriesCatalogFixtures.getRepoRuleSuitesFilter();

        assertThat(GitHubGetRepoRuleSuitesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getRepoRulesetFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetRepoRulesetFilter fixture = RepositoriesCatalogFixtures.getRepoRulesetFilter();

        assertThat(GitHubGetRepoRulesetFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getRepoRulesetsFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetRepoRulesetsFilter fixture = RepositoriesCatalogFixtures.getRepoRulesetsFilter();

        assertThat(GitHubGetRepoRulesetsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void hook_shouldEqualItsBuilderCopy() {
        final GitHubHook fixture = RepositoriesCatalogFixtures.hook();

        assertThat(GitHubHookBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void hookResponse_shouldEqualItsBuilderCopy() {
        final GitHubHookResponse fixture = RepositoriesCatalogFixtures.hookResponse();

        assertThat(GitHubHookResponseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void immutableReleasesStatus_shouldEqualItsBuilderCopy() {
        final GitHubImmutableReleasesStatus fixture = RepositoriesCatalogFixtures.immutableReleasesStatus();

        assertThat(GitHubImmutableReleasesStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listActivitiesFilter_shouldEqualItsBuilderCopy() {
        final GitHubListActivitiesFilter fixture = RepositoriesCatalogFixtures.listActivitiesFilter();

        assertThat(GitHubListActivitiesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listAttestationsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListAttestationsFilter fixture = RepositoriesCatalogFixtures.listAttestationsFilter();

        assertThat(GitHubListAttestationsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listCacheInfoItem_shouldEqualItsBuilderCopy() {
        final GitHubListCacheInfoItem fixture = RepositoriesCatalogFixtures.listCacheInfoItem();

        assertThat(GitHubListCacheInfoItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listCacheInfoItemGit_shouldEqualItsBuilderCopy() {
        final GitHubListCacheInfoItemGit fixture = RepositoriesCatalogFixtures.listCacheInfoItemGit();

        assertThat(GitHubListCacheInfoItemGitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listContributorsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListContributorsFilter fixture = RepositoriesCatalogFixtures.listContributorsFilter();

        assertThat(GitHubListContributorsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listForAuthenticatedUserFilter_shouldEqualItsBuilderCopy() {
        final GitHubListForAuthenticatedUserFilter fixture =
                RepositoriesCatalogFixtures.listForAuthenticatedUserFilter();

        assertThat(GitHubListForAuthenticatedUserFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listForOrgFilter_shouldEqualItsBuilderCopy() {
        final GitHubListForOrgFilter fixture = RepositoriesCatalogFixtures.listForOrgFilter();

        assertThat(GitHubListForOrgFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listForUserFilter_shouldEqualItsBuilderCopy() {
        final GitHubListForUserFilter fixture = RepositoriesCatalogFixtures.listForUserFilter();

        assertThat(GitHubListForUserFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listForksFilter_shouldEqualItsBuilderCopy() {
        final GitHubListForksFilter fixture = RepositoriesCatalogFixtures.listForksFilter();

        assertThat(GitHubListForksFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listPublicFilter_shouldEqualItsBuilderCopy() {
        final GitHubListPublicFilter fixture = RepositoriesCatalogFixtures.listPublicFilter();

        assertThat(GitHubListPublicFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listRepoPushBypassRequestsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListRepoPushBypassRequestsFilter fixture =
                RepositoriesCatalogFixtures.listRepoPushBypassRequestsFilter();

        assertThat(GitHubListRepoPushBypassRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void planningStatus_shouldEqualItsBuilderCopy() {
        final GitHubPlanningStatus fixture = RepositoriesCatalogFixtures.planningStatus();

        assertThat(GitHubPlanningStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void privateVulnerabilityReportingStatus_shouldEqualItsBuilderCopy() {
        final GitHubPrivateVulnerabilityReportingStatus fixture =
                RepositoriesCatalogFixtures.privateVulnerabilityReportingStatus();

        assertThat(GitHubPrivateVulnerabilityReportingStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void replaceAllTopicsPayload_shouldEqualItsBuilderCopy() {
        final GitHubReplaceAllTopicsPayload fixture = RepositoriesCatalogFixtures.replaceAllTopicsPayload();

        assertThat(GitHubReplaceAllTopicsPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryActivity_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryActivity fixture = RepositoriesCatalogFixtures.repositoryActivity();

        assertThat(GitHubRepositoryActivityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryHashAlgorithmResponse_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryHashAlgorithmResponse fixture =
                RepositoriesCatalogFixtures.repositoryHashAlgorithmResponse();

        assertThat(GitHubRepositoryHashAlgorithmResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleBranchNamePatternDetailed_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleBranchNamePatternDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleBranchNamePatternDetailed();

        assertThat(GitHubRepositoryRuleBranchNamePatternDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleCodeCoverageDetailed_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleCodeCoverageDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleCodeCoverageDetailed();

        assertThat(GitHubRepositoryRuleCodeCoverageDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleCodeQualityDetailed_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleCodeQualityDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleCodeQualityDetailed();

        assertThat(GitHubRepositoryRuleCodeQualityDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleCodeScanningDetailed_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleCodeScanningDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleCodeScanningDetailed();

        assertThat(GitHubRepositoryRuleCodeScanningDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleCommitAuthorEmailPatternDetailed_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleCommitAuthorEmailPatternDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleCommitAuthorEmailPatternDetailed();

        assertThat(GitHubRepositoryRuleCommitAuthorEmailPatternDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleCommitMessagePatternDetailed_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleCommitMessagePatternDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleCommitMessagePatternDetailed();

        assertThat(GitHubRepositoryRuleCommitMessagePatternDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleCommitterEmailPatternDetailed_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleCommitterEmailPatternDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleCommitterEmailPatternDetailed();

        assertThat(GitHubRepositoryRuleCommitterEmailPatternDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleCopilotCodeReviewDetailed_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleCopilotCodeReviewDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleCopilotCodeReviewDetailed();

        assertThat(GitHubRepositoryRuleCopilotCodeReviewDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleCreationDetailed_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleCreationDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleCreationDetailed();

        assertThat(GitHubRepositoryRuleCreationDetailedBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleDeletionDetailed_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleDeletionDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleDeletionDetailed();

        assertThat(GitHubRepositoryRuleDeletionDetailedBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleFileExtensionRestrictionDetailed_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleFileExtensionRestrictionDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleFileExtensionRestrictionDetailed();

        assertThat(GitHubRepositoryRuleFileExtensionRestrictionDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleFilePathRestrictionDetailed_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleFilePathRestrictionDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleFilePathRestrictionDetailed();

        assertThat(GitHubRepositoryRuleFilePathRestrictionDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleLicenseComplianceScanningDetailed_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleLicenseComplianceScanningDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleLicenseComplianceScanningDetailed();

        assertThat(GitHubRepositoryRuleLicenseComplianceScanningDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleMaxFilePathLengthDetailed_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleMaxFilePathLengthDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleMaxFilePathLengthDetailed();

        assertThat(GitHubRepositoryRuleMaxFilePathLengthDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleMaxFileSizeDetailed_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleMaxFileSizeDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleMaxFileSizeDetailed();

        assertThat(GitHubRepositoryRuleMaxFileSizeDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleMergeQueueDetailed_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleMergeQueueDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleMergeQueueDetailed();

        assertThat(GitHubRepositoryRuleMergeQueueDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleNonFastForwardDetailed_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleNonFastForwardDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleNonFastForwardDetailed();

        assertThat(GitHubRepositoryRuleNonFastForwardDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRulePullRequestDetailed_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRulePullRequestDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRulePullRequestDetailed();

        assertThat(GitHubRepositoryRulePullRequestDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleRequiredDeploymentsDetailed_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleRequiredDeploymentsDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleRequiredDeploymentsDetailed();

        assertThat(GitHubRepositoryRuleRequiredDeploymentsDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleRequiredLinearHistoryDetailed_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleRequiredLinearHistoryDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleRequiredLinearHistoryDetailed();

        assertThat(GitHubRepositoryRuleRequiredLinearHistoryDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleRequiredSignaturesDetailed_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleRequiredSignaturesDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleRequiredSignaturesDetailed();

        assertThat(GitHubRepositoryRuleRequiredSignaturesDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleRequiredStatusChecksDetailed_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleRequiredStatusChecksDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleRequiredStatusChecksDetailed();

        assertThat(GitHubRepositoryRuleRequiredStatusChecksDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleRulesetInfo_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleRulesetInfo fixture = RepositoriesCatalogFixtures.repositoryRuleRulesetInfo();

        assertThat(GitHubRepositoryRuleRulesetInfoBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleTagNamePatternDetailed_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleTagNamePatternDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleTagNamePatternDetailed();

        assertThat(GitHubRepositoryRuleTagNamePatternDetailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleUpdateDetailed_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleUpdateDetailed fixture = RepositoriesCatalogFixtures.repositoryRuleUpdateDetailed();

        assertThat(GitHubRepositoryRuleUpdateDetailedBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleWorkflowsDetailed_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleWorkflowsDetailed fixture =
                RepositoriesCatalogFixtures.repositoryRuleWorkflowsDetailed();

        assertThat(GitHubRepositoryRuleWorkflowsDetailedBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryTag_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryTag fixture = RepositoriesCatalogFixtures.repositoryTag();

        assertThat(GitHubRepositoryTagBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryTagCommit_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryTagCommit fixture = RepositoriesCatalogFixtures.repositoryTagCommit();

        assertThat(GitHubRepositoryTagCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryTopics_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryTopics fixture = RepositoriesCatalogFixtures.repositoryTopics();

        assertThat(GitHubRepositoryTopicsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void transferPayload_shouldEqualItsBuilderCopy() {
        final GitHubTransferPayload fixture = RepositoriesCatalogFixtures.transferPayload();

        assertThat(GitHubTransferPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updatePayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdatePayload fixture = RepositoriesCatalogFixtures.updatePayload();

        assertThat(GitHubUpdatePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateRepoRulesetPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateRepoRulesetPayload fixture = RepositoriesCatalogFixtures.updateRepoRulesetPayload();

        assertThat(GitHubUpdateRepoRulesetPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateRepositorySecurityAndAnalysis_shouldEqualItsBuilderCopy() {
        final GitHubUpdateRepositorySecurityAndAnalysis fixture =
                RepositoriesCatalogFixtures.updateRepositorySecurityAndAnalysis();

        assertThat(GitHubUpdateRepositorySecurityAndAnalysisBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateWebhookPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateWebhookPayload fixture = RepositoriesCatalogFixtures.updateWebhookPayload();

        assertThat(GitHubUpdateWebhookPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
