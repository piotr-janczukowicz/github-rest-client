package io.github.piotr_janczukowicz.github.api.codescanning;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CodeScanningCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningAiScanEnablementIsCopied() {
        final GitHubCodeScanningAiScanEnablement fixture = CodeScanningCatalogFixtures.codeScanningAiScanEnablement();

        assertThat(GitHubCodeScanningAiScanEnablementBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningAiScanEnablementUpdateIsCopied() {
        final GitHubCodeScanningAiScanEnablementUpdate fixture =
                CodeScanningCatalogFixtures.codeScanningAiScanEnablementUpdate();

        assertThat(GitHubCodeScanningAiScanEnablementUpdateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningAiScanOrgEnablementUpdateIsCopied() {
        final GitHubCodeScanningAiScanOrgEnablementUpdate fixture =
                CodeScanningCatalogFixtures.codeScanningAiScanOrgEnablementUpdate();

        assertThat(GitHubCodeScanningAiScanOrgEnablementUpdateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningAiScanOrgSettingsIsCopied() {
        final GitHubCodeScanningAiScanOrgSettings fixture = CodeScanningCatalogFixtures.codeScanningAiScanOrgSettings();

        assertThat(GitHubCodeScanningAiScanOrgSettingsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningAlertIsCopied() {
        final GitHubCodeScanningAlert fixture = CodeScanningCatalogFixtures.codeScanningAlert();

        assertThat(GitHubCodeScanningAlertBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningAlertDismissalRequestIsCopied() {
        final GitHubCodeScanningAlertDismissalRequest fixture =
                CodeScanningCatalogFixtures.codeScanningAlertDismissalRequest();

        assertThat(GitHubCodeScanningAlertDismissalRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningAlertDismissalRequestDataIsCopied() {
        final GitHubCodeScanningAlertDismissalRequestData fixture =
                CodeScanningCatalogFixtures.codeScanningAlertDismissalRequestData();

        assertThat(GitHubCodeScanningAlertDismissalRequestDataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningAlertDismissalRequestOrganizationIsCopied() {
        final GitHubCodeScanningAlertDismissalRequestOrganization fixture =
                CodeScanningCatalogFixtures.codeScanningAlertDismissalRequestOrganization();

        assertThat(GitHubCodeScanningAlertDismissalRequestOrganizationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningAlertDismissalRequestRepositoryIsCopied() {
        final GitHubCodeScanningAlertDismissalRequestRepository fixture =
                CodeScanningCatalogFixtures.codeScanningAlertDismissalRequestRepository();

        assertThat(GitHubCodeScanningAlertDismissalRequestRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningAlertDismissalRequestRequesterIsCopied() {
        final GitHubCodeScanningAlertDismissalRequestRequester fixture =
                CodeScanningCatalogFixtures.codeScanningAlertDismissalRequestRequester();

        assertThat(GitHubCodeScanningAlertDismissalRequestRequesterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningAlertInstanceIsCopied() {
        final GitHubCodeScanningAlertInstance fixture = CodeScanningCatalogFixtures.codeScanningAlertInstance();

        assertThat(GitHubCodeScanningAlertInstanceBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningAlertInstanceListIsCopied() {
        final GitHubCodeScanningAlertInstanceList fixture = CodeScanningCatalogFixtures.codeScanningAlertInstanceList();

        assertThat(GitHubCodeScanningAlertInstanceListBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningAlertInstanceListMessageIsCopied() {
        final GitHubCodeScanningAlertInstanceListMessage fixture =
                CodeScanningCatalogFixtures.codeScanningAlertInstanceListMessage();

        assertThat(GitHubCodeScanningAlertInstanceListMessageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningAlertInstanceMessageIsCopied() {
        final GitHubCodeScanningAlertInstanceMessage fixture =
                CodeScanningCatalogFixtures.codeScanningAlertInstanceMessage();

        assertThat(GitHubCodeScanningAlertInstanceMessageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningAlertItemsIsCopied() {
        final GitHubCodeScanningAlertItems fixture = CodeScanningCatalogFixtures.codeScanningAlertItems();

        assertThat(GitHubCodeScanningAlertItemsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningAlertLinkedIssueIsCopied() {
        final GitHubCodeScanningAlertLinkedIssue fixture = CodeScanningCatalogFixtures.codeScanningAlertLinkedIssue();

        assertThat(GitHubCodeScanningAlertLinkedIssueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningAlertLocationIsCopied() {
        final GitHubCodeScanningAlertLocation fixture = CodeScanningCatalogFixtures.codeScanningAlertLocation();

        assertThat(GitHubCodeScanningAlertLocationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningAlertRuleIsCopied() {
        final GitHubCodeScanningAlertRule fixture = CodeScanningCatalogFixtures.codeScanningAlertRule();

        assertThat(GitHubCodeScanningAlertRuleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningAlertRuleSummaryIsCopied() {
        final GitHubCodeScanningAlertRuleSummary fixture = CodeScanningCatalogFixtures.codeScanningAlertRuleSummary();

        assertThat(GitHubCodeScanningAlertRuleSummaryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningAnalysisIsCopied() {
        final GitHubCodeScanningAnalysis fixture = CodeScanningCatalogFixtures.codeScanningAnalysis();

        assertThat(GitHubCodeScanningAnalysisBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningAnalysisDeletionIsCopied() {
        final GitHubCodeScanningAnalysisDeletion fixture = CodeScanningCatalogFixtures.codeScanningAnalysisDeletion();

        assertThat(GitHubCodeScanningAnalysisDeletionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningAnalysisToolIsCopied() {
        final GitHubCodeScanningAnalysisTool fixture = CodeScanningCatalogFixtures.codeScanningAnalysisTool();

        assertThat(GitHubCodeScanningAnalysisToolBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningAutofixIsCopied() {
        final GitHubCodeScanningAutofix fixture = CodeScanningCatalogFixtures.codeScanningAutofix();

        assertThat(GitHubCodeScanningAutofixBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningAutofixCommitsIsCopied() {
        final GitHubCodeScanningAutofixCommits fixture = CodeScanningCatalogFixtures.codeScanningAutofixCommits();

        assertThat(GitHubCodeScanningAutofixCommitsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningAutofixCommitsResponseIsCopied() {
        final GitHubCodeScanningAutofixCommitsResponse fixture =
                CodeScanningCatalogFixtures.codeScanningAutofixCommitsResponse();

        assertThat(GitHubCodeScanningAutofixCommitsResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningCodeqlDatabaseIsCopied() {
        final GitHubCodeScanningCodeqlDatabase fixture = CodeScanningCatalogFixtures.codeScanningCodeqlDatabase();

        assertThat(GitHubCodeScanningCodeqlDatabaseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningDefaultSetupIsCopied() {
        final GitHubCodeScanningDefaultSetup fixture = CodeScanningCatalogFixtures.codeScanningDefaultSetup();

        assertThat(GitHubCodeScanningDefaultSetupBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningDefaultSetupUpdateIsCopied() {
        final GitHubCodeScanningDefaultSetupUpdate fixture =
                CodeScanningCatalogFixtures.codeScanningDefaultSetupUpdate();

        assertThat(GitHubCodeScanningDefaultSetupUpdateBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningDefaultSetupUpdateResponseIsCopied() {
        final GitHubCodeScanningDefaultSetupUpdateResponse fixture =
                CodeScanningCatalogFixtures.codeScanningDefaultSetupUpdateResponse();

        assertThat(GitHubCodeScanningDefaultSetupUpdateResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningOrganizationAlertItemsIsCopied() {
        final GitHubCodeScanningOrganizationAlertItems fixture =
                CodeScanningCatalogFixtures.codeScanningOrganizationAlertItems();

        assertThat(GitHubCodeScanningOrganizationAlertItemsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningSarifsReceiptIsCopied() {
        final GitHubCodeScanningSarifsReceipt fixture = CodeScanningCatalogFixtures.codeScanningSarifsReceipt();

        assertThat(GitHubCodeScanningSarifsReceiptBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningSarifsStatusIsCopied() {
        final GitHubCodeScanningSarifsStatus fixture = CodeScanningCatalogFixtures.codeScanningSarifsStatus();

        assertThat(GitHubCodeScanningSarifsStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningVariantAnalysisIsCopied() {
        final GitHubCodeScanningVariantAnalysis fixture = CodeScanningCatalogFixtures.codeScanningVariantAnalysis();

        assertThat(GitHubCodeScanningVariantAnalysisBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningVariantAnalysisRepoTaskIsCopied() {
        final GitHubCodeScanningVariantAnalysisRepoTask fixture =
                CodeScanningCatalogFixtures.codeScanningVariantAnalysisRepoTask();

        assertThat(GitHubCodeScanningVariantAnalysisRepoTaskBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningVariantAnalysisRepositoryIsCopied() {
        final GitHubCodeScanningVariantAnalysisRepository fixture =
                CodeScanningCatalogFixtures.codeScanningVariantAnalysisRepository();

        assertThat(GitHubCodeScanningVariantAnalysisRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningVariantAnalysisScannedRepositoryIsCopied() {
        final GitHubCodeScanningVariantAnalysisScannedRepository fixture =
                CodeScanningCatalogFixtures.codeScanningVariantAnalysisScannedRepository();

        assertThat(GitHubCodeScanningVariantAnalysisScannedRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningVariantAnalysisSkippedRepoGroupIsCopied() {
        final GitHubCodeScanningVariantAnalysisSkippedRepoGroup fixture =
                CodeScanningCatalogFixtures.codeScanningVariantAnalysisSkippedRepoGroup();

        assertThat(GitHubCodeScanningVariantAnalysisSkippedRepoGroupBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningVariantAnalysisSkippedRepositoriesIsCopied() {
        final GitHubCodeScanningVariantAnalysisSkippedRepositories fixture =
                CodeScanningCatalogFixtures.codeScanningVariantAnalysisSkippedRepositories();

        assertThat(GitHubCodeScanningVariantAnalysisSkippedRepositoriesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeScanningVariantAnalysisSkippedRepositoriesNotFoundReposIsCopied() {
        final GitHubCodeScanningVariantAnalysisSkippedRepositoriesNotFoundRepos fixture =
                CodeScanningCatalogFixtures.codeScanningVariantAnalysisSkippedRepositoriesNotFoundRepos();

        assertThat(GitHubCodeScanningVariantAnalysisSkippedRepositoriesNotFoundReposBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateAgenticAutofixPayloadIsCopied() {
        final GitHubCreateAgenticAutofixPayload fixture = CodeScanningCatalogFixtures.createAgenticAutofixPayload();

        assertThat(GitHubCreateAgenticAutofixPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateVariantAnalysisPayloadIsCopied() {
        final GitHubCreateVariantAnalysisPayload fixture = CodeScanningCatalogFixtures.createVariantAnalysisPayload();

        assertThat(GitHubCreateVariantAnalysisPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteAnalysisFilterIsCopied() {
        final GitHubDeleteAnalysisFilter fixture = CodeScanningCatalogFixtures.deleteAnalysisFilter();

        assertThat(GitHubDeleteAnalysisFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAlertInstancesFilterIsCopied() {
        final GitHubListAlertInstancesFilter fixture = CodeScanningCatalogFixtures.listAlertInstancesFilter();

        assertThat(GitHubListAlertInstancesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAlertsForEnterpriseFilterIsCopied() {
        final GitHubListAlertsForEnterpriseFilter fixture = CodeScanningCatalogFixtures.listAlertsForEnterpriseFilter();

        assertThat(GitHubListAlertsForEnterpriseFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAlertsForOrgFilterIsCopied() {
        final GitHubListAlertsForOrgFilter fixture = CodeScanningCatalogFixtures.listAlertsForOrgFilter();

        assertThat(GitHubListAlertsForOrgFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAlertsForRepoFilterIsCopied() {
        final GitHubListAlertsForRepoFilter fixture = CodeScanningCatalogFixtures.listAlertsForRepoFilter();

        assertThat(GitHubListAlertsForRepoFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListDismissalRequestsForRepoFilterIsCopied() {
        final GitHubListDismissalRequestsForRepoFilter fixture =
                CodeScanningCatalogFixtures.listDismissalRequestsForRepoFilter();

        assertThat(GitHubListDismissalRequestsForRepoFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListOrgDismissalRequestsFilterIsCopied() {
        final GitHubListOrgDismissalRequestsFilter fixture =
                CodeScanningCatalogFixtures.listOrgDismissalRequestsFilter();

        assertThat(GitHubListOrgDismissalRequestsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRecentAnalysesFilterIsCopied() {
        final GitHubListRecentAnalysesFilter fixture = CodeScanningCatalogFixtures.listRecentAnalysesFilter();

        assertThat(GitHubListRecentAnalysesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestsOnAlertsIsCopied() {
        final GitHubPullRequestsOnAlerts fixture = CodeScanningCatalogFixtures.pullRequestsOnAlerts();

        assertThat(GitHubPullRequestsOnAlertsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReviewDismissalRequestPayloadIsCopied() {
        final GitHubReviewDismissalRequestPayload fixture = CodeScanningCatalogFixtures.reviewDismissalRequestPayload();

        assertThat(GitHubReviewDismissalRequestPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateAlertPayloadIsCopied() {
        final GitHubUpdateAlertPayload fixture = CodeScanningCatalogFixtures.updateAlertPayload();

        assertThat(GitHubUpdateAlertPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUploadSarifPayloadIsCopied() {
        final GitHubUploadSarifPayload fixture = CodeScanningCatalogFixtures.uploadSarifPayload();

        assertThat(GitHubUploadSarifPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
