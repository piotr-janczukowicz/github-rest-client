package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CommonCatalogFixturesTest {

    @Test
    void actionsPublicKey_shouldEqualItsBuilderCopy() {
        final GitHubActionsPublicKey fixture = CommonCatalogFixtures.actionsPublicKey();

        assertThat(GitHubActionsPublicKeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void actionsSecret_shouldEqualItsBuilderCopy() {
        final GitHubActionsSecret fixture = CommonCatalogFixtures.actionsSecret();

        assertThat(GitHubActionsSecretBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void actionsVariable_shouldEqualItsBuilderCopy() {
        final GitHubActionsVariable fixture = CommonCatalogFixtures.actionsVariable();

        assertThat(GitHubActionsVariableBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void advancedSecurityActiveCommitters_shouldEqualItsBuilderCopy() {
        final GitHubAdvancedSecurityActiveCommitters fixture = CommonCatalogFixtures.advancedSecurityActiveCommitters();

        assertThat(GitHubAdvancedSecurityActiveCommittersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void advancedSecurityActiveCommittersRepository_shouldEqualItsBuilderCopy() {
        final GitHubAdvancedSecurityActiveCommittersRepository fixture =
                CommonCatalogFixtures.advancedSecurityActiveCommittersRepository();

        assertThat(GitHubAdvancedSecurityActiveCommittersRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void advancedSecurityActiveCommittersUser_shouldEqualItsBuilderCopy() {
        final GitHubAdvancedSecurityActiveCommittersUser fixture =
                CommonCatalogFixtures.advancedSecurityActiveCommittersUser();

        assertThat(GitHubAdvancedSecurityActiveCommittersUserBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void announcement_shouldEqualItsBuilderCopy() {
        final GitHubAnnouncement fixture = CommonCatalogFixtures.announcement();

        assertThat(GitHubAnnouncementBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void appPermissions_shouldEqualItsBuilderCopy() {
        final GitHubAppPermissions fixture = CommonCatalogFixtures.appPermissions();

        assertThat(GitHubAppPermissionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void attestation_shouldEqualItsBuilderCopy() {
        final GitHubAttestation fixture = CommonCatalogFixtures.attestation();

        assertThat(GitHubAttestationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void attestationDigestItem_shouldEqualItsBuilderCopy() {
        final GitHubAttestationDigestItem fixture = CommonCatalogFixtures.attestationDigestItem();

        assertThat(GitHubAttestationDigestItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void attestations_shouldEqualItsBuilderCopy() {
        final GitHubAttestations fixture = CommonCatalogFixtures.attestations();

        assertThat(GitHubAttestationsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void attestationsBulk_shouldEqualItsBuilderCopy() {
        final GitHubAttestationsBulk fixture = CommonCatalogFixtures.attestationsBulk();

        assertThat(GitHubAttestationsBulkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void attestationsPageInfo_shouldEqualItsBuilderCopy() {
        final GitHubAttestationsPageInfo fixture = CommonCatalogFixtures.attestationsPageInfo();

        assertThat(GitHubAttestationsPageInfoBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void auditLogEvent_shouldEqualItsBuilderCopy() {
        final GitHubAuditLogEvent fixture = CommonCatalogFixtures.auditLogEvent();

        assertThat(GitHubAuditLogEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void auditLogEventActorLocation_shouldEqualItsBuilderCopy() {
        final GitHubAuditLogEventActorLocation fixture = CommonCatalogFixtures.auditLogEventActorLocation();

        assertThat(GitHubAuditLogEventActorLocationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void authorization_shouldEqualItsBuilderCopy() {
        final GitHubAuthorization fixture = CommonCatalogFixtures.authorization();

        assertThat(GitHubAuthorizationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void authorizationApp_shouldEqualItsBuilderCopy() {
        final GitHubAuthorizationApp fixture = CommonCatalogFixtures.authorizationApp();

        assertThat(GitHubAuthorizationAppBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void autoMerge_shouldEqualItsBuilderCopy() {
        final GitHubAutoMerge fixture = CommonCatalogFixtures.autoMerge();

        assertThat(GitHubAutoMergeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void baseGist_shouldEqualItsBuilderCopy() {
        final GitHubBaseGist fixture = CommonCatalogFixtures.baseGist();

        assertThat(GitHubBaseGistBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void baseGistFile_shouldEqualItsBuilderCopy() {
        final GitHubBaseGistFile fixture = CommonCatalogFixtures.baseGistFile();

        assertThat(GitHubBaseGistFileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void bypassResponse_shouldEqualItsBuilderCopy() {
        final GitHubBypassResponse fixture = CommonCatalogFixtures.bypassResponse();

        assertThat(GitHubBypassResponseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void bypassResponseReviewer_shouldEqualItsBuilderCopy() {
        final GitHubBypassResponseReviewer fixture = CommonCatalogFixtures.bypassResponseReviewer();

        assertThat(GitHubBypassResponseReviewerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codeOfConduct_shouldEqualItsBuilderCopy() {
        final GitHubCodeOfConduct fixture = CommonCatalogFixtures.codeOfConduct();

        assertThat(GitHubCodeOfConductBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codeOfConductSimple_shouldEqualItsBuilderCopy() {
        final GitHubCodeOfConductSimple fixture = CommonCatalogFixtures.codeOfConductSimple();

        assertThat(GitHubCodeOfConductSimpleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codeSearchIndexStatus_shouldEqualItsBuilderCopy() {
        final GitHubCodeSearchIndexStatus fixture = CommonCatalogFixtures.codeSearchIndexStatus();

        assertThat(GitHubCodeSearchIndexStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void commit_shouldEqualItsBuilderCopy() {
        final GitHubCommit fixture = CommonCatalogFixtures.commit();

        assertThat(GitHubCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void commitComment_shouldEqualItsBuilderCopy() {
        final GitHubCommitComment fixture = CommonCatalogFixtures.commitComment();

        assertThat(GitHubCommitCommentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void commitDetail_shouldEqualItsBuilderCopy() {
        final GitHubCommitDetail fixture = CommonCatalogFixtures.commitDetail();

        assertThat(GitHubCommitDetailBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void commitParent_shouldEqualItsBuilderCopy() {
        final GitHubCommitParent fixture = CommonCatalogFixtures.commitParent();

        assertThat(GitHubCommitParentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void commitStats_shouldEqualItsBuilderCopy() {
        final GitHubCommitStats fixture = CommonCatalogFixtures.commitStats();

        assertThat(GitHubCommitStatsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void commitTree_shouldEqualItsBuilderCopy() {
        final GitHubCommitTree fixture = CommonCatalogFixtures.commitTree();

        assertThat(GitHubCommitTreeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void customProperty_shouldEqualItsBuilderCopy() {
        final GitHubCustomProperty fixture = CommonCatalogFixtures.customProperty();

        assertThat(GitHubCustomPropertyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void customPropertyBatchItemPayload_shouldEqualItsBuilderCopy() {
        final GitHubCustomPropertyBatchItemPayload fixture = CommonCatalogFixtures.customPropertyBatchItemPayload();

        assertThat(GitHubCustomPropertyBatchItemPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void customPropertySetPayload_shouldEqualItsBuilderCopy() {
        final GitHubCustomPropertySetPayload fixture = CommonCatalogFixtures.customPropertySetPayload();

        assertThat(GitHubCustomPropertySetPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void customPropertyValue_shouldEqualItsBuilderCopy() {
        final GitHubCustomPropertyValue fixture = CommonCatalogFixtures.customPropertyValue();

        assertThat(GitHubCustomPropertyValueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void cvssScore_shouldEqualItsBuilderCopy() {
        final GitHubCvssScore fixture = CommonCatalogFixtures.cvssScore();

        assertThat(GitHubCvssScoreBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void cvssSeverities_shouldEqualItsBuilderCopy() {
        final GitHubCvssSeverities fixture = CommonCatalogFixtures.cvssSeverities();

        assertThat(GitHubCvssSeveritiesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deleteAttestationsBulkPayload_shouldEqualItsBuilderCopy() {
        final GitHubDeleteAttestationsBulkPayload fixture = CommonCatalogFixtures.deleteAttestationsBulkPayload();

        assertThat(GitHubDeleteAttestationsBulkPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void deployment_shouldEqualItsBuilderCopy() {
        final GitHubDeployment fixture = CommonCatalogFixtures.deployment();

        assertThat(GitHubDeploymentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void diffEntry_shouldEqualItsBuilderCopy() {
        final GitHubDiffEntry fixture = CommonCatalogFixtures.diffEntry();

        assertThat(GitHubDiffEntryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void dismissalRequestResponse_shouldEqualItsBuilderCopy() {
        final GitHubDismissalRequestResponse fixture = CommonCatalogFixtures.dismissalRequestResponse();

        assertThat(GitHubDismissalRequestResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void dismissalRequestResponseReviewer_shouldEqualItsBuilderCopy() {
        final GitHubDismissalRequestResponseReviewer fixture = CommonCatalogFixtures.dismissalRequestResponseReviewer();

        assertThat(GitHubDismissalRequestResponseReviewerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterprise_shouldEqualItsBuilderCopy() {
        final GitHubEnterprise fixture = CommonCatalogFixtures.enterprise();

        assertThat(GitHubEnterpriseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void enterpriseRulesetConditionsOrganizationIdTarget_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseRulesetConditionsOrganizationIdTarget fixture =
                CommonCatalogFixtures.enterpriseRulesetConditionsOrganizationIdTarget();

        assertThat(GitHubEnterpriseRulesetConditionsOrganizationIdTargetBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseRulesetConditionsOrganizationIdTargetOrganizationId_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationId fixture =
                CommonCatalogFixtures.enterpriseRulesetConditionsOrganizationIdTargetOrganizationId();

        assertThat(GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationIdBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseRulesetConditionsOrganizationNameTarget_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseRulesetConditionsOrganizationNameTarget fixture =
                CommonCatalogFixtures.enterpriseRulesetConditionsOrganizationNameTarget();

        assertThat(GitHubEnterpriseRulesetConditionsOrganizationNameTargetBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseRulesetConditionsOrganizationNameTargetOrganizationName_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationName fixture =
                CommonCatalogFixtures.enterpriseRulesetConditionsOrganizationNameTargetOrganizationName();

        assertThat(GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationNameBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseRulesetConditionsOrganizationPropertySpec_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseRulesetConditionsOrganizationPropertySpec fixture =
                CommonCatalogFixtures.enterpriseRulesetConditionsOrganizationPropertySpec();

        assertThat(GitHubEnterpriseRulesetConditionsOrganizationPropertySpecBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseRulesetConditionsOrganizationPropertyTarget_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseRulesetConditionsOrganizationPropertyTarget fixture =
                CommonCatalogFixtures.enterpriseRulesetConditionsOrganizationPropertyTarget();

        assertThat(GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty fixture =
                CommonCatalogFixtures.enterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty();

        assertThat(GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationPropertyBuilder.builder(
                                fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseTeam_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseTeam fixture = CommonCatalogFixtures.enterpriseTeam();

        assertThat(GitHubEnterpriseTeamBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void fullRepository_shouldEqualItsBuilderCopy() {
        final GitHubFullRepository fixture = CommonCatalogFixtures.fullRepository();

        assertThat(GitHubFullRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gitUser_shouldEqualItsBuilderCopy() {
        final GitHubGitUser fixture = CommonCatalogFixtures.gitUser();

        assertThat(GitHubGitUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void hookDelivery_shouldEqualItsBuilderCopy() {
        final GitHubHookDelivery fixture = CommonCatalogFixtures.hookDelivery();

        assertThat(GitHubHookDeliveryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void hookDeliveryItem_shouldEqualItsBuilderCopy() {
        final GitHubHookDeliveryItem fixture = CommonCatalogFixtures.hookDeliveryItem();

        assertThat(GitHubHookDeliveryItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void hookDeliveryMessage_shouldEqualItsBuilderCopy() {
        final GitHubHookDeliveryMessage fixture = CommonCatalogFixtures.hookDeliveryMessage();

        assertThat(GitHubHookDeliveryMessageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void hookDeliveryResponseMessage_shouldEqualItsBuilderCopy() {
        final GitHubHookDeliveryResponseMessage fixture = CommonCatalogFixtures.hookDeliveryResponseMessage();

        assertThat(GitHubHookDeliveryResponseMessageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void installation_shouldEqualItsBuilderCopy() {
        final GitHubInstallation fixture = CommonCatalogFixtures.installation();

        assertThat(GitHubInstallationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void integration_shouldEqualItsBuilderCopy() {
        final GitHubIntegration fixture = CommonCatalogFixtures.integration();

        assertThat(GitHubIntegrationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void integrationPermissions_shouldEqualItsBuilderCopy() {
        final GitHubIntegrationPermissions fixture = CommonCatalogFixtures.integrationPermissions();

        assertThat(GitHubIntegrationPermissionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issue_shouldEqualItsBuilderCopy() {
        final GitHubIssue fixture = CommonCatalogFixtures.issue();

        assertThat(GitHubIssueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueComment_shouldEqualItsBuilderCopy() {
        final GitHubIssueComment fixture = CommonCatalogFixtures.issueComment();

        assertThat(GitHubIssueCommentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueCommentMinimized_shouldEqualItsBuilderCopy() {
        final GitHubIssueCommentMinimized fixture = CommonCatalogFixtures.issueCommentMinimized();

        assertThat(GitHubIssueCommentMinimizedBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueCommentPinnedComment_shouldEqualItsBuilderCopy() {
        final GitHubIssueCommentPinnedComment fixture = CommonCatalogFixtures.issueCommentPinnedComment();

        assertThat(GitHubIssueCommentPinnedCommentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void issueDependenciesSummary_shouldEqualItsBuilderCopy() {
        final GitHubIssueDependenciesSummary fixture = CommonCatalogFixtures.issueDependenciesSummary();

        assertThat(GitHubIssueDependenciesSummaryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void issueFieldValue_shouldEqualItsBuilderCopy() {
        final GitHubIssueFieldValue fixture = CommonCatalogFixtures.issueFieldValue();

        assertThat(GitHubIssueFieldValueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueFieldValueSelectOption_shouldEqualItsBuilderCopy() {
        final GitHubIssueFieldValueSelectOption fixture = CommonCatalogFixtures.issueFieldValueSelectOption();

        assertThat(GitHubIssueFieldValueSelectOptionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void issueLabel_shouldEqualItsBuilderCopy() {
        final GitHubIssueLabel fixture = CommonCatalogFixtures.issueLabel();

        assertThat(GitHubIssueLabelBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issuePullRequest_shouldEqualItsBuilderCopy() {
        final GitHubIssuePullRequest fixture = CommonCatalogFixtures.issuePullRequest();

        assertThat(GitHubIssuePullRequestBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueStatus_shouldEqualItsBuilderCopy() {
        final GitHubIssueStatus fixture = CommonCatalogFixtures.issueStatus();

        assertThat(GitHubIssueStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueType_shouldEqualItsBuilderCopy() {
        final GitHubIssueType fixture = CommonCatalogFixtures.issueType();

        assertThat(GitHubIssueTypeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueTypeRequest_shouldEqualItsBuilderCopy() {
        final GitHubIssueTypeRequest fixture = CommonCatalogFixtures.issueTypeRequest();

        assertThat(GitHubIssueTypeRequestBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void label_shouldEqualItsBuilderCopy() {
        final GitHubLabel fixture = CommonCatalogFixtures.label();

        assertThat(GitHubLabelBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void licenseSimple_shouldEqualItsBuilderCopy() {
        final GitHubLicenseSimple fixture = CommonCatalogFixtures.licenseSimple();

        assertThat(GitHubLicenseSimpleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void link_shouldEqualItsBuilderCopy() {
        final GitHubLink fixture = CommonCatalogFixtures.link();

        assertThat(GitHubLinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listAttestationsBulkPayload_shouldEqualItsBuilderCopy() {
        final GitHubListAttestationsBulkPayload fixture = CommonCatalogFixtures.listAttestationsBulkPayload();

        assertThat(GitHubListAttestationsBulkPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listAttestationsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListAttestationsFilter fixture = CommonCatalogFixtures.listAttestationsFilter();

        assertThat(GitHubListAttestationsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listWebhookDeliveriesFilter_shouldEqualItsBuilderCopy() {
        final GitHubListWebhookDeliveriesFilter fixture = CommonCatalogFixtures.listWebhookDeliveriesFilter();

        assertThat(GitHubListWebhookDeliveriesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void milestone_shouldEqualItsBuilderCopy() {
        final GitHubMilestone fixture = CommonCatalogFixtures.milestone();

        assertThat(GitHubMilestoneBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void minimalRepository_shouldEqualItsBuilderCopy() {
        final GitHubMinimalRepository fixture = CommonCatalogFixtures.minimalRepository();

        assertThat(GitHubMinimalRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void minimalRepositoryLicense_shouldEqualItsBuilderCopy() {
        final GitHubMinimalRepositoryLicense fixture = CommonCatalogFixtures.minimalRepositoryLicense();

        assertThat(GitHubMinimalRepositoryLicenseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void networkConfiguration_shouldEqualItsBuilderCopy() {
        final GitHubNetworkConfiguration fixture = CommonCatalogFixtures.networkConfiguration();

        assertThat(GitHubNetworkConfigurationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void networkSettings_shouldEqualItsBuilderCopy() {
        final GitHubNetworkSettings fixture = CommonCatalogFixtures.networkSettings();

        assertThat(GitHubNetworkSettingsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void orgRulesetConditions_shouldEqualItsBuilderCopy() {
        final GitHubOrgRulesetConditions fixture = CommonCatalogFixtures.orgRulesetConditions();

        assertThat(GitHubOrgRulesetConditionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void organizationActionsSecret_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationActionsSecret fixture = CommonCatalogFixtures.organizationActionsSecret();

        assertThat(GitHubOrganizationActionsSecretBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationActionsVariable_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationActionsVariable fixture = CommonCatalogFixtures.organizationActionsVariable();

        assertThat(GitHubOrganizationActionsVariableBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationInvitation_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationInvitation fixture = CommonCatalogFixtures.organizationInvitation();

        assertThat(GitHubOrganizationInvitationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void organizationSimple_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationSimple fixture = CommonCatalogFixtures.organizationSimple();

        assertThat(GitHubOrganizationSimpleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectDraftIssue_shouldEqualItsBuilderCopy() {
        final GitHubProjectDraftIssue fixture = CommonCatalogFixtures.projectDraftIssue();

        assertThat(GitHubProjectDraftIssueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void publicMonitoringAlertGistReference_shouldEqualItsBuilderCopy() {
        final GitHubPublicMonitoringAlertGistReference fixture =
                CommonCatalogFixtures.publicMonitoringAlertGistReference();

        assertThat(GitHubPublicMonitoringAlertGistReferenceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void publicMonitoringRepository_shouldEqualItsBuilderCopy() {
        final GitHubPublicMonitoringRepository fixture = CommonCatalogFixtures.publicMonitoringRepository();

        assertThat(GitHubPublicMonitoringRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void publicMonitoringSecretAuthor_shouldEqualItsBuilderCopy() {
        final GitHubPublicMonitoringSecretAuthor fixture = CommonCatalogFixtures.publicMonitoringSecretAuthor();

        assertThat(GitHubPublicMonitoringSecretAuthorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestBranchRef_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestBranchRef fixture = CommonCatalogFixtures.pullRequestBranchRef();

        assertThat(GitHubPullRequestBranchRefBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestLabel_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestLabel fixture = CommonCatalogFixtures.pullRequestLabel();

        assertThat(GitHubPullRequestLabelBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestMinimal_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestMinimal fixture = CommonCatalogFixtures.pullRequestMinimal();

        assertThat(GitHubPullRequestMinimalBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestMinimalRef_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestMinimalRef fixture = CommonCatalogFixtures.pullRequestMinimalRef();

        assertThat(GitHubPullRequestMinimalRefBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestMinimalRepo_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestMinimalRepo fixture = CommonCatalogFixtures.pullRequestMinimalRepo();

        assertThat(GitHubPullRequestMinimalRepoBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestReviewComment_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestReviewComment fixture = CommonCatalogFixtures.pullRequestReviewComment();

        assertThat(GitHubPullRequestReviewCommentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestReviewCommentCopilotCodeReviewSource_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestReviewCommentCopilotCodeReviewSource fixture =
                CommonCatalogFixtures.pullRequestReviewCommentCopilotCodeReviewSource();

        assertThat(GitHubPullRequestReviewCommentCopilotCodeReviewSourceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestReviewCommentLinks_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestReviewCommentLinks fixture = CommonCatalogFixtures.pullRequestReviewCommentLinks();

        assertThat(GitHubPullRequestReviewCommentLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestSimple_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestSimple fixture = CommonCatalogFixtures.pullRequestSimple();

        assertThat(GitHubPullRequestSimpleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestSimpleLinks_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestSimpleLinks fixture = CommonCatalogFixtures.pullRequestSimpleLinks();

        assertThat(GitHubPullRequestSimpleLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestStack_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestStack fixture = CommonCatalogFixtures.pullRequestStack();

        assertThat(GitHubPullRequestStackBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestStackBase_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestStackBase fixture = CommonCatalogFixtures.pullRequestStackBase();

        assertThat(GitHubPullRequestStackBaseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pushRuleBypassRequest_shouldEqualItsBuilderCopy() {
        final GitHubPushRuleBypassRequest fixture = CommonCatalogFixtures.pushRuleBypassRequest();

        assertThat(GitHubPushRuleBypassRequestBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pushRuleBypassRequestData_shouldEqualItsBuilderCopy() {
        final GitHubPushRuleBypassRequestData fixture = CommonCatalogFixtures.pushRuleBypassRequestData();

        assertThat(GitHubPushRuleBypassRequestDataBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pushRuleBypassRequestOrganization_shouldEqualItsBuilderCopy() {
        final GitHubPushRuleBypassRequestOrganization fixture =
                CommonCatalogFixtures.pushRuleBypassRequestOrganization();

        assertThat(GitHubPushRuleBypassRequestOrganizationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void pushRuleBypassRequestRepository_shouldEqualItsBuilderCopy() {
        final GitHubPushRuleBypassRequestRepository fixture = CommonCatalogFixtures.pushRuleBypassRequestRepository();

        assertThat(GitHubPushRuleBypassRequestRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pushRuleBypassRequestRequester_shouldEqualItsBuilderCopy() {
        final GitHubPushRuleBypassRequestRequester fixture = CommonCatalogFixtures.pushRuleBypassRequestRequester();

        assertThat(GitHubPushRuleBypassRequestRequesterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void reactionRollup_shouldEqualItsBuilderCopy() {
        final GitHubReactionRollup fixture = CommonCatalogFixtures.reactionRollup();

        assertThat(GitHubReactionRollupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void release_shouldEqualItsBuilderCopy() {
        final GitHubRelease fixture = CommonCatalogFixtures.release();

        assertThat(GitHubReleaseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void releaseAsset_shouldEqualItsBuilderCopy() {
        final GitHubReleaseAsset fixture = CommonCatalogFixtures.releaseAsset();

        assertThat(GitHubReleaseAssetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repository_shouldEqualItsBuilderCopy() {
        final GitHubRepository fixture = CommonCatalogFixtures.repository();

        assertThat(GitHubRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryPermissions_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryPermissions fixture = CommonCatalogFixtures.repositoryPermissions();

        assertThat(GitHubRepositoryPermissionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryRuleBranchNamePattern_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleBranchNamePattern fixture = CommonCatalogFixtures.repositoryRuleBranchNamePattern();

        assertThat(GitHubRepositoryRuleBranchNamePatternBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleBranchNamePatternParameters_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleBranchNamePatternParameters fixture =
                CommonCatalogFixtures.repositoryRuleBranchNamePatternParameters();

        assertThat(GitHubRepositoryRuleBranchNamePatternParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleCodeCoverage_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleCodeCoverage fixture = CommonCatalogFixtures.repositoryRuleCodeCoverage();

        assertThat(GitHubRepositoryRuleCodeCoverageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleCodeCoverageParameters_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleCodeCoverageParameters fixture =
                CommonCatalogFixtures.repositoryRuleCodeCoverageParameters();

        assertThat(GitHubRepositoryRuleCodeCoverageParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleCodeQuality_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleCodeQuality fixture = CommonCatalogFixtures.repositoryRuleCodeQuality();

        assertThat(GitHubRepositoryRuleCodeQualityBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleCodeQualityParameters_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleCodeQualityParameters fixture =
                CommonCatalogFixtures.repositoryRuleCodeQualityParameters();

        assertThat(GitHubRepositoryRuleCodeQualityParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleCodeScanning_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleCodeScanning fixture = CommonCatalogFixtures.repositoryRuleCodeScanning();

        assertThat(GitHubRepositoryRuleCodeScanningBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleCodeScanningParameters_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleCodeScanningParameters fixture =
                CommonCatalogFixtures.repositoryRuleCodeScanningParameters();

        assertThat(GitHubRepositoryRuleCodeScanningParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleCommitAuthorEmailPattern_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleCommitAuthorEmailPattern fixture =
                CommonCatalogFixtures.repositoryRuleCommitAuthorEmailPattern();

        assertThat(GitHubRepositoryRuleCommitAuthorEmailPatternBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleCommitAuthorEmailPatternParameters_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleCommitAuthorEmailPatternParameters fixture =
                CommonCatalogFixtures.repositoryRuleCommitAuthorEmailPatternParameters();

        assertThat(GitHubRepositoryRuleCommitAuthorEmailPatternParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleCommitMessagePattern_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleCommitMessagePattern fixture =
                CommonCatalogFixtures.repositoryRuleCommitMessagePattern();

        assertThat(GitHubRepositoryRuleCommitMessagePatternBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleCommitMessagePatternParameters_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleCommitMessagePatternParameters fixture =
                CommonCatalogFixtures.repositoryRuleCommitMessagePatternParameters();

        assertThat(GitHubRepositoryRuleCommitMessagePatternParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleCommitterEmailPattern_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleCommitterEmailPattern fixture =
                CommonCatalogFixtures.repositoryRuleCommitterEmailPattern();

        assertThat(GitHubRepositoryRuleCommitterEmailPatternBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleCommitterEmailPatternParameters_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleCommitterEmailPatternParameters fixture =
                CommonCatalogFixtures.repositoryRuleCommitterEmailPatternParameters();

        assertThat(GitHubRepositoryRuleCommitterEmailPatternParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleCopilotCodeReview_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleCopilotCodeReview fixture = CommonCatalogFixtures.repositoryRuleCopilotCodeReview();

        assertThat(GitHubRepositoryRuleCopilotCodeReviewBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleCopilotCodeReviewParameters_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleCopilotCodeReviewParameters fixture =
                CommonCatalogFixtures.repositoryRuleCopilotCodeReviewParameters();

        assertThat(GitHubRepositoryRuleCopilotCodeReviewParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleCreation_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleCreation fixture = CommonCatalogFixtures.repositoryRuleCreation();

        assertThat(GitHubRepositoryRuleCreationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryRuleDeletion_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleDeletion fixture = CommonCatalogFixtures.repositoryRuleDeletion();

        assertThat(GitHubRepositoryRuleDeletionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryRuleFileExtensionRestriction_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleFileExtensionRestriction fixture =
                CommonCatalogFixtures.repositoryRuleFileExtensionRestriction();

        assertThat(GitHubRepositoryRuleFileExtensionRestrictionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleFileExtensionRestrictionParameters_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleFileExtensionRestrictionParameters fixture =
                CommonCatalogFixtures.repositoryRuleFileExtensionRestrictionParameters();

        assertThat(GitHubRepositoryRuleFileExtensionRestrictionParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleFilePathRestriction_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleFilePathRestriction fixture =
                CommonCatalogFixtures.repositoryRuleFilePathRestriction();

        assertThat(GitHubRepositoryRuleFilePathRestrictionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleFilePathRestrictionParameters_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleFilePathRestrictionParameters fixture =
                CommonCatalogFixtures.repositoryRuleFilePathRestrictionParameters();

        assertThat(GitHubRepositoryRuleFilePathRestrictionParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleLicenseComplianceScanning_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleLicenseComplianceScanning fixture =
                CommonCatalogFixtures.repositoryRuleLicenseComplianceScanning();

        assertThat(GitHubRepositoryRuleLicenseComplianceScanningBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleMaxFilePathLength_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleMaxFilePathLength fixture = CommonCatalogFixtures.repositoryRuleMaxFilePathLength();

        assertThat(GitHubRepositoryRuleMaxFilePathLengthBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleMaxFilePathLengthParameters_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleMaxFilePathLengthParameters fixture =
                CommonCatalogFixtures.repositoryRuleMaxFilePathLengthParameters();

        assertThat(GitHubRepositoryRuleMaxFilePathLengthParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleMaxFileSize_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleMaxFileSize fixture = CommonCatalogFixtures.repositoryRuleMaxFileSize();

        assertThat(GitHubRepositoryRuleMaxFileSizeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleMaxFileSizeParameters_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleMaxFileSizeParameters fixture =
                CommonCatalogFixtures.repositoryRuleMaxFileSizeParameters();

        assertThat(GitHubRepositoryRuleMaxFileSizeParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleMergeQueue_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleMergeQueue fixture = CommonCatalogFixtures.repositoryRuleMergeQueue();

        assertThat(GitHubRepositoryRuleMergeQueueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleMergeQueueParameters_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleMergeQueueParameters fixture =
                CommonCatalogFixtures.repositoryRuleMergeQueueParameters();

        assertThat(GitHubRepositoryRuleMergeQueueParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleNonFastForward_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleNonFastForward fixture = CommonCatalogFixtures.repositoryRuleNonFastForward();

        assertThat(GitHubRepositoryRuleNonFastForwardBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleParamsActor_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleParamsActor fixture = CommonCatalogFixtures.repositoryRuleParamsActor();

        assertThat(GitHubRepositoryRuleParamsActorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleParamsCodeScanningTool_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleParamsCodeScanningTool fixture =
                CommonCatalogFixtures.repositoryRuleParamsCodeScanningTool();

        assertThat(GitHubRepositoryRuleParamsCodeScanningToolBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleParamsDismissalRestriction_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleParamsDismissalRestriction fixture =
                CommonCatalogFixtures.repositoryRuleParamsDismissalRestriction();

        assertThat(GitHubRepositoryRuleParamsDismissalRestrictionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleParamsRequiredReviewerConfiguration_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleParamsRequiredReviewerConfiguration fixture =
                CommonCatalogFixtures.repositoryRuleParamsRequiredReviewerConfiguration();

        assertThat(GitHubRepositoryRuleParamsRequiredReviewerConfigurationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleParamsRequiredReviewerConfigurationReviewer_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewer fixture =
                CommonCatalogFixtures.repositoryRuleParamsRequiredReviewerConfigurationReviewer();

        assertThat(GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleParamsReviewer_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleParamsReviewer fixture = CommonCatalogFixtures.repositoryRuleParamsReviewer();

        assertThat(GitHubRepositoryRuleParamsReviewerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleParamsStatusCheckConfiguration_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleParamsStatusCheckConfiguration fixture =
                CommonCatalogFixtures.repositoryRuleParamsStatusCheckConfiguration();

        assertThat(GitHubRepositoryRuleParamsStatusCheckConfigurationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleParamsWorkflowFileReference_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleParamsWorkflowFileReference fixture =
                CommonCatalogFixtures.repositoryRuleParamsWorkflowFileReference();

        assertThat(GitHubRepositoryRuleParamsWorkflowFileReferenceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRulePullRequest_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRulePullRequest fixture = CommonCatalogFixtures.repositoryRulePullRequest();

        assertThat(GitHubRepositoryRulePullRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRulePullRequestParameters_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRulePullRequestParameters fixture =
                CommonCatalogFixtures.repositoryRulePullRequestParameters();

        assertThat(GitHubRepositoryRulePullRequestParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleRequiredDeployments_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleRequiredDeployments fixture =
                CommonCatalogFixtures.repositoryRuleRequiredDeployments();

        assertThat(GitHubRepositoryRuleRequiredDeploymentsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleRequiredDeploymentsParameters_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleRequiredDeploymentsParameters fixture =
                CommonCatalogFixtures.repositoryRuleRequiredDeploymentsParameters();

        assertThat(GitHubRepositoryRuleRequiredDeploymentsParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleRequiredLinearHistory_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleRequiredLinearHistory fixture =
                CommonCatalogFixtures.repositoryRuleRequiredLinearHistory();

        assertThat(GitHubRepositoryRuleRequiredLinearHistoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleRequiredSignatures_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleRequiredSignatures fixture = CommonCatalogFixtures.repositoryRuleRequiredSignatures();

        assertThat(GitHubRepositoryRuleRequiredSignaturesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleRequiredStatusChecks_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleRequiredStatusChecks fixture =
                CommonCatalogFixtures.repositoryRuleRequiredStatusChecks();

        assertThat(GitHubRepositoryRuleRequiredStatusChecksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleRequiredStatusChecksParameters_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleRequiredStatusChecksParameters fixture =
                CommonCatalogFixtures.repositoryRuleRequiredStatusChecksParameters();

        assertThat(GitHubRepositoryRuleRequiredStatusChecksParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleTagNamePattern_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleTagNamePattern fixture = CommonCatalogFixtures.repositoryRuleTagNamePattern();

        assertThat(GitHubRepositoryRuleTagNamePatternBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleTagNamePatternParameters_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleTagNamePatternParameters fixture =
                CommonCatalogFixtures.repositoryRuleTagNamePatternParameters();

        assertThat(GitHubRepositoryRuleTagNamePatternParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleUpdate_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleUpdate fixture = CommonCatalogFixtures.repositoryRuleUpdate();

        assertThat(GitHubRepositoryRuleUpdateBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryRuleUpdateParameters_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleUpdateParameters fixture = CommonCatalogFixtures.repositoryRuleUpdateParameters();

        assertThat(GitHubRepositoryRuleUpdateParametersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleWorkflows_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleWorkflows fixture = CommonCatalogFixtures.repositoryRuleWorkflows();

        assertThat(GitHubRepositoryRuleWorkflowsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleWorkflowsParameters_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleWorkflowsParameters fixture =
                CommonCatalogFixtures.repositoryRuleWorkflowsParameters();

        assertThat(GitHubRepositoryRuleWorkflowsParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRuleset_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRuleset fixture = CommonCatalogFixtures.repositoryRuleset();

        assertThat(GitHubRepositoryRulesetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryRulesetAnyOfConditions_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRulesetAnyOfConditions fixture = CommonCatalogFixtures.repositoryRulesetAnyOfConditions();

        assertThat(GitHubRepositoryRulesetAnyOfConditionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRulesetBypassActor_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRulesetBypassActor fixture = CommonCatalogFixtures.repositoryRulesetBypassActor();

        assertThat(GitHubRepositoryRulesetBypassActorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRulesetConditions_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRulesetConditions fixture = CommonCatalogFixtures.repositoryRulesetConditions();

        assertThat(GitHubRepositoryRulesetConditionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRulesetConditionsRefName_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRulesetConditionsRefName fixture =
                CommonCatalogFixtures.repositoryRulesetConditionsRefName();

        assertThat(GitHubRepositoryRulesetConditionsRefNameBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRulesetConditionsRepositoryIdTarget_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRulesetConditionsRepositoryIdTarget fixture =
                CommonCatalogFixtures.repositoryRulesetConditionsRepositoryIdTarget();

        assertThat(GitHubRepositoryRulesetConditionsRepositoryIdTargetBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRulesetConditionsRepositoryIdTargetRepositoryId_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryId fixture =
                CommonCatalogFixtures.repositoryRulesetConditionsRepositoryIdTargetRepositoryId();

        assertThat(GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryIdBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRulesetConditionsRepositoryNameTarget_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRulesetConditionsRepositoryNameTarget fixture =
                CommonCatalogFixtures.repositoryRulesetConditionsRepositoryNameTarget();

        assertThat(GitHubRepositoryRulesetConditionsRepositoryNameTargetBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRulesetConditionsRepositoryNameTargetRepositoryName_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName fixture =
                CommonCatalogFixtures.repositoryRulesetConditionsRepositoryNameTargetRepositoryName();

        assertThat(GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryNameBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRulesetConditionsRepositoryPropertySpec_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRulesetConditionsRepositoryPropertySpec fixture =
                CommonCatalogFixtures.repositoryRulesetConditionsRepositoryPropertySpec();

        assertThat(GitHubRepositoryRulesetConditionsRepositoryPropertySpecBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRulesetConditionsRepositoryPropertyTarget_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRulesetConditionsRepositoryPropertyTarget fixture =
                CommonCatalogFixtures.repositoryRulesetConditionsRepositoryPropertyTarget();

        assertThat(GitHubRepositoryRulesetConditionsRepositoryPropertyTargetBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty fixture =
                CommonCatalogFixtures.repositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty();

        assertThat(GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryPropertyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryRulesetLink_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRulesetLink fixture = CommonCatalogFixtures.repositoryRulesetLink();

        assertThat(GitHubRepositoryRulesetLinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositoryRulesetLinks_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryRulesetLinks fixture = CommonCatalogFixtures.repositoryRulesetLinks();

        assertThat(GitHubRepositoryRulesetLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void ruleSuite_shouldEqualItsBuilderCopy() {
        final GitHubRuleSuite fixture = CommonCatalogFixtures.ruleSuite();

        assertThat(GitHubRuleSuiteBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void ruleSuiteCheck_shouldEqualItsBuilderCopy() {
        final GitHubRuleSuiteCheck fixture = CommonCatalogFixtures.ruleSuiteCheck();

        assertThat(GitHubRuleSuiteCheckBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void ruleSuiteCheckApp_shouldEqualItsBuilderCopy() {
        final GitHubRuleSuiteCheckApp fixture = CommonCatalogFixtures.ruleSuiteCheckApp();

        assertThat(GitHubRuleSuiteCheckAppBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void ruleSuiteEvaluation_shouldEqualItsBuilderCopy() {
        final GitHubRuleSuiteEvaluation fixture = CommonCatalogFixtures.ruleSuiteEvaluation();

        assertThat(GitHubRuleSuiteEvaluationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void ruleSuiteListItem_shouldEqualItsBuilderCopy() {
        final GitHubRuleSuiteListItem fixture = CommonCatalogFixtures.ruleSuiteListItem();

        assertThat(GitHubRuleSuiteListItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void ruleSuiteProofOfPresence_shouldEqualItsBuilderCopy() {
        final GitHubRuleSuiteProofOfPresence fixture = CommonCatalogFixtures.ruleSuiteProofOfPresence();

        assertThat(GitHubRuleSuiteProofOfPresenceBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void ruleSuiteProofOfPresenceVerifier_shouldEqualItsBuilderCopy() {
        final GitHubRuleSuiteProofOfPresenceVerifier fixture = CommonCatalogFixtures.ruleSuiteProofOfPresenceVerifier();

        assertThat(GitHubRuleSuiteProofOfPresenceVerifierBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void ruleSuitePullRequest_shouldEqualItsBuilderCopy() {
        final GitHubRuleSuitePullRequest fixture = CommonCatalogFixtures.ruleSuitePullRequest();

        assertThat(GitHubRuleSuitePullRequestBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void ruleSuitePullRequestMetadata_shouldEqualItsBuilderCopy() {
        final GitHubRuleSuitePullRequestMetadata fixture = CommonCatalogFixtures.ruleSuitePullRequestMetadata();

        assertThat(GitHubRuleSuitePullRequestMetadataBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void ruleSuitePullRequestUser_shouldEqualItsBuilderCopy() {
        final GitHubRuleSuitePullRequestUser fixture = CommonCatalogFixtures.ruleSuitePullRequestUser();

        assertThat(GitHubRuleSuitePullRequestUserBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void ruleSuiteRequiredStatusChecks_shouldEqualItsBuilderCopy() {
        final GitHubRuleSuiteRequiredStatusChecks fixture = CommonCatalogFixtures.ruleSuiteRequiredStatusChecks();

        assertThat(GitHubRuleSuiteRequiredStatusChecksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void ruleSuiteReview_shouldEqualItsBuilderCopy() {
        final GitHubRuleSuiteReview fixture = CommonCatalogFixtures.ruleSuiteReview();

        assertThat(GitHubRuleSuiteReviewBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void ruleSuiteReviewUser_shouldEqualItsBuilderCopy() {
        final GitHubRuleSuiteReviewUser fixture = CommonCatalogFixtures.ruleSuiteReviewUser();

        assertThat(GitHubRuleSuiteReviewUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void ruleSuiteRuleSource_shouldEqualItsBuilderCopy() {
        final GitHubRuleSuiteRuleSource fixture = CommonCatalogFixtures.ruleSuiteRuleSource();

        assertThat(GitHubRuleSuiteRuleSourceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void rulesetVersion_shouldEqualItsBuilderCopy() {
        final GitHubRulesetVersion fixture = CommonCatalogFixtures.rulesetVersion();

        assertThat(GitHubRulesetVersionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void rulesetVersionActor_shouldEqualItsBuilderCopy() {
        final GitHubRulesetVersionActor fixture = CommonCatalogFixtures.rulesetVersionActor();

        assertThat(GitHubRulesetVersionActorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void rulesetVersionWithState_shouldEqualItsBuilderCopy() {
        final GitHubRulesetVersionWithState fixture = CommonCatalogFixtures.rulesetVersionWithState();

        assertThat(GitHubRulesetVersionWithStateBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void scopedInstallation_shouldEqualItsBuilderCopy() {
        final GitHubScopedInstallation fixture = CommonCatalogFixtures.scopedInstallation();

        assertThat(GitHubScopedInstallationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void secretScanningDelegatedBypassOptions_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningDelegatedBypassOptions fixture =
                CommonCatalogFixtures.secretScanningDelegatedBypassOptions();

        assertThat(GitHubSecretScanningDelegatedBypassOptionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void secretScanningDelegatedBypassReviewer_shouldEqualItsBuilderCopy() {
        final GitHubSecretScanningDelegatedBypassReviewer fixture =
                CommonCatalogFixtures.secretScanningDelegatedBypassReviewer();

        assertThat(GitHubSecretScanningDelegatedBypassReviewerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void securityAdvisoryEpss_shouldEqualItsBuilderCopy() {
        final GitHubSecurityAdvisoryEpss fixture = CommonCatalogFixtures.securityAdvisoryEpss();

        assertThat(GitHubSecurityAdvisoryEpssBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void securityAndAnalysis_shouldEqualItsBuilderCopy() {
        final GitHubSecurityAndAnalysis fixture = CommonCatalogFixtures.securityAndAnalysis();

        assertThat(GitHubSecurityAndAnalysisBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void securityAndAnalysisStatus_shouldEqualItsBuilderCopy() {
        final GitHubSecurityAndAnalysisStatus fixture = CommonCatalogFixtures.securityAndAnalysisStatus();

        assertThat(GitHubSecurityAndAnalysisStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void simpleCommit_shouldEqualItsBuilderCopy() {
        final GitHubSimpleCommit fixture = CommonCatalogFixtures.simpleCommit();

        assertThat(GitHubSimpleCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void simpleCommitPerson_shouldEqualItsBuilderCopy() {
        final GitHubSimpleCommitPerson fixture = CommonCatalogFixtures.simpleCommitPerson();

        assertThat(GitHubSimpleCommitPersonBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void simpleRepository_shouldEqualItsBuilderCopy() {
        final GitHubSimpleRepository fixture = CommonCatalogFixtures.simpleRepository();

        assertThat(GitHubSimpleRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void simpleUser_shouldEqualItsBuilderCopy() {
        final GitHubSimpleUser fixture = CommonCatalogFixtures.simpleUser();

        assertThat(GitHubSimpleUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void subIssuesSummary_shouldEqualItsBuilderCopy() {
        final GitHubSubIssuesSummary fixture = CommonCatalogFixtures.subIssuesSummary();

        assertThat(GitHubSubIssuesSummaryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void team_shouldEqualItsBuilderCopy() {
        final GitHubTeam fixture = CommonCatalogFixtures.team();

        assertThat(GitHubTeamBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void teamOrganizationPlan_shouldEqualItsBuilderCopy() {
        final GitHubTeamOrganizationPlan fixture = CommonCatalogFixtures.teamOrganizationPlan();

        assertThat(GitHubTeamOrganizationPlanBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void teamSimple_shouldEqualItsBuilderCopy() {
        final GitHubTeamSimple fixture = CommonCatalogFixtures.teamSimple();

        assertThat(GitHubTeamSimpleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateWebhookConfigForRepoPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateWebhookConfigForRepoPayload fixture =
                CommonCatalogFixtures.updateWebhookConfigForRepoPayload();

        assertThat(GitHubUpdateWebhookConfigForRepoPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void verification_shouldEqualItsBuilderCopy() {
        final GitHubVerification fixture = CommonCatalogFixtures.verification();

        assertThat(GitHubVerificationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookConfig_shouldEqualItsBuilderCopy() {
        final GitHubWebhookConfig fixture = CommonCatalogFixtures.webhookConfig();

        assertThat(GitHubWebhookConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
