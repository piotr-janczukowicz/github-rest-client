package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SecretScanningCatalogFixturesTest {

    @Test
    void bulkCreateEnterpriseCustomPatternsPayload_shouldEqualItsBuilderCopy() {
        final GitHubBulkCreateEnterpriseCustomPatternsPayload fixture =
                SecretScanningCatalogFixtures.bulkCreateEnterpriseCustomPatternsPayload();

        assertThat(GitHubBulkCreateEnterpriseCustomPatternsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void bulkCreateEnterpriseCustomPatternsResult_shouldEqualItsBuilderCopy() {
        final GitHubBulkCreateEnterpriseCustomPatternsResult fixture =
                SecretScanningCatalogFixtures.bulkCreateEnterpriseCustomPatternsResult();

        assertThat(GitHubBulkCreateEnterpriseCustomPatternsResultBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void bulkCreateSecretScanningCustomPatternsPayload_shouldEqualItsBuilderCopy() {
        final GitHubBulkCreateSecretScanningCustomPatternsPayload fixture =
                SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsPayload();

        assertThat(GitHubBulkCreateSecretScanningCustomPatternsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void bulkCreateSecretScanningCustomPatternsResult_shouldEqualItsBuilderCopy() {
        final GitHubBulkCreateSecretScanningCustomPatternsResult fixture =
                SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsResult();

        assertThat(GitHubBulkCreateSecretScanningCustomPatternsResultBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void bulkDeleteEnterpriseCustomPatternsPayload_shouldEqualItsBuilderCopy() {
        final GitHubBulkDeleteEnterpriseCustomPatternsPayload fixture =
                SecretScanningCatalogFixtures.bulkDeleteEnterpriseCustomPatternsPayload();

        assertThat(GitHubBulkDeleteEnterpriseCustomPatternsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void bulkDeleteSecretScanningCustomPatternsPayload_shouldEqualItsBuilderCopy() {
        final GitHubBulkDeleteSecretScanningCustomPatternsPayload fixture =
                SecretScanningCatalogFixtures.bulkDeleteSecretScanningCustomPatternsPayload();

        assertThat(GitHubBulkDeleteSecretScanningCustomPatternsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createPushProtectionBypassPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreatePushProtectionBypassPayload fixture =
                SecretScanningCatalogFixtures.createPushProtectionBypassPayload();

        assertThat(GitHubCreatePushProtectionBypassPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getSecretScanningAlertFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetSecretScanningAlertFilter fixture = SecretScanningCatalogFixtures.getSecretScanningAlertFilter();

        assertThat(GitHubGetSecretScanningAlertFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listAlertsForEnterpriseFilter_shouldEqualItsBuilderCopy() {
        final GitHubListAlertsForEnterpriseFilter fixture =
                SecretScanningCatalogFixtures.listAlertsForEnterpriseFilter();

        assertThat(GitHubListAlertsForEnterpriseFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listEnterpriseBypassRequestsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListEnterpriseBypassRequestsFilter fixture =
                SecretScanningCatalogFixtures.listEnterpriseBypassRequestsFilter();

        assertThat(GitHubListEnterpriseBypassRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listEnterpriseCustomPatternsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListEnterpriseCustomPatternsFilter fixture =
                SecretScanningCatalogFixtures.listEnterpriseCustomPatternsFilter();

        assertThat(GitHubListEnterpriseCustomPatternsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listEnterpriseDismissalRequestsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListEnterpriseDismissalRequestsFilter fixture =
                SecretScanningCatalogFixtures.listEnterpriseDismissalRequestsFilter();

        assertThat(GitHubListEnterpriseDismissalRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listOrgBypassRequestsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListOrgBypassRequestsFilter fixture = SecretScanningCatalogFixtures.listOrgBypassRequestsFilter();

        assertThat(GitHubListOrgBypassRequestsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listOrgDismissalRequestsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListOrgDismissalRequestsFilter fixture =
                SecretScanningCatalogFixtures.listOrgDismissalRequestsFilter();

        assertThat(GitHubListOrgDismissalRequestsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listPublicMonitoringAlertsForEnterpriseFilter_shouldEqualItsBuilderCopy() {
        final GitHubListPublicMonitoringAlertsForEnterpriseFilter fixture =
                SecretScanningCatalogFixtures.listPublicMonitoringAlertsForEnterpriseFilter();

        assertThat(GitHubListPublicMonitoringAlertsForEnterpriseFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listRepoBypassRequestsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListRepoBypassRequestsFilter fixture = SecretScanningCatalogFixtures.listRepoBypassRequestsFilter();

        assertThat(GitHubListRepoBypassRequestsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listRepoDismissalRequestsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListRepoDismissalRequestsFilter fixture =
                SecretScanningCatalogFixtures.listRepoDismissalRequestsFilter();

        assertThat(GitHubListRepoDismissalRequestsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listSecretScanningAlertsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListSecretScanningAlertsFilter fixture =
                SecretScanningCatalogFixtures.listSecretScanningAlertsFilter();

        assertThat(GitHubListSecretScanningAlertsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listSecretScanningCustomPatternsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListSecretScanningCustomPatternsFilter fixture =
                SecretScanningCatalogFixtures.listSecretScanningCustomPatternsFilter();

        assertThat(GitHubListSecretScanningCustomPatternsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationSecretScanningAlert_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationSecretScanningAlert fixture =
                SecretScanningCatalogFixtures.organizationSecretScanningAlert();

        assertThat(GitHubOrganizationSecretScanningAlertBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void publicMonitoringAlert_shouldEqualItsBuilderCopy() {
        final GitHubPublicMonitoringAlert fixture = SecretScanningCatalogFixtures.publicMonitoringAlert();

        assertThat(GitHubPublicMonitoringAlertBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void publicMonitoringAlertAttribution_shouldEqualItsBuilderCopy() {
        final GitHubPublicMonitoringAlertAttribution fixture =
                SecretScanningCatalogFixtures.publicMonitoringAlertAttribution();

        assertThat(GitHubPublicMonitoringAlertAttributionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void publicMonitoringAlertLocation_shouldEqualItsBuilderCopy() {
        final GitHubPublicMonitoringAlertLocation fixture =
                SecretScanningCatalogFixtures.publicMonitoringAlertLocation();

        assertThat(GitHubPublicMonitoringAlertLocationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void reviewBypassRequestPayload_shouldEqualItsBuilderCopy() {
        final GitHubReviewBypassRequestPayload fixture = SecretScanningCatalogFixtures.reviewBypassRequestPayload();

        assertThat(GitHubReviewBypassRequestPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void reviewBypassRequestResult_shouldEqualItsBuilderCopy() {
        final GitHubReviewBypassRequestResult fixture = SecretScanningCatalogFixtures.reviewBypassRequestResult();

        assertThat(GitHubReviewBypassRequestResultBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void reviewDismissalRequestPayload_shouldEqualItsBuilderCopy() {
        final GitHubReviewDismissalRequestPayload fixture =
                SecretScanningCatalogFixtures.reviewDismissalRequestPayload();

        assertThat(GitHubReviewDismissalRequestPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void reviewDismissalRequestResult_shouldEqualItsBuilderCopy() {
        final GitHubReviewDismissalRequestResult fixture = SecretScanningCatalogFixtures.reviewDismissalRequestResult();

        assertThat(GitHubReviewDismissalRequestResultBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningAlert_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningAlert fixture = SecretScanningCatalogFixtures.secretScanningAlert();

        assertThat(GitHubSecretScanningAlertBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void secretScanningAlertMetadata_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningAlertMetadata fixture = SecretScanningCatalogFixtures.secretScanningAlertMetadata();

        assertThat(GitHubSecretScanningAlertMetadataBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningAlertWithMetadata_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningAlertWithMetadata fixture =
                SecretScanningCatalogFixtures.secretScanningAlertWithMetadata();

        assertThat(GitHubSecretScanningAlertWithMetadataBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningBypassRequest_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningBypassRequest fixture = SecretScanningCatalogFixtures.secretScanningBypassRequest();

        assertThat(GitHubSecretScanningBypassRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningBypassRequestData_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningBypassRequestData fixture =
                SecretScanningCatalogFixtures.secretScanningBypassRequestData();

        assertThat(GitHubSecretScanningBypassRequestDataBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningBypassRequestOrganization_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningBypassRequestOrganization fixture =
                SecretScanningCatalogFixtures.secretScanningBypassRequestOrganization();

        assertThat(GitHubSecretScanningBypassRequestOrganizationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningBypassRequestRepository_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningBypassRequestRepository fixture =
                SecretScanningCatalogFixtures.secretScanningBypassRequestRepository();

        assertThat(GitHubSecretScanningBypassRequestRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningBypassRequestRequester_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningBypassRequestRequester fixture =
                SecretScanningCatalogFixtures.secretScanningBypassRequestRequester();

        assertThat(GitHubSecretScanningBypassRequestRequesterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningCustomPattern_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningCustomPattern fixture = SecretScanningCatalogFixtures.secretScanningCustomPattern();

        assertThat(GitHubSecretScanningCustomPatternBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningCustomPatternBackfillScan_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningCustomPatternBackfillScan fixture =
                SecretScanningCatalogFixtures.secretScanningCustomPatternBackfillScan();

        assertThat(GitHubSecretScanningCustomPatternBackfillScanBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningCustomPatternSetting_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningCustomPatternSetting fixture =
                SecretScanningCatalogFixtures.secretScanningCustomPatternSetting();

        assertThat(GitHubSecretScanningCustomPatternSettingBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningCustomPatternToCreate_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningCustomPatternToCreate fixture =
                SecretScanningCatalogFixtures.secretScanningCustomPatternToCreate();

        assertThat(GitHubSecretScanningCustomPatternToCreateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningCustomPatternToDelete_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningCustomPatternToDelete fixture =
                SecretScanningCatalogFixtures.secretScanningCustomPatternToDelete();

        assertThat(GitHubSecretScanningCustomPatternToDeleteBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningCustomPatternValidationError_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningCustomPatternValidationError fixture =
                SecretScanningCatalogFixtures.secretScanningCustomPatternValidationError();

        assertThat(GitHubSecretScanningCustomPatternValidationErrorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningCustomPatternWithDryRun_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningCustomPatternWithDryRun fixture =
                SecretScanningCatalogFixtures.secretScanningCustomPatternWithDryRun();

        assertThat(GitHubSecretScanningCustomPatternWithDryRunBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningDismissalRequest_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningDismissalRequest fixture =
                SecretScanningCatalogFixtures.secretScanningDismissalRequest();

        assertThat(GitHubSecretScanningDismissalRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningDismissalRequestData_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningDismissalRequestData fixture =
                SecretScanningCatalogFixtures.secretScanningDismissalRequestData();

        assertThat(GitHubSecretScanningDismissalRequestDataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningDismissalRequestOrganization_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningDismissalRequestOrganization fixture =
                SecretScanningCatalogFixtures.secretScanningDismissalRequestOrganization();

        assertThat(GitHubSecretScanningDismissalRequestOrganizationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningDismissalRequestRepository_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningDismissalRequestRepository fixture =
                SecretScanningCatalogFixtures.secretScanningDismissalRequestRepository();

        assertThat(GitHubSecretScanningDismissalRequestRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningDismissalRequestRequester_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningDismissalRequestRequester fixture =
                SecretScanningCatalogFixtures.secretScanningDismissalRequestRequester();

        assertThat(GitHubSecretScanningDismissalRequestRequesterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningLocation_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningLocation fixture = SecretScanningCatalogFixtures.secretScanningLocation();

        assertThat(GitHubSecretScanningLocationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void secretScanningLocationActionsLog_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningLocationActionsLog fixture =
                SecretScanningCatalogFixtures.secretScanningLocationActionsLog();

        assertThat(GitHubSecretScanningLocationActionsLogBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningLocationCommit_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningLocationCommit fixture = SecretScanningCatalogFixtures.secretScanningLocationCommit();

        assertThat(GitHubSecretScanningLocationCommitBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningLocationDiscussionBody_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningLocationDiscussionBody fixture =
                SecretScanningCatalogFixtures.secretScanningLocationDiscussionBody();

        assertThat(GitHubSecretScanningLocationDiscussionBodyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningLocationDiscussionComment_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningLocationDiscussionComment fixture =
                SecretScanningCatalogFixtures.secretScanningLocationDiscussionComment();

        assertThat(GitHubSecretScanningLocationDiscussionCommentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningLocationDiscussionTitle_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningLocationDiscussionTitle fixture =
                SecretScanningCatalogFixtures.secretScanningLocationDiscussionTitle();

        assertThat(GitHubSecretScanningLocationDiscussionTitleBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningLocationIssueBody_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningLocationIssueBody fixture =
                SecretScanningCatalogFixtures.secretScanningLocationIssueBody();

        assertThat(GitHubSecretScanningLocationIssueBodyBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningLocationIssueComment_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningLocationIssueComment fixture =
                SecretScanningCatalogFixtures.secretScanningLocationIssueComment();

        assertThat(GitHubSecretScanningLocationIssueCommentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningLocationIssueTitle_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningLocationIssueTitle fixture =
                SecretScanningCatalogFixtures.secretScanningLocationIssueTitle();

        assertThat(GitHubSecretScanningLocationIssueTitleBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningLocationPullRequestBody_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningLocationPullRequestBody fixture =
                SecretScanningCatalogFixtures.secretScanningLocationPullRequestBody();

        assertThat(GitHubSecretScanningLocationPullRequestBodyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningLocationPullRequestComment_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningLocationPullRequestComment fixture =
                SecretScanningCatalogFixtures.secretScanningLocationPullRequestComment();

        assertThat(GitHubSecretScanningLocationPullRequestCommentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningLocationPullRequestReview_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningLocationPullRequestReview fixture =
                SecretScanningCatalogFixtures.secretScanningLocationPullRequestReview();

        assertThat(GitHubSecretScanningLocationPullRequestReviewBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningLocationPullRequestReviewComment_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningLocationPullRequestReviewComment fixture =
                SecretScanningCatalogFixtures.secretScanningLocationPullRequestReviewComment();

        assertThat(GitHubSecretScanningLocationPullRequestReviewCommentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningLocationPullRequestTitle_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningLocationPullRequestTitle fixture =
                SecretScanningCatalogFixtures.secretScanningLocationPullRequestTitle();

        assertThat(GitHubSecretScanningLocationPullRequestTitleBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningLocationWikiCommit_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningLocationWikiCommit fixture =
                SecretScanningCatalogFixtures.secretScanningLocationWikiCommit();

        assertThat(GitHubSecretScanningLocationWikiCommitBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningPatternConfiguration_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningPatternConfiguration fixture =
                SecretScanningCatalogFixtures.secretScanningPatternConfiguration();

        assertThat(GitHubSecretScanningPatternConfigurationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningPatternOverride_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningPatternOverride fixture =
                SecretScanningCatalogFixtures.secretScanningPatternOverride();

        assertThat(GitHubSecretScanningPatternOverrideBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningProviderPatternSetting_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningProviderPatternSetting fixture =
                SecretScanningCatalogFixtures.secretScanningProviderPatternSetting();

        assertThat(GitHubSecretScanningProviderPatternSettingBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningPushProtectionBypass_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningPushProtectionBypass fixture =
                SecretScanningCatalogFixtures.secretScanningPushProtectionBypass();

        assertThat(GitHubSecretScanningPushProtectionBypassBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningScan_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningScan fixture = SecretScanningCatalogFixtures.secretScanningScan();

        assertThat(GitHubSecretScanningScanBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void secretScanningScanHistory_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningScanHistory fixture = SecretScanningCatalogFixtures.secretScanningScanHistory();

        assertThat(GitHubSecretScanningScanHistoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterprisePatternConfigsCustomPatternSetting_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterprisePatternConfigsCustomPatternSetting fixture =
                SecretScanningCatalogFixtures.updateEnterprisePatternConfigsCustomPatternSetting();

        assertThat(GitHubUpdateEnterprisePatternConfigsCustomPatternSettingBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterprisePatternConfigsPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterprisePatternConfigsPayload fixture =
                SecretScanningCatalogFixtures.updateEnterprisePatternConfigsPayload();

        assertThat(GitHubUpdateEnterprisePatternConfigsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterprisePatternConfigsProviderPatternSetting_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterprisePatternConfigsProviderPatternSetting fixture =
                SecretScanningCatalogFixtures.updateEnterprisePatternConfigsProviderPatternSetting();

        assertThat(GitHubUpdateEnterprisePatternConfigsProviderPatternSettingBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterprisePatternConfigsResult_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterprisePatternConfigsResult fixture =
                SecretScanningCatalogFixtures.updateEnterprisePatternConfigsResult();

        assertThat(GitHubUpdateEnterprisePatternConfigsResultBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updatePublicMonitoringAlertForEnterprisePayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdatePublicMonitoringAlertForEnterprisePayload fixture =
                SecretScanningCatalogFixtures.updatePublicMonitoringAlertForEnterprisePayload();

        assertThat(GitHubUpdatePublicMonitoringAlertForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateSecretScanningAlertPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateSecretScanningAlertPayload fixture =
                SecretScanningCatalogFixtures.updateSecretScanningAlertPayload();

        assertThat(GitHubUpdateSecretScanningAlertPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateSecretScanningCustomPatternPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateSecretScanningCustomPatternPayload fixture =
                SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload();

        assertThat(GitHubUpdateSecretScanningCustomPatternPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateSecretScanningPatternConfigsPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateSecretScanningPatternConfigsPayload fixture =
                SecretScanningCatalogFixtures.updateSecretScanningPatternConfigsPayload();

        assertThat(GitHubUpdateSecretScanningPatternConfigsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateSecretScanningPatternConfigsResult_shouldEqualItsBuilderCopy() {
        final GitHubUpdateSecretScanningPatternConfigsResult fixture =
                SecretScanningCatalogFixtures.updateSecretScanningPatternConfigsResult();

        assertThat(GitHubUpdateSecretScanningPatternConfigsResultBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
