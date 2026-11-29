package io.github.piotr_janczukowicz.github.api.codescanning;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CodeScanningCatalogFixturesTest {

    @Test
    void codeScanningAiScanEnablement_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningAiScanEnablement fixture = CodeScanningCatalogFixtures.codeScanningAiScanEnablement();

        assertThat(GitHubCodeScanningAiScanEnablementBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningAiScanEnablementUpdate_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningAiScanEnablementUpdate fixture =
                CodeScanningCatalogFixtures.codeScanningAiScanEnablementUpdate();

        assertThat(GitHubCodeScanningAiScanEnablementUpdateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningAiScanOrgEnablementUpdate_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningAiScanOrgEnablementUpdate fixture =
                CodeScanningCatalogFixtures.codeScanningAiScanOrgEnablementUpdate();

        assertThat(GitHubCodeScanningAiScanOrgEnablementUpdateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningAiScanOrgSettings_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningAiScanOrgSettings fixture = CodeScanningCatalogFixtures.codeScanningAiScanOrgSettings();

        assertThat(GitHubCodeScanningAiScanOrgSettingsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningAlert_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningAlert fixture = CodeScanningCatalogFixtures.codeScanningAlert();

        assertThat(GitHubCodeScanningAlertBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codeScanningAlertDismissalRequest_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningAlertDismissalRequest fixture =
                CodeScanningCatalogFixtures.codeScanningAlertDismissalRequest();

        assertThat(GitHubCodeScanningAlertDismissalRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningAlertDismissalRequestData_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningAlertDismissalRequestData fixture =
                CodeScanningCatalogFixtures.codeScanningAlertDismissalRequestData();

        assertThat(GitHubCodeScanningAlertDismissalRequestDataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningAlertDismissalRequestOrganization_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningAlertDismissalRequestOrganization fixture =
                CodeScanningCatalogFixtures.codeScanningAlertDismissalRequestOrganization();

        assertThat(GitHubCodeScanningAlertDismissalRequestOrganizationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningAlertDismissalRequestRepository_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningAlertDismissalRequestRepository fixture =
                CodeScanningCatalogFixtures.codeScanningAlertDismissalRequestRepository();

        assertThat(GitHubCodeScanningAlertDismissalRequestRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningAlertDismissalRequestRequester_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningAlertDismissalRequestRequester fixture =
                CodeScanningCatalogFixtures.codeScanningAlertDismissalRequestRequester();

        assertThat(GitHubCodeScanningAlertDismissalRequestRequesterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningAlertInstance_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningAlertInstance fixture = CodeScanningCatalogFixtures.codeScanningAlertInstance();

        assertThat(GitHubCodeScanningAlertInstanceBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningAlertInstanceList_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningAlertInstanceList fixture = CodeScanningCatalogFixtures.codeScanningAlertInstanceList();

        assertThat(GitHubCodeScanningAlertInstanceListBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningAlertInstanceListMessage_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningAlertInstanceListMessage fixture =
                CodeScanningCatalogFixtures.codeScanningAlertInstanceListMessage();

        assertThat(GitHubCodeScanningAlertInstanceListMessageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningAlertInstanceMessage_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningAlertInstanceMessage fixture =
                CodeScanningCatalogFixtures.codeScanningAlertInstanceMessage();

        assertThat(GitHubCodeScanningAlertInstanceMessageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningAlertItems_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningAlertItems fixture = CodeScanningCatalogFixtures.codeScanningAlertItems();

        assertThat(GitHubCodeScanningAlertItemsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codeScanningAlertLinkedIssue_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningAlertLinkedIssue fixture = CodeScanningCatalogFixtures.codeScanningAlertLinkedIssue();

        assertThat(GitHubCodeScanningAlertLinkedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningAlertLocation_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningAlertLocation fixture = CodeScanningCatalogFixtures.codeScanningAlertLocation();

        assertThat(GitHubCodeScanningAlertLocationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningAlertRule_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningAlertRule fixture = CodeScanningCatalogFixtures.codeScanningAlertRule();

        assertThat(GitHubCodeScanningAlertRuleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codeScanningAlertRuleSummary_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningAlertRuleSummary fixture = CodeScanningCatalogFixtures.codeScanningAlertRuleSummary();

        assertThat(GitHubCodeScanningAlertRuleSummaryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningAnalysis_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningAnalysis fixture = CodeScanningCatalogFixtures.codeScanningAnalysis();

        assertThat(GitHubCodeScanningAnalysisBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codeScanningAnalysisDeletion_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningAnalysisDeletion fixture = CodeScanningCatalogFixtures.codeScanningAnalysisDeletion();

        assertThat(GitHubCodeScanningAnalysisDeletionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningAnalysisTool_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningAnalysisTool fixture = CodeScanningCatalogFixtures.codeScanningAnalysisTool();

        assertThat(GitHubCodeScanningAnalysisToolBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningAutofix_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningAutofix fixture = CodeScanningCatalogFixtures.codeScanningAutofix();

        assertThat(GitHubCodeScanningAutofixBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codeScanningAutofixCommits_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningAutofixCommits fixture = CodeScanningCatalogFixtures.codeScanningAutofixCommits();

        assertThat(GitHubCodeScanningAutofixCommitsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningAutofixCommitsResponse_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningAutofixCommitsResponse fixture =
                CodeScanningCatalogFixtures.codeScanningAutofixCommitsResponse();

        assertThat(GitHubCodeScanningAutofixCommitsResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningCodeqlDatabase_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningCodeqlDatabase fixture = CodeScanningCatalogFixtures.codeScanningCodeqlDatabase();

        assertThat(GitHubCodeScanningCodeqlDatabaseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningDefaultSetup_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningDefaultSetup fixture = CodeScanningCatalogFixtures.codeScanningDefaultSetup();

        assertThat(GitHubCodeScanningDefaultSetupBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningDefaultSetupUpdate_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningDefaultSetupUpdate fixture =
                CodeScanningCatalogFixtures.codeScanningDefaultSetupUpdate();

        assertThat(GitHubCodeScanningDefaultSetupUpdateBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningDefaultSetupUpdateResponse_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningDefaultSetupUpdateResponse fixture =
                CodeScanningCatalogFixtures.codeScanningDefaultSetupUpdateResponse();

        assertThat(GitHubCodeScanningDefaultSetupUpdateResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningOrganizationAlertItems_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningOrganizationAlertItems fixture =
                CodeScanningCatalogFixtures.codeScanningOrganizationAlertItems();

        assertThat(GitHubCodeScanningOrganizationAlertItemsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningSarifsReceipt_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningSarifsReceipt fixture = CodeScanningCatalogFixtures.codeScanningSarifsReceipt();

        assertThat(GitHubCodeScanningSarifsReceiptBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningSarifsStatus_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningSarifsStatus fixture = CodeScanningCatalogFixtures.codeScanningSarifsStatus();

        assertThat(GitHubCodeScanningSarifsStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningVariantAnalysis_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningVariantAnalysis fixture = CodeScanningCatalogFixtures.codeScanningVariantAnalysis();

        assertThat(GitHubCodeScanningVariantAnalysisBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningVariantAnalysisRepoTask_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningVariantAnalysisRepoTask fixture =
                CodeScanningCatalogFixtures.codeScanningVariantAnalysisRepoTask();

        assertThat(GitHubCodeScanningVariantAnalysisRepoTaskBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningVariantAnalysisRepository_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningVariantAnalysisRepository fixture =
                CodeScanningCatalogFixtures.codeScanningVariantAnalysisRepository();

        assertThat(GitHubCodeScanningVariantAnalysisRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningVariantAnalysisScannedRepository_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningVariantAnalysisScannedRepository fixture =
                CodeScanningCatalogFixtures.codeScanningVariantAnalysisScannedRepository();

        assertThat(GitHubCodeScanningVariantAnalysisScannedRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningVariantAnalysisSkippedRepoGroup_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningVariantAnalysisSkippedRepoGroup fixture =
                CodeScanningCatalogFixtures.codeScanningVariantAnalysisSkippedRepoGroup();

        assertThat(GitHubCodeScanningVariantAnalysisSkippedRepoGroupBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningVariantAnalysisSkippedRepositories_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningVariantAnalysisSkippedRepositories fixture =
                CodeScanningCatalogFixtures.codeScanningVariantAnalysisSkippedRepositories();

        assertThat(GitHubCodeScanningVariantAnalysisSkippedRepositoriesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void codeScanningVariantAnalysisSkippedRepositoriesNotFoundRepos_shouldEqualItsBuilderCopy() {
        final GitHubCodeScanningVariantAnalysisSkippedRepositoriesNotFoundRepos fixture =
                CodeScanningCatalogFixtures.codeScanningVariantAnalysisSkippedRepositoriesNotFoundRepos();

        assertThat(GitHubCodeScanningVariantAnalysisSkippedRepositoriesNotFoundReposBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createVariantAnalysisPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateVariantAnalysisPayload fixture = CodeScanningCatalogFixtures.createVariantAnalysisPayload();

        assertThat(GitHubCreateVariantAnalysisPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void deleteAnalysisFilter_shouldEqualItsBuilderCopy() {
        final GitHubDeleteAnalysisFilter fixture = CodeScanningCatalogFixtures.deleteAnalysisFilter();

        assertThat(GitHubDeleteAnalysisFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listAlertInstancesFilter_shouldEqualItsBuilderCopy() {
        final GitHubListAlertInstancesFilter fixture = CodeScanningCatalogFixtures.listAlertInstancesFilter();

        assertThat(GitHubListAlertInstancesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listAlertsForEnterpriseFilter_shouldEqualItsBuilderCopy() {
        final GitHubListAlertsForEnterpriseFilter fixture = CodeScanningCatalogFixtures.listAlertsForEnterpriseFilter();

        assertThat(GitHubListAlertsForEnterpriseFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listAlertsForOrgFilter_shouldEqualItsBuilderCopy() {
        final GitHubListAlertsForOrgFilter fixture = CodeScanningCatalogFixtures.listAlertsForOrgFilter();

        assertThat(GitHubListAlertsForOrgFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listAlertsForRepoFilter_shouldEqualItsBuilderCopy() {
        final GitHubListAlertsForRepoFilter fixture = CodeScanningCatalogFixtures.listAlertsForRepoFilter();

        assertThat(GitHubListAlertsForRepoFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listDismissalRequestsForRepoFilter_shouldEqualItsBuilderCopy() {
        final GitHubListDismissalRequestsForRepoFilter fixture =
                CodeScanningCatalogFixtures.listDismissalRequestsForRepoFilter();

        assertThat(GitHubListDismissalRequestsForRepoFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listOrgDismissalRequestsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListOrgDismissalRequestsFilter fixture =
                CodeScanningCatalogFixtures.listOrgDismissalRequestsFilter();

        assertThat(GitHubListOrgDismissalRequestsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listRecentAnalysesFilter_shouldEqualItsBuilderCopy() {
        final GitHubListRecentAnalysesFilter fixture = CodeScanningCatalogFixtures.listRecentAnalysesFilter();

        assertThat(GitHubListRecentAnalysesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestsOnAlerts_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestsOnAlerts fixture = CodeScanningCatalogFixtures.pullRequestsOnAlerts();

        assertThat(GitHubPullRequestsOnAlertsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void reviewDismissalRequestPayload_shouldEqualItsBuilderCopy() {
        final GitHubReviewDismissalRequestPayload fixture = CodeScanningCatalogFixtures.reviewDismissalRequestPayload();

        assertThat(GitHubReviewDismissalRequestPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateAlertPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateAlertPayload fixture = CodeScanningCatalogFixtures.updateAlertPayload();

        assertThat(GitHubUpdateAlertPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void uploadSarifPayload_shouldEqualItsBuilderCopy() {
        final GitHubUploadSarifPayload fixture = CodeScanningCatalogFixtures.uploadSarifPayload();

        assertThat(GitHubUploadSarifPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
