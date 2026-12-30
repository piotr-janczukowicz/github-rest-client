package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SecretScanningCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenBulkCreateEnterpriseCustomPatternsPayloadIsCopied() {
        final GitHubBulkCreateEnterpriseCustomPatternsPayload fixture =
                SecretScanningCatalogFixtures.bulkCreateEnterpriseCustomPatternsPayload();

        assertThat(GitHubBulkCreateEnterpriseCustomPatternsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkCreateEnterpriseCustomPatternsResultIsCopied() {
        final GitHubBulkCreateEnterpriseCustomPatternsResult fixture =
                SecretScanningCatalogFixtures.bulkCreateEnterpriseCustomPatternsResult();

        assertThat(GitHubBulkCreateEnterpriseCustomPatternsResultBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkCreateSecretScanningCustomPatternsPayloadIsCopied() {
        final GitHubBulkCreateSecretScanningCustomPatternsPayload fixture =
                SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsPayload();

        assertThat(GitHubBulkCreateSecretScanningCustomPatternsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkCreateSecretScanningCustomPatternsResultIsCopied() {
        final GitHubBulkCreateSecretScanningCustomPatternsResult fixture =
                SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsResult();

        assertThat(GitHubBulkCreateSecretScanningCustomPatternsResultBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkDeleteEnterpriseCustomPatternsPayloadIsCopied() {
        final GitHubBulkDeleteEnterpriseCustomPatternsPayload fixture =
                SecretScanningCatalogFixtures.bulkDeleteEnterpriseCustomPatternsPayload();

        assertThat(GitHubBulkDeleteEnterpriseCustomPatternsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkDeleteSecretScanningCustomPatternsPayloadIsCopied() {
        final GitHubBulkDeleteSecretScanningCustomPatternsPayload fixture =
                SecretScanningCatalogFixtures.bulkDeleteSecretScanningCustomPatternsPayload();

        assertThat(GitHubBulkDeleteSecretScanningCustomPatternsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkDryRunEnterpriseCustomPatternsPayloadIsCopied() {
        final GitHubBulkDryRunEnterpriseCustomPatternsPayload fixture =
                SecretScanningCatalogFixtures.bulkDryRunEnterpriseCustomPatternsPayload();

        assertThat(GitHubBulkDryRunEnterpriseCustomPatternsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkDryRunEnterpriseCustomPatternsResponseIsCopied() {
        final GitHubBulkDryRunEnterpriseCustomPatternsResponse fixture =
                SecretScanningCatalogFixtures.bulkDryRunEnterpriseCustomPatternsResponse();

        assertThat(GitHubBulkDryRunEnterpriseCustomPatternsResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkDryRunOrgCustomPatternsPayloadIsCopied() {
        final GitHubBulkDryRunOrgCustomPatternsPayload fixture =
                SecretScanningCatalogFixtures.bulkDryRunOrgCustomPatternsPayload();

        assertThat(GitHubBulkDryRunOrgCustomPatternsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkDryRunOrgCustomPatternsResponseIsCopied() {
        final GitHubBulkDryRunOrgCustomPatternsResponse fixture =
                SecretScanningCatalogFixtures.bulkDryRunOrgCustomPatternsResponse();

        assertThat(GitHubBulkDryRunOrgCustomPatternsResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkDryRunRepoCustomPatternsPayloadIsCopied() {
        final GitHubBulkDryRunRepoCustomPatternsPayload fixture =
                SecretScanningCatalogFixtures.bulkDryRunRepoCustomPatternsPayload();

        assertThat(GitHubBulkDryRunRepoCustomPatternsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkDryRunRepoCustomPatternsResponseIsCopied() {
        final GitHubBulkDryRunRepoCustomPatternsResponse fixture =
                SecretScanningCatalogFixtures.bulkDryRunRepoCustomPatternsResponse();

        assertThat(GitHubBulkDryRunRepoCustomPatternsResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCancelBulkDryRunEnterpriseCustomPatternsResponseIsCopied() {
        final GitHubCancelBulkDryRunEnterpriseCustomPatternsResponse fixture =
                SecretScanningCatalogFixtures.cancelBulkDryRunEnterpriseCustomPatternsResponse();

        assertThat(GitHubCancelBulkDryRunEnterpriseCustomPatternsResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCancelBulkDryRunOrgCustomPatternsResponseIsCopied() {
        final GitHubCancelBulkDryRunOrgCustomPatternsResponse fixture =
                SecretScanningCatalogFixtures.cancelBulkDryRunOrgCustomPatternsResponse();

        assertThat(GitHubCancelBulkDryRunOrgCustomPatternsResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCancelBulkDryRunRepoCustomPatternsResponseIsCopied() {
        final GitHubCancelBulkDryRunRepoCustomPatternsResponse fixture =
                SecretScanningCatalogFixtures.cancelBulkDryRunRepoCustomPatternsResponse();

        assertThat(GitHubCancelBulkDryRunRepoCustomPatternsResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreatePushProtectionBypassPayloadIsCopied() {
        final GitHubCreatePushProtectionBypassPayload fixture =
                SecretScanningCatalogFixtures.createPushProtectionBypassPayload();

        assertThat(GitHubCreatePushProtectionBypassPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetSecretScanningAlertFilterIsCopied() {
        final GitHubGetSecretScanningAlertFilter fixture = SecretScanningCatalogFixtures.getSecretScanningAlertFilter();

        assertThat(GitHubGetSecretScanningAlertFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAlertsForEnterpriseFilterIsCopied() {
        final GitHubListAlertsForEnterpriseFilter fixture =
                SecretScanningCatalogFixtures.listAlertsForEnterpriseFilter();

        assertThat(GitHubListAlertsForEnterpriseFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListEnterpriseBypassRequestsFilterIsCopied() {
        final GitHubListEnterpriseBypassRequestsFilter fixture =
                SecretScanningCatalogFixtures.listEnterpriseBypassRequestsFilter();

        assertThat(GitHubListEnterpriseBypassRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListEnterpriseCustomPatternsFilterIsCopied() {
        final GitHubListEnterpriseCustomPatternsFilter fixture =
                SecretScanningCatalogFixtures.listEnterpriseCustomPatternsFilter();

        assertThat(GitHubListEnterpriseCustomPatternsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListEnterpriseDismissalRequestsFilterIsCopied() {
        final GitHubListEnterpriseDismissalRequestsFilter fixture =
                SecretScanningCatalogFixtures.listEnterpriseDismissalRequestsFilter();

        assertThat(GitHubListEnterpriseDismissalRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListOrgBypassRequestsFilterIsCopied() {
        final GitHubListOrgBypassRequestsFilter fixture = SecretScanningCatalogFixtures.listOrgBypassRequestsFilter();

        assertThat(GitHubListOrgBypassRequestsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListOrgDismissalRequestsFilterIsCopied() {
        final GitHubListOrgDismissalRequestsFilter fixture =
                SecretScanningCatalogFixtures.listOrgDismissalRequestsFilter();

        assertThat(GitHubListOrgDismissalRequestsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListPublicMonitoringAlertsForEnterpriseFilterIsCopied() {
        final GitHubListPublicMonitoringAlertsForEnterpriseFilter fixture =
                SecretScanningCatalogFixtures.listPublicMonitoringAlertsForEnterpriseFilter();

        assertThat(GitHubListPublicMonitoringAlertsForEnterpriseFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepoBypassRequestsFilterIsCopied() {
        final GitHubListRepoBypassRequestsFilter fixture = SecretScanningCatalogFixtures.listRepoBypassRequestsFilter();

        assertThat(GitHubListRepoBypassRequestsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepoDismissalRequestsFilterIsCopied() {
        final GitHubListRepoDismissalRequestsFilter fixture =
                SecretScanningCatalogFixtures.listRepoDismissalRequestsFilter();

        assertThat(GitHubListRepoDismissalRequestsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListSecretScanningAlertsFilterIsCopied() {
        final GitHubListSecretScanningAlertsFilter fixture =
                SecretScanningCatalogFixtures.listSecretScanningAlertsFilter();

        assertThat(GitHubListSecretScanningAlertsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListSecretScanningCustomPatternsFilterIsCopied() {
        final GitHubListSecretScanningCustomPatternsFilter fixture =
                SecretScanningCatalogFixtures.listSecretScanningCustomPatternsFilter();

        assertThat(GitHubListSecretScanningCustomPatternsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationSecretScanningAlertIsCopied() {
        final GitHubOrganizationSecretScanningAlert fixture =
                SecretScanningCatalogFixtures.organizationSecretScanningAlert();

        assertThat(GitHubOrganizationSecretScanningAlertBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPublicMonitoringAlertIsCopied() {
        final GitHubPublicMonitoringAlert fixture = SecretScanningCatalogFixtures.publicMonitoringAlert();

        assertThat(GitHubPublicMonitoringAlertBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPublicMonitoringAlertAttributionIsCopied() {
        final GitHubPublicMonitoringAlertAttribution fixture =
                SecretScanningCatalogFixtures.publicMonitoringAlertAttribution();

        assertThat(GitHubPublicMonitoringAlertAttributionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPublicMonitoringAlertLocationIsCopied() {
        final GitHubPublicMonitoringAlertLocation fixture =
                SecretScanningCatalogFixtures.publicMonitoringAlertLocation();

        assertThat(GitHubPublicMonitoringAlertLocationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReviewBypassRequestPayloadIsCopied() {
        final GitHubReviewBypassRequestPayload fixture = SecretScanningCatalogFixtures.reviewBypassRequestPayload();

        assertThat(GitHubReviewBypassRequestPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReviewBypassRequestResultIsCopied() {
        final GitHubReviewBypassRequestResult fixture = SecretScanningCatalogFixtures.reviewBypassRequestResult();

        assertThat(GitHubReviewBypassRequestResultBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReviewDismissalRequestPayloadIsCopied() {
        final GitHubReviewDismissalRequestPayload fixture =
                SecretScanningCatalogFixtures.reviewDismissalRequestPayload();

        assertThat(GitHubReviewDismissalRequestPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReviewDismissalRequestResultIsCopied() {
        final GitHubReviewDismissalRequestResult fixture = SecretScanningCatalogFixtures.reviewDismissalRequestResult();

        assertThat(GitHubReviewDismissalRequestResultBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningAlertIsCopied() {
        final GitHubSecretScanningAlert fixture = SecretScanningCatalogFixtures.secretScanningAlert();

        assertThat(GitHubSecretScanningAlertBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningAlertMetadataIsCopied() {
        final GitHubSecretScanningAlertMetadata fixture = SecretScanningCatalogFixtures.secretScanningAlertMetadata();

        assertThat(GitHubSecretScanningAlertMetadataBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningAlertWithMetadataIsCopied() {
        final GitHubSecretScanningAlertWithMetadata fixture =
                SecretScanningCatalogFixtures.secretScanningAlertWithMetadata();

        assertThat(GitHubSecretScanningAlertWithMetadataBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningBypassRequestIsCopied() {
        final GitHubSecretScanningBypassRequest fixture = SecretScanningCatalogFixtures.secretScanningBypassRequest();

        assertThat(GitHubSecretScanningBypassRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningBypassRequestDataIsCopied() {
        final GitHubSecretScanningBypassRequestData fixture =
                SecretScanningCatalogFixtures.secretScanningBypassRequestData();

        assertThat(GitHubSecretScanningBypassRequestDataBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningBypassRequestDataLocationIsCopied() {
        final GitHubSecretScanningBypassRequestDataLocation fixture =
                SecretScanningCatalogFixtures.secretScanningBypassRequestDataLocation();

        assertThat(GitHubSecretScanningBypassRequestDataLocationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningBypassRequestOrganizationIsCopied() {
        final GitHubSecretScanningBypassRequestOrganization fixture =
                SecretScanningCatalogFixtures.secretScanningBypassRequestOrganization();

        assertThat(GitHubSecretScanningBypassRequestOrganizationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningBypassRequestRepositoryIsCopied() {
        final GitHubSecretScanningBypassRequestRepository fixture =
                SecretScanningCatalogFixtures.secretScanningBypassRequestRepository();

        assertThat(GitHubSecretScanningBypassRequestRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningBypassRequestRequesterIsCopied() {
        final GitHubSecretScanningBypassRequestRequester fixture =
                SecretScanningCatalogFixtures.secretScanningBypassRequestRequester();

        assertThat(GitHubSecretScanningBypassRequestRequesterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningCustomPatternIsCopied() {
        final GitHubSecretScanningCustomPattern fixture = SecretScanningCatalogFixtures.secretScanningCustomPattern();

        assertThat(GitHubSecretScanningCustomPatternBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningCustomPatternBackfillScanIsCopied() {
        final GitHubSecretScanningCustomPatternBackfillScan fixture =
                SecretScanningCatalogFixtures.secretScanningCustomPatternBackfillScan();

        assertThat(GitHubSecretScanningCustomPatternBackfillScanBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningCustomPatternBulkDryRunStatusIsCopied() {
        final GitHubSecretScanningCustomPatternBulkDryRunStatus fixture =
                SecretScanningCatalogFixtures.secretScanningCustomPatternBulkDryRunStatus();

        assertThat(GitHubSecretScanningCustomPatternBulkDryRunStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningCustomPatternDryRunResultIsCopied() {
        final GitHubSecretScanningCustomPatternDryRunResult fixture =
                SecretScanningCatalogFixtures.secretScanningCustomPatternDryRunResult();

        assertThat(GitHubSecretScanningCustomPatternDryRunResultBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningCustomPatternSettingIsCopied() {
        final GitHubSecretScanningCustomPatternSetting fixture =
                SecretScanningCatalogFixtures.secretScanningCustomPatternSetting();

        assertThat(GitHubSecretScanningCustomPatternSettingBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningCustomPatternToCreateIsCopied() {
        final GitHubSecretScanningCustomPatternToCreate fixture =
                SecretScanningCatalogFixtures.secretScanningCustomPatternToCreate();

        assertThat(GitHubSecretScanningCustomPatternToCreateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningCustomPatternToDeleteIsCopied() {
        final GitHubSecretScanningCustomPatternToDelete fixture =
                SecretScanningCatalogFixtures.secretScanningCustomPatternToDelete();

        assertThat(GitHubSecretScanningCustomPatternToDeleteBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningCustomPatternToDryRunIsCopied() {
        final GitHubSecretScanningCustomPatternToDryRun fixture =
                SecretScanningCatalogFixtures.secretScanningCustomPatternToDryRun();

        assertThat(GitHubSecretScanningCustomPatternToDryRunBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningCustomPatternValidationErrorIsCopied() {
        final GitHubSecretScanningCustomPatternValidationError fixture =
                SecretScanningCatalogFixtures.secretScanningCustomPatternValidationError();

        assertThat(GitHubSecretScanningCustomPatternValidationErrorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningCustomPatternWithDryRunIsCopied() {
        final GitHubSecretScanningCustomPatternWithDryRun fixture =
                SecretScanningCatalogFixtures.secretScanningCustomPatternWithDryRun();

        assertThat(GitHubSecretScanningCustomPatternWithDryRunBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningCustomPatternWithDryRunDryRunIsCopied() {
        final GitHubSecretScanningCustomPatternWithDryRunDryRun fixture =
                SecretScanningCatalogFixtures.secretScanningCustomPatternWithDryRunDryRun();

        assertThat(GitHubSecretScanningCustomPatternWithDryRunDryRunBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningDismissalRequestIsCopied() {
        final GitHubSecretScanningDismissalRequest fixture =
                SecretScanningCatalogFixtures.secretScanningDismissalRequest();

        assertThat(GitHubSecretScanningDismissalRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningDismissalRequestDataIsCopied() {
        final GitHubSecretScanningDismissalRequestData fixture =
                SecretScanningCatalogFixtures.secretScanningDismissalRequestData();

        assertThat(GitHubSecretScanningDismissalRequestDataBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningDismissalRequestOrganizationIsCopied() {
        final GitHubSecretScanningDismissalRequestOrganization fixture =
                SecretScanningCatalogFixtures.secretScanningDismissalRequestOrganization();

        assertThat(GitHubSecretScanningDismissalRequestOrganizationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningDismissalRequestRepositoryIsCopied() {
        final GitHubSecretScanningDismissalRequestRepository fixture =
                SecretScanningCatalogFixtures.secretScanningDismissalRequestRepository();

        assertThat(GitHubSecretScanningDismissalRequestRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningDismissalRequestRequesterIsCopied() {
        final GitHubSecretScanningDismissalRequestRequester fixture =
                SecretScanningCatalogFixtures.secretScanningDismissalRequestRequester();

        assertThat(GitHubSecretScanningDismissalRequestRequesterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningLocationIsCopied() {
        final GitHubSecretScanningLocation fixture = SecretScanningCatalogFixtures.secretScanningLocation();

        assertThat(GitHubSecretScanningLocationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningLocationActionsLogIsCopied() {
        final GitHubSecretScanningLocationActionsLog fixture =
                SecretScanningCatalogFixtures.secretScanningLocationActionsLog();

        assertThat(GitHubSecretScanningLocationActionsLogBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningLocationCommitIsCopied() {
        final GitHubSecretScanningLocationCommit fixture = SecretScanningCatalogFixtures.secretScanningLocationCommit();

        assertThat(GitHubSecretScanningLocationCommitBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningLocationDiscussionBodyIsCopied() {
        final GitHubSecretScanningLocationDiscussionBody fixture =
                SecretScanningCatalogFixtures.secretScanningLocationDiscussionBody();

        assertThat(GitHubSecretScanningLocationDiscussionBodyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningLocationDiscussionCommentIsCopied() {
        final GitHubSecretScanningLocationDiscussionComment fixture =
                SecretScanningCatalogFixtures.secretScanningLocationDiscussionComment();

        assertThat(GitHubSecretScanningLocationDiscussionCommentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningLocationDiscussionTitleIsCopied() {
        final GitHubSecretScanningLocationDiscussionTitle fixture =
                SecretScanningCatalogFixtures.secretScanningLocationDiscussionTitle();

        assertThat(GitHubSecretScanningLocationDiscussionTitleBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningLocationIssueBodyIsCopied() {
        final GitHubSecretScanningLocationIssueBody fixture =
                SecretScanningCatalogFixtures.secretScanningLocationIssueBody();

        assertThat(GitHubSecretScanningLocationIssueBodyBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningLocationIssueCommentIsCopied() {
        final GitHubSecretScanningLocationIssueComment fixture =
                SecretScanningCatalogFixtures.secretScanningLocationIssueComment();

        assertThat(GitHubSecretScanningLocationIssueCommentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningLocationIssueTitleIsCopied() {
        final GitHubSecretScanningLocationIssueTitle fixture =
                SecretScanningCatalogFixtures.secretScanningLocationIssueTitle();

        assertThat(GitHubSecretScanningLocationIssueTitleBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningLocationPullRequestBodyIsCopied() {
        final GitHubSecretScanningLocationPullRequestBody fixture =
                SecretScanningCatalogFixtures.secretScanningLocationPullRequestBody();

        assertThat(GitHubSecretScanningLocationPullRequestBodyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningLocationPullRequestCommentIsCopied() {
        final GitHubSecretScanningLocationPullRequestComment fixture =
                SecretScanningCatalogFixtures.secretScanningLocationPullRequestComment();

        assertThat(GitHubSecretScanningLocationPullRequestCommentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningLocationPullRequestReviewIsCopied() {
        final GitHubSecretScanningLocationPullRequestReview fixture =
                SecretScanningCatalogFixtures.secretScanningLocationPullRequestReview();

        assertThat(GitHubSecretScanningLocationPullRequestReviewBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningLocationPullRequestReviewCommentIsCopied() {
        final GitHubSecretScanningLocationPullRequestReviewComment fixture =
                SecretScanningCatalogFixtures.secretScanningLocationPullRequestReviewComment();

        assertThat(GitHubSecretScanningLocationPullRequestReviewCommentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningLocationPullRequestTitleIsCopied() {
        final GitHubSecretScanningLocationPullRequestTitle fixture =
                SecretScanningCatalogFixtures.secretScanningLocationPullRequestTitle();

        assertThat(GitHubSecretScanningLocationPullRequestTitleBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningLocationWikiCommitIsCopied() {
        final GitHubSecretScanningLocationWikiCommit fixture =
                SecretScanningCatalogFixtures.secretScanningLocationWikiCommit();

        assertThat(GitHubSecretScanningLocationWikiCommitBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningPatternConfigurationIsCopied() {
        final GitHubSecretScanningPatternConfiguration fixture =
                SecretScanningCatalogFixtures.secretScanningPatternConfiguration();

        assertThat(GitHubSecretScanningPatternConfigurationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningPatternOverrideIsCopied() {
        final GitHubSecretScanningPatternOverride fixture =
                SecretScanningCatalogFixtures.secretScanningPatternOverride();

        assertThat(GitHubSecretScanningPatternOverrideBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningProviderPatternSettingIsCopied() {
        final GitHubSecretScanningProviderPatternSetting fixture =
                SecretScanningCatalogFixtures.secretScanningProviderPatternSetting();

        assertThat(GitHubSecretScanningProviderPatternSettingBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningPushProtectionBypassIsCopied() {
        final GitHubSecretScanningPushProtectionBypass fixture =
                SecretScanningCatalogFixtures.secretScanningPushProtectionBypass();

        assertThat(GitHubSecretScanningPushProtectionBypassBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningScanIsCopied() {
        final GitHubSecretScanningScan fixture = SecretScanningCatalogFixtures.secretScanningScan();

        assertThat(GitHubSecretScanningScanBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningScanHistoryIsCopied() {
        final GitHubSecretScanningScanHistory fixture = SecretScanningCatalogFixtures.secretScanningScanHistory();

        assertThat(GitHubSecretScanningScanHistoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterprisePatternConfigsCustomPatternSettingIsCopied() {
        final GitHubUpdateEnterprisePatternConfigsCustomPatternSetting fixture =
                SecretScanningCatalogFixtures.updateEnterprisePatternConfigsCustomPatternSetting();

        assertThat(GitHubUpdateEnterprisePatternConfigsCustomPatternSettingBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterprisePatternConfigsPayloadIsCopied() {
        final GitHubUpdateEnterprisePatternConfigsPayload fixture =
                SecretScanningCatalogFixtures.updateEnterprisePatternConfigsPayload();

        assertThat(GitHubUpdateEnterprisePatternConfigsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterprisePatternConfigsProviderPatternSettingIsCopied() {
        final GitHubUpdateEnterprisePatternConfigsProviderPatternSetting fixture =
                SecretScanningCatalogFixtures.updateEnterprisePatternConfigsProviderPatternSetting();

        assertThat(GitHubUpdateEnterprisePatternConfigsProviderPatternSettingBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterprisePatternConfigsResultIsCopied() {
        final GitHubUpdateEnterprisePatternConfigsResult fixture =
                SecretScanningCatalogFixtures.updateEnterprisePatternConfigsResult();

        assertThat(GitHubUpdateEnterprisePatternConfigsResultBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePublicMonitoringAlertForEnterprisePayloadIsCopied() {
        final GitHubUpdatePublicMonitoringAlertForEnterprisePayload fixture =
                SecretScanningCatalogFixtures.updatePublicMonitoringAlertForEnterprisePayload();

        assertThat(GitHubUpdatePublicMonitoringAlertForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateSecretScanningAlertPayloadIsCopied() {
        final GitHubUpdateSecretScanningAlertPayload fixture =
                SecretScanningCatalogFixtures.updateSecretScanningAlertPayload();

        assertThat(GitHubUpdateSecretScanningAlertPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateSecretScanningCustomPatternPayloadIsCopied() {
        final GitHubUpdateSecretScanningCustomPatternPayload fixture =
                SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload();

        assertThat(GitHubUpdateSecretScanningCustomPatternPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateSecretScanningPatternConfigsPayloadIsCopied() {
        final GitHubUpdateSecretScanningPatternConfigsPayload fixture =
                SecretScanningCatalogFixtures.updateSecretScanningPatternConfigsPayload();

        assertThat(GitHubUpdateSecretScanningPatternConfigsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateSecretScanningPatternConfigsResultIsCopied() {
        final GitHubUpdateSecretScanningPatternConfigsResult fixture =
                SecretScanningCatalogFixtures.updateSecretScanningPatternConfigsResult();

        assertThat(GitHubUpdateSecretScanningPatternConfigsResultBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
