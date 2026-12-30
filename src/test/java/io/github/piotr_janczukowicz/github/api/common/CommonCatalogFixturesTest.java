package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CommonCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenActionsPublicKeyIsCopied() {
        final GitHubActionsPublicKey fixture = CommonCatalogFixtures.actionsPublicKey();

        assertThat(GitHubActionsPublicKeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsSecretIsCopied() {
        final GitHubActionsSecret fixture = CommonCatalogFixtures.actionsSecret();

        assertThat(GitHubActionsSecretBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsVariableIsCopied() {
        final GitHubActionsVariable fixture = CommonCatalogFixtures.actionsVariable();

        assertThat(GitHubActionsVariableBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAdvancedSecurityActiveCommittersIsCopied() {
        final GitHubAdvancedSecurityActiveCommitters fixture = CommonCatalogFixtures.advancedSecurityActiveCommitters();

        assertThat(GitHubAdvancedSecurityActiveCommittersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAdvancedSecurityActiveCommittersRepositoryIsCopied() {
        final GitHubAdvancedSecurityActiveCommittersRepository fixture =
                CommonCatalogFixtures.advancedSecurityActiveCommittersRepository();

        assertThat(GitHubAdvancedSecurityActiveCommittersRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAdvancedSecurityActiveCommittersUserIsCopied() {
        final GitHubAdvancedSecurityActiveCommittersUser fixture =
                CommonCatalogFixtures.advancedSecurityActiveCommittersUser();

        assertThat(GitHubAdvancedSecurityActiveCommittersUserBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAnnouncementIsCopied() {
        final GitHubAnnouncement fixture = CommonCatalogFixtures.announcement();

        assertThat(GitHubAnnouncementBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAppPermissionsIsCopied() {
        final GitHubAppPermissions fixture = CommonCatalogFixtures.appPermissions();

        assertThat(GitHubAppPermissionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAttestationIsCopied() {
        final GitHubAttestation fixture = CommonCatalogFixtures.attestation();

        assertThat(GitHubAttestationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAttestationDigestItemIsCopied() {
        final GitHubAttestationDigestItem fixture = CommonCatalogFixtures.attestationDigestItem();

        assertThat(GitHubAttestationDigestItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAttestationsIsCopied() {
        final GitHubAttestations fixture = CommonCatalogFixtures.attestations();

        assertThat(GitHubAttestationsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAttestationsBulkIsCopied() {
        final GitHubAttestationsBulk fixture = CommonCatalogFixtures.attestationsBulk();

        assertThat(GitHubAttestationsBulkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAttestationsPageInfoIsCopied() {
        final GitHubAttestationsPageInfo fixture = CommonCatalogFixtures.attestationsPageInfo();

        assertThat(GitHubAttestationsPageInfoBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditLogEventIsCopied() {
        final GitHubAuditLogEvent fixture = CommonCatalogFixtures.auditLogEvent();

        assertThat(GitHubAuditLogEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditLogEventActorLocationIsCopied() {
        final GitHubAuditLogEventActorLocation fixture = CommonCatalogFixtures.auditLogEventActorLocation();

        assertThat(GitHubAuditLogEventActorLocationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuthorizationIsCopied() {
        final GitHubAuthorization fixture = CommonCatalogFixtures.authorization();

        assertThat(GitHubAuthorizationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuthorizationAppIsCopied() {
        final GitHubAuthorizationApp fixture = CommonCatalogFixtures.authorizationApp();

        assertThat(GitHubAuthorizationAppBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAutoMergeIsCopied() {
        final GitHubAutoMerge fixture = CommonCatalogFixtures.autoMerge();

        assertThat(GitHubAutoMergeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBaseGistIsCopied() {
        final GitHubBaseGist fixture = CommonCatalogFixtures.baseGist();

        assertThat(GitHubBaseGistBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBaseGistFileIsCopied() {
        final GitHubBaseGistFile fixture = CommonCatalogFixtures.baseGistFile();

        assertThat(GitHubBaseGistFileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBypassResponseIsCopied() {
        final GitHubBypassResponse fixture = CommonCatalogFixtures.bypassResponse();

        assertThat(GitHubBypassResponseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBypassResponseReviewerIsCopied() {
        final GitHubBypassResponseReviewer fixture = CommonCatalogFixtures.bypassResponseReviewer();

        assertThat(GitHubBypassResponseReviewerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeOfConductIsCopied() {
        final GitHubCodeOfConduct fixture = CommonCatalogFixtures.codeOfConduct();

        assertThat(GitHubCodeOfConductBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeOfConductSimpleIsCopied() {
        final GitHubCodeOfConductSimple fixture = CommonCatalogFixtures.codeOfConductSimple();

        assertThat(GitHubCodeOfConductSimpleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeSearchIndexStatusIsCopied() {
        final GitHubCodeSearchIndexStatus fixture = CommonCatalogFixtures.codeSearchIndexStatus();

        assertThat(GitHubCodeSearchIndexStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitIsCopied() {
        final GitHubCommit fixture = CommonCatalogFixtures.commit();

        assertThat(GitHubCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitCommentIsCopied() {
        final GitHubCommitComment fixture = CommonCatalogFixtures.commitComment();

        assertThat(GitHubCommitCommentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitDetailIsCopied() {
        final GitHubCommitDetail fixture = CommonCatalogFixtures.commitDetail();

        assertThat(GitHubCommitDetailBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitParentIsCopied() {
        final GitHubCommitParent fixture = CommonCatalogFixtures.commitParent();

        assertThat(GitHubCommitParentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitStatsIsCopied() {
        final GitHubCommitStats fixture = CommonCatalogFixtures.commitStats();

        assertThat(GitHubCommitStatsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitTreeIsCopied() {
        final GitHubCommitTree fixture = CommonCatalogFixtures.commitTree();

        assertThat(GitHubCommitTreeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCustomPropertyIsCopied() {
        final GitHubCustomProperty fixture = CommonCatalogFixtures.customProperty();

        assertThat(GitHubCustomPropertyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCustomPropertyBatchItemPayloadIsCopied() {
        final GitHubCustomPropertyBatchItemPayload fixture = CommonCatalogFixtures.customPropertyBatchItemPayload();

        assertThat(GitHubCustomPropertyBatchItemPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCustomPropertySetPayloadIsCopied() {
        final GitHubCustomPropertySetPayload fixture = CommonCatalogFixtures.customPropertySetPayload();

        assertThat(GitHubCustomPropertySetPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCustomPropertyValueIsCopied() {
        final GitHubCustomPropertyValue fixture = CommonCatalogFixtures.customPropertyValue();

        assertThat(GitHubCustomPropertyValueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCvssScoreIsCopied() {
        final GitHubCvssScore fixture = CommonCatalogFixtures.cvssScore();

        assertThat(GitHubCvssScoreBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCvssSeveritiesIsCopied() {
        final GitHubCvssSeverities fixture = CommonCatalogFixtures.cvssSeverities();

        assertThat(GitHubCvssSeveritiesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteAttestationsBulkPayloadIsCopied() {
        final GitHubDeleteAttestationsBulkPayload fixture = CommonCatalogFixtures.deleteAttestationsBulkPayload();

        assertThat(GitHubDeleteAttestationsBulkPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentIsCopied() {
        final GitHubDeployment fixture = CommonCatalogFixtures.deployment();

        assertThat(GitHubDeploymentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDiffEntryIsCopied() {
        final GitHubDiffEntry fixture = CommonCatalogFixtures.diffEntry();

        assertThat(GitHubDiffEntryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDismissalRequestResponseIsCopied() {
        final GitHubDismissalRequestResponse fixture = CommonCatalogFixtures.dismissalRequestResponse();

        assertThat(GitHubDismissalRequestResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDismissalRequestResponseReviewerIsCopied() {
        final GitHubDismissalRequestResponseReviewer fixture = CommonCatalogFixtures.dismissalRequestResponseReviewer();

        assertThat(GitHubDismissalRequestResponseReviewerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseIsCopied() {
        final GitHubEnterprise fixture = CommonCatalogFixtures.enterprise();

        assertThat(GitHubEnterpriseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseRulesetConditionsOrganizationIdTargetIsCopied() {
        final GitHubEnterpriseRulesetConditionsOrganizationIdTarget fixture =
                CommonCatalogFixtures.enterpriseRulesetConditionsOrganizationIdTarget();

        assertThat(GitHubEnterpriseRulesetConditionsOrganizationIdTargetBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseRulesetConditionsOrganizationIdTargetOrganizationIdIsCopied() {
        final GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationId fixture =
                CommonCatalogFixtures.enterpriseRulesetConditionsOrganizationIdTargetOrganizationId();

        assertThat(GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationIdBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseRulesetConditionsOrganizationNameTargetIsCopied() {
        final GitHubEnterpriseRulesetConditionsOrganizationNameTarget fixture =
                CommonCatalogFixtures.enterpriseRulesetConditionsOrganizationNameTarget();

        assertThat(GitHubEnterpriseRulesetConditionsOrganizationNameTargetBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseRulesetConditionsOrganizationNameTargetOrganizationNameIsCopied() {
        final GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationName fixture =
                CommonCatalogFixtures.enterpriseRulesetConditionsOrganizationNameTargetOrganizationName();

        assertThat(GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationNameBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseRulesetConditionsOrganizationPropertySpecIsCopied() {
        final GitHubEnterpriseRulesetConditionsOrganizationPropertySpec fixture =
                CommonCatalogFixtures.enterpriseRulesetConditionsOrganizationPropertySpec();

        assertThat(GitHubEnterpriseRulesetConditionsOrganizationPropertySpecBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseRulesetConditionsOrganizationPropertyTargetIsCopied() {
        final GitHubEnterpriseRulesetConditionsOrganizationPropertyTarget fixture =
                CommonCatalogFixtures.enterpriseRulesetConditionsOrganizationPropertyTarget();

        assertThat(GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationPropertyIsCopied() {
        final GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty fixture =
                CommonCatalogFixtures.enterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty();

        assertThat(GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationPropertyBuilder.builder(
                                fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseTeamIsCopied() {
        final GitHubEnterpriseTeam fixture = CommonCatalogFixtures.enterpriseTeam();

        assertThat(GitHubEnterpriseTeamBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFullRepositoryIsCopied() {
        final GitHubFullRepository fixture = CommonCatalogFixtures.fullRepository();

        assertThat(GitHubFullRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGitUserIsCopied() {
        final GitHubGitUser fixture = CommonCatalogFixtures.gitUser();

        assertThat(GitHubGitUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenHookDeliveryIsCopied() {
        final GitHubHookDelivery fixture = CommonCatalogFixtures.hookDelivery();

        assertThat(GitHubHookDeliveryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenHookDeliveryItemIsCopied() {
        final GitHubHookDeliveryItem fixture = CommonCatalogFixtures.hookDeliveryItem();

        assertThat(GitHubHookDeliveryItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenHookDeliveryMessageIsCopied() {
        final GitHubHookDeliveryMessage fixture = CommonCatalogFixtures.hookDeliveryMessage();

        assertThat(GitHubHookDeliveryMessageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenHookDeliveryResponseMessageIsCopied() {
        final GitHubHookDeliveryResponseMessage fixture = CommonCatalogFixtures.hookDeliveryResponseMessage();

        assertThat(GitHubHookDeliveryResponseMessageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstallationIsCopied() {
        final GitHubInstallation fixture = CommonCatalogFixtures.installation();

        assertThat(GitHubInstallationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIntegrationIsCopied() {
        final GitHubIntegration fixture = CommonCatalogFixtures.integration();

        assertThat(GitHubIntegrationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIntegrationPermissionsIsCopied() {
        final GitHubIntegrationPermissions fixture = CommonCatalogFixtures.integrationPermissions();

        assertThat(GitHubIntegrationPermissionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueIsCopied() {
        final GitHubIssue fixture = CommonCatalogFixtures.issue();

        assertThat(GitHubIssueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueCommentIsCopied() {
        final GitHubIssueComment fixture = CommonCatalogFixtures.issueComment();

        assertThat(GitHubIssueCommentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueCommentMinimizedIsCopied() {
        final GitHubIssueCommentMinimized fixture = CommonCatalogFixtures.issueCommentMinimized();

        assertThat(GitHubIssueCommentMinimizedBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueCommentPinnedCommentIsCopied() {
        final GitHubIssueCommentPinnedComment fixture = CommonCatalogFixtures.issueCommentPinnedComment();

        assertThat(GitHubIssueCommentPinnedCommentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueDependenciesSummaryIsCopied() {
        final GitHubIssueDependenciesSummary fixture = CommonCatalogFixtures.issueDependenciesSummary();

        assertThat(GitHubIssueDependenciesSummaryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueFieldValueIsCopied() {
        final GitHubIssueFieldValue fixture = CommonCatalogFixtures.issueFieldValue();

        assertThat(GitHubIssueFieldValueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueFieldValueSelectOptionIsCopied() {
        final GitHubIssueFieldValueSelectOption fixture = CommonCatalogFixtures.issueFieldValueSelectOption();

        assertThat(GitHubIssueFieldValueSelectOptionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueLabelIsCopied() {
        final GitHubIssueLabel fixture = CommonCatalogFixtures.issueLabel();

        assertThat(GitHubIssueLabelBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssuePullRequestIsCopied() {
        final GitHubIssuePullRequest fixture = CommonCatalogFixtures.issuePullRequest();

        assertThat(GitHubIssuePullRequestBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueStatusIsCopied() {
        final GitHubIssueStatus fixture = CommonCatalogFixtures.issueStatus();

        assertThat(GitHubIssueStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueTypeIsCopied() {
        final GitHubIssueType fixture = CommonCatalogFixtures.issueType();

        assertThat(GitHubIssueTypeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueTypeRequestIsCopied() {
        final GitHubIssueTypeRequest fixture = CommonCatalogFixtures.issueTypeRequest();

        assertThat(GitHubIssueTypeRequestBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLabelIsCopied() {
        final GitHubLabel fixture = CommonCatalogFixtures.label();

        assertThat(GitHubLabelBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLicenseSimpleIsCopied() {
        final GitHubLicenseSimple fixture = CommonCatalogFixtures.licenseSimple();

        assertThat(GitHubLicenseSimpleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLinkIsCopied() {
        final GitHubLink fixture = CommonCatalogFixtures.link();

        assertThat(GitHubLinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAttestationsBulkPayloadIsCopied() {
        final GitHubListAttestationsBulkPayload fixture = CommonCatalogFixtures.listAttestationsBulkPayload();

        assertThat(GitHubListAttestationsBulkPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAttestationsFilterIsCopied() {
        final GitHubListAttestationsFilter fixture = CommonCatalogFixtures.listAttestationsFilter();

        assertThat(GitHubListAttestationsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListWebhookDeliveriesFilterIsCopied() {
        final GitHubListWebhookDeliveriesFilter fixture = CommonCatalogFixtures.listWebhookDeliveriesFilter();

        assertThat(GitHubListWebhookDeliveriesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMilestoneIsCopied() {
        final GitHubMilestone fixture = CommonCatalogFixtures.milestone();

        assertThat(GitHubMilestoneBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMinimalRepositoryIsCopied() {
        final GitHubMinimalRepository fixture = CommonCatalogFixtures.minimalRepository();

        assertThat(GitHubMinimalRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMinimalRepositoryLicenseIsCopied() {
        final GitHubMinimalRepositoryLicense fixture = CommonCatalogFixtures.minimalRepositoryLicense();

        assertThat(GitHubMinimalRepositoryLicenseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNetworkConfigurationIsCopied() {
        final GitHubNetworkConfiguration fixture = CommonCatalogFixtures.networkConfiguration();

        assertThat(GitHubNetworkConfigurationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNetworkSettingsIsCopied() {
        final GitHubNetworkSettings fixture = CommonCatalogFixtures.networkSettings();

        assertThat(GitHubNetworkSettingsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrgRulesetConditionsIsCopied() {
        final GitHubOrgRulesetConditions fixture = CommonCatalogFixtures.orgRulesetConditions();

        assertThat(GitHubOrgRulesetConditionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationActionsSecretIsCopied() {
        final GitHubOrganizationActionsSecret fixture = CommonCatalogFixtures.organizationActionsSecret();

        assertThat(GitHubOrganizationActionsSecretBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationActionsVariableIsCopied() {
        final GitHubOrganizationActionsVariable fixture = CommonCatalogFixtures.organizationActionsVariable();

        assertThat(GitHubOrganizationActionsVariableBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationInvitationIsCopied() {
        final GitHubOrganizationInvitation fixture = CommonCatalogFixtures.organizationInvitation();

        assertThat(GitHubOrganizationInvitationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationSimpleIsCopied() {
        final GitHubOrganizationSimple fixture = CommonCatalogFixtures.organizationSimple();

        assertThat(GitHubOrganizationSimpleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDraftIssueIsCopied() {
        final GitHubProjectDraftIssue fixture = CommonCatalogFixtures.projectDraftIssue();

        assertThat(GitHubProjectDraftIssueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPublicMonitoringAlertGistReferenceIsCopied() {
        final GitHubPublicMonitoringAlertGistReference fixture =
                CommonCatalogFixtures.publicMonitoringAlertGistReference();

        assertThat(GitHubPublicMonitoringAlertGistReferenceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPublicMonitoringRepositoryIsCopied() {
        final GitHubPublicMonitoringRepository fixture = CommonCatalogFixtures.publicMonitoringRepository();

        assertThat(GitHubPublicMonitoringRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPublicMonitoringSecretAuthorIsCopied() {
        final GitHubPublicMonitoringSecretAuthor fixture = CommonCatalogFixtures.publicMonitoringSecretAuthor();

        assertThat(GitHubPublicMonitoringSecretAuthorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestArtifactVersionIsCopied() {
        final GitHubPullRequestArtifactVersion fixture = CommonCatalogFixtures.pullRequestArtifactVersion();

        assertThat(GitHubPullRequestArtifactVersionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestArtifactVersionActorIsCopied() {
        final GitHubPullRequestArtifactVersionActor fixture = CommonCatalogFixtures.pullRequestArtifactVersionActor();

        assertThat(GitHubPullRequestArtifactVersionActorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestBranchRefIsCopied() {
        final GitHubPullRequestBranchRef fixture = CommonCatalogFixtures.pullRequestBranchRef();

        assertThat(GitHubPullRequestBranchRefBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestLabelIsCopied() {
        final GitHubPullRequestLabel fixture = CommonCatalogFixtures.pullRequestLabel();

        assertThat(GitHubPullRequestLabelBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestMinimalIsCopied() {
        final GitHubPullRequestMinimal fixture = CommonCatalogFixtures.pullRequestMinimal();

        assertThat(GitHubPullRequestMinimalBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestMinimalRefIsCopied() {
        final GitHubPullRequestMinimalRef fixture = CommonCatalogFixtures.pullRequestMinimalRef();

        assertThat(GitHubPullRequestMinimalRefBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestMinimalRepoIsCopied() {
        final GitHubPullRequestMinimalRepo fixture = CommonCatalogFixtures.pullRequestMinimalRepo();

        assertThat(GitHubPullRequestMinimalRepoBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestReviewCommentIsCopied() {
        final GitHubPullRequestReviewComment fixture = CommonCatalogFixtures.pullRequestReviewComment();

        assertThat(GitHubPullRequestReviewCommentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestReviewCommentCopilotCodeReviewSourceIsCopied() {
        final GitHubPullRequestReviewCommentCopilotCodeReviewSource fixture =
                CommonCatalogFixtures.pullRequestReviewCommentCopilotCodeReviewSource();

        assertThat(GitHubPullRequestReviewCommentCopilotCodeReviewSourceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestReviewCommentLinksIsCopied() {
        final GitHubPullRequestReviewCommentLinks fixture = CommonCatalogFixtures.pullRequestReviewCommentLinks();

        assertThat(GitHubPullRequestReviewCommentLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestSimpleIsCopied() {
        final GitHubPullRequestSimple fixture = CommonCatalogFixtures.pullRequestSimple();

        assertThat(GitHubPullRequestSimpleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestSimpleLinksIsCopied() {
        final GitHubPullRequestSimpleLinks fixture = CommonCatalogFixtures.pullRequestSimpleLinks();

        assertThat(GitHubPullRequestSimpleLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestStackIsCopied() {
        final GitHubPullRequestStack fixture = CommonCatalogFixtures.pullRequestStack();

        assertThat(GitHubPullRequestStackBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestStackBaseIsCopied() {
        final GitHubPullRequestStackBase fixture = CommonCatalogFixtures.pullRequestStackBase();

        assertThat(GitHubPullRequestStackBaseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPushRuleBypassRequestIsCopied() {
        final GitHubPushRuleBypassRequest fixture = CommonCatalogFixtures.pushRuleBypassRequest();

        assertThat(GitHubPushRuleBypassRequestBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPushRuleBypassRequestDataIsCopied() {
        final GitHubPushRuleBypassRequestData fixture = CommonCatalogFixtures.pushRuleBypassRequestData();

        assertThat(GitHubPushRuleBypassRequestDataBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPushRuleBypassRequestOrganizationIsCopied() {
        final GitHubPushRuleBypassRequestOrganization fixture =
                CommonCatalogFixtures.pushRuleBypassRequestOrganization();

        assertThat(GitHubPushRuleBypassRequestOrganizationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPushRuleBypassRequestRepositoryIsCopied() {
        final GitHubPushRuleBypassRequestRepository fixture = CommonCatalogFixtures.pushRuleBypassRequestRepository();

        assertThat(GitHubPushRuleBypassRequestRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPushRuleBypassRequestRequesterIsCopied() {
        final GitHubPushRuleBypassRequestRequester fixture = CommonCatalogFixtures.pushRuleBypassRequestRequester();

        assertThat(GitHubPushRuleBypassRequestRequesterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReactionRollupIsCopied() {
        final GitHubReactionRollup fixture = CommonCatalogFixtures.reactionRollup();

        assertThat(GitHubReactionRollupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReleaseIsCopied() {
        final GitHubRelease fixture = CommonCatalogFixtures.release();

        assertThat(GitHubReleaseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReleaseAssetIsCopied() {
        final GitHubReleaseAsset fixture = CommonCatalogFixtures.releaseAsset();

        assertThat(GitHubReleaseAssetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryIsCopied() {
        final GitHubRepository fixture = CommonCatalogFixtures.repository();

        assertThat(GitHubRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryPermissionsIsCopied() {
        final GitHubRepositoryPermissions fixture = CommonCatalogFixtures.repositoryPermissions();

        assertThat(GitHubRepositoryPermissionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleBranchNamePatternIsCopied() {
        final GitHubRepositoryRuleBranchNamePattern fixture = CommonCatalogFixtures.repositoryRuleBranchNamePattern();

        assertThat(GitHubRepositoryRuleBranchNamePatternBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleBranchNamePatternParametersIsCopied() {
        final GitHubRepositoryRuleBranchNamePatternParameters fixture =
                CommonCatalogFixtures.repositoryRuleBranchNamePatternParameters();

        assertThat(GitHubRepositoryRuleBranchNamePatternParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleCodeCoverageIsCopied() {
        final GitHubRepositoryRuleCodeCoverage fixture = CommonCatalogFixtures.repositoryRuleCodeCoverage();

        assertThat(GitHubRepositoryRuleCodeCoverageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleCodeCoverageParametersIsCopied() {
        final GitHubRepositoryRuleCodeCoverageParameters fixture =
                CommonCatalogFixtures.repositoryRuleCodeCoverageParameters();

        assertThat(GitHubRepositoryRuleCodeCoverageParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleCodeQualityIsCopied() {
        final GitHubRepositoryRuleCodeQuality fixture = CommonCatalogFixtures.repositoryRuleCodeQuality();

        assertThat(GitHubRepositoryRuleCodeQualityBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleCodeQualityParametersIsCopied() {
        final GitHubRepositoryRuleCodeQualityParameters fixture =
                CommonCatalogFixtures.repositoryRuleCodeQualityParameters();

        assertThat(GitHubRepositoryRuleCodeQualityParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleCodeScanningIsCopied() {
        final GitHubRepositoryRuleCodeScanning fixture = CommonCatalogFixtures.repositoryRuleCodeScanning();

        assertThat(GitHubRepositoryRuleCodeScanningBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleCodeScanningParametersIsCopied() {
        final GitHubRepositoryRuleCodeScanningParameters fixture =
                CommonCatalogFixtures.repositoryRuleCodeScanningParameters();

        assertThat(GitHubRepositoryRuleCodeScanningParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleCommitAuthorEmailPatternIsCopied() {
        final GitHubRepositoryRuleCommitAuthorEmailPattern fixture =
                CommonCatalogFixtures.repositoryRuleCommitAuthorEmailPattern();

        assertThat(GitHubRepositoryRuleCommitAuthorEmailPatternBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleCommitAuthorEmailPatternParametersIsCopied() {
        final GitHubRepositoryRuleCommitAuthorEmailPatternParameters fixture =
                CommonCatalogFixtures.repositoryRuleCommitAuthorEmailPatternParameters();

        assertThat(GitHubRepositoryRuleCommitAuthorEmailPatternParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleCommitMessagePatternIsCopied() {
        final GitHubRepositoryRuleCommitMessagePattern fixture =
                CommonCatalogFixtures.repositoryRuleCommitMessagePattern();

        assertThat(GitHubRepositoryRuleCommitMessagePatternBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleCommitMessagePatternParametersIsCopied() {
        final GitHubRepositoryRuleCommitMessagePatternParameters fixture =
                CommonCatalogFixtures.repositoryRuleCommitMessagePatternParameters();

        assertThat(GitHubRepositoryRuleCommitMessagePatternParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleCommitterEmailPatternIsCopied() {
        final GitHubRepositoryRuleCommitterEmailPattern fixture =
                CommonCatalogFixtures.repositoryRuleCommitterEmailPattern();

        assertThat(GitHubRepositoryRuleCommitterEmailPatternBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleCommitterEmailPatternParametersIsCopied() {
        final GitHubRepositoryRuleCommitterEmailPatternParameters fixture =
                CommonCatalogFixtures.repositoryRuleCommitterEmailPatternParameters();

        assertThat(GitHubRepositoryRuleCommitterEmailPatternParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleCopilotCodeReviewIsCopied() {
        final GitHubRepositoryRuleCopilotCodeReview fixture = CommonCatalogFixtures.repositoryRuleCopilotCodeReview();

        assertThat(GitHubRepositoryRuleCopilotCodeReviewBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleCopilotCodeReviewParametersIsCopied() {
        final GitHubRepositoryRuleCopilotCodeReviewParameters fixture =
                CommonCatalogFixtures.repositoryRuleCopilotCodeReviewParameters();

        assertThat(GitHubRepositoryRuleCopilotCodeReviewParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleCreationIsCopied() {
        final GitHubRepositoryRuleCreation fixture = CommonCatalogFixtures.repositoryRuleCreation();

        assertThat(GitHubRepositoryRuleCreationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleDeletionIsCopied() {
        final GitHubRepositoryRuleDeletion fixture = CommonCatalogFixtures.repositoryRuleDeletion();

        assertThat(GitHubRepositoryRuleDeletionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleFileExtensionRestrictionIsCopied() {
        final GitHubRepositoryRuleFileExtensionRestriction fixture =
                CommonCatalogFixtures.repositoryRuleFileExtensionRestriction();

        assertThat(GitHubRepositoryRuleFileExtensionRestrictionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleFileExtensionRestrictionParametersIsCopied() {
        final GitHubRepositoryRuleFileExtensionRestrictionParameters fixture =
                CommonCatalogFixtures.repositoryRuleFileExtensionRestrictionParameters();

        assertThat(GitHubRepositoryRuleFileExtensionRestrictionParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleFilePathRestrictionIsCopied() {
        final GitHubRepositoryRuleFilePathRestriction fixture =
                CommonCatalogFixtures.repositoryRuleFilePathRestriction();

        assertThat(GitHubRepositoryRuleFilePathRestrictionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleFilePathRestrictionParametersIsCopied() {
        final GitHubRepositoryRuleFilePathRestrictionParameters fixture =
                CommonCatalogFixtures.repositoryRuleFilePathRestrictionParameters();

        assertThat(GitHubRepositoryRuleFilePathRestrictionParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleLicenseComplianceScanningIsCopied() {
        final GitHubRepositoryRuleLicenseComplianceScanning fixture =
                CommonCatalogFixtures.repositoryRuleLicenseComplianceScanning();

        assertThat(GitHubRepositoryRuleLicenseComplianceScanningBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleMaxFilePathLengthIsCopied() {
        final GitHubRepositoryRuleMaxFilePathLength fixture = CommonCatalogFixtures.repositoryRuleMaxFilePathLength();

        assertThat(GitHubRepositoryRuleMaxFilePathLengthBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleMaxFilePathLengthParametersIsCopied() {
        final GitHubRepositoryRuleMaxFilePathLengthParameters fixture =
                CommonCatalogFixtures.repositoryRuleMaxFilePathLengthParameters();

        assertThat(GitHubRepositoryRuleMaxFilePathLengthParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleMaxFileSizeIsCopied() {
        final GitHubRepositoryRuleMaxFileSize fixture = CommonCatalogFixtures.repositoryRuleMaxFileSize();

        assertThat(GitHubRepositoryRuleMaxFileSizeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleMaxFileSizeParametersIsCopied() {
        final GitHubRepositoryRuleMaxFileSizeParameters fixture =
                CommonCatalogFixtures.repositoryRuleMaxFileSizeParameters();

        assertThat(GitHubRepositoryRuleMaxFileSizeParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleMergeQueueIsCopied() {
        final GitHubRepositoryRuleMergeQueue fixture = CommonCatalogFixtures.repositoryRuleMergeQueue();

        assertThat(GitHubRepositoryRuleMergeQueueBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleMergeQueueParametersIsCopied() {
        final GitHubRepositoryRuleMergeQueueParameters fixture =
                CommonCatalogFixtures.repositoryRuleMergeQueueParameters();

        assertThat(GitHubRepositoryRuleMergeQueueParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleNonFastForwardIsCopied() {
        final GitHubRepositoryRuleNonFastForward fixture = CommonCatalogFixtures.repositoryRuleNonFastForward();

        assertThat(GitHubRepositoryRuleNonFastForwardBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleParamsActorIsCopied() {
        final GitHubRepositoryRuleParamsActor fixture = CommonCatalogFixtures.repositoryRuleParamsActor();

        assertThat(GitHubRepositoryRuleParamsActorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleParamsCodeScanningToolIsCopied() {
        final GitHubRepositoryRuleParamsCodeScanningTool fixture =
                CommonCatalogFixtures.repositoryRuleParamsCodeScanningTool();

        assertThat(GitHubRepositoryRuleParamsCodeScanningToolBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleParamsDismissalRestrictionIsCopied() {
        final GitHubRepositoryRuleParamsDismissalRestriction fixture =
                CommonCatalogFixtures.repositoryRuleParamsDismissalRestriction();

        assertThat(GitHubRepositoryRuleParamsDismissalRestrictionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleParamsRequiredReviewerConfigurationIsCopied() {
        final GitHubRepositoryRuleParamsRequiredReviewerConfiguration fixture =
                CommonCatalogFixtures.repositoryRuleParamsRequiredReviewerConfiguration();

        assertThat(GitHubRepositoryRuleParamsRequiredReviewerConfigurationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleParamsRequiredReviewerConfigurationReviewerIsCopied() {
        final GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewer fixture =
                CommonCatalogFixtures.repositoryRuleParamsRequiredReviewerConfigurationReviewer();

        assertThat(GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleParamsReviewerIsCopied() {
        final GitHubRepositoryRuleParamsReviewer fixture = CommonCatalogFixtures.repositoryRuleParamsReviewer();

        assertThat(GitHubRepositoryRuleParamsReviewerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleParamsStatusCheckConfigurationIsCopied() {
        final GitHubRepositoryRuleParamsStatusCheckConfiguration fixture =
                CommonCatalogFixtures.repositoryRuleParamsStatusCheckConfiguration();

        assertThat(GitHubRepositoryRuleParamsStatusCheckConfigurationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleParamsWorkflowFileReferenceIsCopied() {
        final GitHubRepositoryRuleParamsWorkflowFileReference fixture =
                CommonCatalogFixtures.repositoryRuleParamsWorkflowFileReference();

        assertThat(GitHubRepositoryRuleParamsWorkflowFileReferenceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRulePullRequestIsCopied() {
        final GitHubRepositoryRulePullRequest fixture = CommonCatalogFixtures.repositoryRulePullRequest();

        assertThat(GitHubRepositoryRulePullRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRulePullRequestParametersIsCopied() {
        final GitHubRepositoryRulePullRequestParameters fixture =
                CommonCatalogFixtures.repositoryRulePullRequestParameters();

        assertThat(GitHubRepositoryRulePullRequestParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleRequiredDeploymentsIsCopied() {
        final GitHubRepositoryRuleRequiredDeployments fixture =
                CommonCatalogFixtures.repositoryRuleRequiredDeployments();

        assertThat(GitHubRepositoryRuleRequiredDeploymentsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleRequiredDeploymentsParametersIsCopied() {
        final GitHubRepositoryRuleRequiredDeploymentsParameters fixture =
                CommonCatalogFixtures.repositoryRuleRequiredDeploymentsParameters();

        assertThat(GitHubRepositoryRuleRequiredDeploymentsParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleRequiredLinearHistoryIsCopied() {
        final GitHubRepositoryRuleRequiredLinearHistory fixture =
                CommonCatalogFixtures.repositoryRuleRequiredLinearHistory();

        assertThat(GitHubRepositoryRuleRequiredLinearHistoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleRequiredSignaturesIsCopied() {
        final GitHubRepositoryRuleRequiredSignatures fixture = CommonCatalogFixtures.repositoryRuleRequiredSignatures();

        assertThat(GitHubRepositoryRuleRequiredSignaturesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleRequiredStatusChecksIsCopied() {
        final GitHubRepositoryRuleRequiredStatusChecks fixture =
                CommonCatalogFixtures.repositoryRuleRequiredStatusChecks();

        assertThat(GitHubRepositoryRuleRequiredStatusChecksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleRequiredStatusChecksParametersIsCopied() {
        final GitHubRepositoryRuleRequiredStatusChecksParameters fixture =
                CommonCatalogFixtures.repositoryRuleRequiredStatusChecksParameters();

        assertThat(GitHubRepositoryRuleRequiredStatusChecksParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleTagNamePatternIsCopied() {
        final GitHubRepositoryRuleTagNamePattern fixture = CommonCatalogFixtures.repositoryRuleTagNamePattern();

        assertThat(GitHubRepositoryRuleTagNamePatternBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleTagNamePatternParametersIsCopied() {
        final GitHubRepositoryRuleTagNamePatternParameters fixture =
                CommonCatalogFixtures.repositoryRuleTagNamePatternParameters();

        assertThat(GitHubRepositoryRuleTagNamePatternParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleUpdateIsCopied() {
        final GitHubRepositoryRuleUpdate fixture = CommonCatalogFixtures.repositoryRuleUpdate();

        assertThat(GitHubRepositoryRuleUpdateBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleUpdateParametersIsCopied() {
        final GitHubRepositoryRuleUpdateParameters fixture = CommonCatalogFixtures.repositoryRuleUpdateParameters();

        assertThat(GitHubRepositoryRuleUpdateParametersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleWorkflowsIsCopied() {
        final GitHubRepositoryRuleWorkflows fixture = CommonCatalogFixtures.repositoryRuleWorkflows();

        assertThat(GitHubRepositoryRuleWorkflowsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRuleWorkflowsParametersIsCopied() {
        final GitHubRepositoryRuleWorkflowsParameters fixture =
                CommonCatalogFixtures.repositoryRuleWorkflowsParameters();

        assertThat(GitHubRepositoryRuleWorkflowsParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRulesetIsCopied() {
        final GitHubRepositoryRuleset fixture = CommonCatalogFixtures.repositoryRuleset();

        assertThat(GitHubRepositoryRulesetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRulesetAnyOfConditionsIsCopied() {
        final GitHubRepositoryRulesetAnyOfConditions fixture = CommonCatalogFixtures.repositoryRulesetAnyOfConditions();

        assertThat(GitHubRepositoryRulesetAnyOfConditionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRulesetBypassActorIsCopied() {
        final GitHubRepositoryRulesetBypassActor fixture = CommonCatalogFixtures.repositoryRulesetBypassActor();

        assertThat(GitHubRepositoryRulesetBypassActorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRulesetConditionsIsCopied() {
        final GitHubRepositoryRulesetConditions fixture = CommonCatalogFixtures.repositoryRulesetConditions();

        assertThat(GitHubRepositoryRulesetConditionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRulesetConditionsRefNameIsCopied() {
        final GitHubRepositoryRulesetConditionsRefName fixture =
                CommonCatalogFixtures.repositoryRulesetConditionsRefName();

        assertThat(GitHubRepositoryRulesetConditionsRefNameBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRulesetConditionsRepositoryIdTargetIsCopied() {
        final GitHubRepositoryRulesetConditionsRepositoryIdTarget fixture =
                CommonCatalogFixtures.repositoryRulesetConditionsRepositoryIdTarget();

        assertThat(GitHubRepositoryRulesetConditionsRepositoryIdTargetBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRulesetConditionsRepositoryIdTargetRepositoryIdIsCopied() {
        final GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryId fixture =
                CommonCatalogFixtures.repositoryRulesetConditionsRepositoryIdTargetRepositoryId();

        assertThat(GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryIdBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRulesetConditionsRepositoryNameTargetIsCopied() {
        final GitHubRepositoryRulesetConditionsRepositoryNameTarget fixture =
                CommonCatalogFixtures.repositoryRulesetConditionsRepositoryNameTarget();

        assertThat(GitHubRepositoryRulesetConditionsRepositoryNameTargetBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRulesetConditionsRepositoryNameTargetRepositoryNameIsCopied() {
        final GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName fixture =
                CommonCatalogFixtures.repositoryRulesetConditionsRepositoryNameTargetRepositoryName();

        assertThat(GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryNameBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRulesetConditionsRepositoryPropertySpecIsCopied() {
        final GitHubRepositoryRulesetConditionsRepositoryPropertySpec fixture =
                CommonCatalogFixtures.repositoryRulesetConditionsRepositoryPropertySpec();

        assertThat(GitHubRepositoryRulesetConditionsRepositoryPropertySpecBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRulesetConditionsRepositoryPropertyTargetIsCopied() {
        final GitHubRepositoryRulesetConditionsRepositoryPropertyTarget fixture =
                CommonCatalogFixtures.repositoryRulesetConditionsRepositoryPropertyTarget();

        assertThat(GitHubRepositoryRulesetConditionsRepositoryPropertyTargetBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryPropertyIsCopied() {
        final GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty fixture =
                CommonCatalogFixtures.repositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty();

        assertThat(GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryPropertyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRulesetLinkIsCopied() {
        final GitHubRepositoryRulesetLink fixture = CommonCatalogFixtures.repositoryRulesetLink();

        assertThat(GitHubRepositoryRulesetLinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryRulesetLinksIsCopied() {
        final GitHubRepositoryRulesetLinks fixture = CommonCatalogFixtures.repositoryRulesetLinks();

        assertThat(GitHubRepositoryRulesetLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRuleSuiteIsCopied() {
        final GitHubRuleSuite fixture = CommonCatalogFixtures.ruleSuite();

        assertThat(GitHubRuleSuiteBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRuleSuiteCheckIsCopied() {
        final GitHubRuleSuiteCheck fixture = CommonCatalogFixtures.ruleSuiteCheck();

        assertThat(GitHubRuleSuiteCheckBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRuleSuiteCheckAppIsCopied() {
        final GitHubRuleSuiteCheckApp fixture = CommonCatalogFixtures.ruleSuiteCheckApp();

        assertThat(GitHubRuleSuiteCheckAppBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRuleSuiteEvaluationIsCopied() {
        final GitHubRuleSuiteEvaluation fixture = CommonCatalogFixtures.ruleSuiteEvaluation();

        assertThat(GitHubRuleSuiteEvaluationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRuleSuiteListItemIsCopied() {
        final GitHubRuleSuiteListItem fixture = CommonCatalogFixtures.ruleSuiteListItem();

        assertThat(GitHubRuleSuiteListItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRuleSuiteProofOfPresenceIsCopied() {
        final GitHubRuleSuiteProofOfPresence fixture = CommonCatalogFixtures.ruleSuiteProofOfPresence();

        assertThat(GitHubRuleSuiteProofOfPresenceBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRuleSuiteProofOfPresenceVerifierIsCopied() {
        final GitHubRuleSuiteProofOfPresenceVerifier fixture = CommonCatalogFixtures.ruleSuiteProofOfPresenceVerifier();

        assertThat(GitHubRuleSuiteProofOfPresenceVerifierBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRuleSuitePullRequestIsCopied() {
        final GitHubRuleSuitePullRequest fixture = CommonCatalogFixtures.ruleSuitePullRequest();

        assertThat(GitHubRuleSuitePullRequestBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRuleSuitePullRequestMetadataIsCopied() {
        final GitHubRuleSuitePullRequestMetadata fixture = CommonCatalogFixtures.ruleSuitePullRequestMetadata();

        assertThat(GitHubRuleSuitePullRequestMetadataBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRuleSuitePullRequestUserIsCopied() {
        final GitHubRuleSuitePullRequestUser fixture = CommonCatalogFixtures.ruleSuitePullRequestUser();

        assertThat(GitHubRuleSuitePullRequestUserBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRuleSuiteRequiredStatusChecksIsCopied() {
        final GitHubRuleSuiteRequiredStatusChecks fixture = CommonCatalogFixtures.ruleSuiteRequiredStatusChecks();

        assertThat(GitHubRuleSuiteRequiredStatusChecksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRuleSuiteReviewIsCopied() {
        final GitHubRuleSuiteReview fixture = CommonCatalogFixtures.ruleSuiteReview();

        assertThat(GitHubRuleSuiteReviewBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRuleSuiteReviewUserIsCopied() {
        final GitHubRuleSuiteReviewUser fixture = CommonCatalogFixtures.ruleSuiteReviewUser();

        assertThat(GitHubRuleSuiteReviewUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRuleSuiteRuleSourceIsCopied() {
        final GitHubRuleSuiteRuleSource fixture = CommonCatalogFixtures.ruleSuiteRuleSource();

        assertThat(GitHubRuleSuiteRuleSourceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRulesetVersionIsCopied() {
        final GitHubRulesetVersion fixture = CommonCatalogFixtures.rulesetVersion();

        assertThat(GitHubRulesetVersionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRulesetVersionActorIsCopied() {
        final GitHubRulesetVersionActor fixture = CommonCatalogFixtures.rulesetVersionActor();

        assertThat(GitHubRulesetVersionActorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRulesetVersionWithStateIsCopied() {
        final GitHubRulesetVersionWithState fixture = CommonCatalogFixtures.rulesetVersionWithState();

        assertThat(GitHubRulesetVersionWithStateBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenScopedInstallationIsCopied() {
        final GitHubScopedInstallation fixture = CommonCatalogFixtures.scopedInstallation();

        assertThat(GitHubScopedInstallationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningDelegatedBypassOptionsIsCopied() {
        final GitHubSecretScanningDelegatedBypassOptions fixture =
                CommonCatalogFixtures.secretScanningDelegatedBypassOptions();

        assertThat(GitHubSecretScanningDelegatedBypassOptionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecretScanningDelegatedBypassReviewerIsCopied() {
        final GitHubSecretScanningDelegatedBypassReviewer fixture =
                CommonCatalogFixtures.secretScanningDelegatedBypassReviewer();

        assertThat(GitHubSecretScanningDelegatedBypassReviewerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityAdvisoryEpssIsCopied() {
        final GitHubSecurityAdvisoryEpss fixture = CommonCatalogFixtures.securityAdvisoryEpss();

        assertThat(GitHubSecurityAdvisoryEpssBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityAndAnalysisIsCopied() {
        final GitHubSecurityAndAnalysis fixture = CommonCatalogFixtures.securityAndAnalysis();

        assertThat(GitHubSecurityAndAnalysisBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSecurityAndAnalysisStatusIsCopied() {
        final GitHubSecurityAndAnalysisStatus fixture = CommonCatalogFixtures.securityAndAnalysisStatus();

        assertThat(GitHubSecurityAndAnalysisStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSimpleCommitIsCopied() {
        final GitHubSimpleCommit fixture = CommonCatalogFixtures.simpleCommit();

        assertThat(GitHubSimpleCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSimpleCommitPersonIsCopied() {
        final GitHubSimpleCommitPerson fixture = CommonCatalogFixtures.simpleCommitPerson();

        assertThat(GitHubSimpleCommitPersonBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSimpleRepositoryIsCopied() {
        final GitHubSimpleRepository fixture = CommonCatalogFixtures.simpleRepository();

        assertThat(GitHubSimpleRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSimpleUserIsCopied() {
        final GitHubSimpleUser fixture = CommonCatalogFixtures.simpleUser();

        assertThat(GitHubSimpleUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSubIssuesSummaryIsCopied() {
        final GitHubSubIssuesSummary fixture = CommonCatalogFixtures.subIssuesSummary();

        assertThat(GitHubSubIssuesSummaryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTeamIsCopied() {
        final GitHubTeam fixture = CommonCatalogFixtures.team();

        assertThat(GitHubTeamBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTeamOrganizationPlanIsCopied() {
        final GitHubTeamOrganizationPlan fixture = CommonCatalogFixtures.teamOrganizationPlan();

        assertThat(GitHubTeamOrganizationPlanBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTeamSimpleIsCopied() {
        final GitHubTeamSimple fixture = CommonCatalogFixtures.teamSimple();

        assertThat(GitHubTeamSimpleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateWebhookConfigForRepoPayloadIsCopied() {
        final GitHubUpdateWebhookConfigForRepoPayload fixture =
                CommonCatalogFixtures.updateWebhookConfigForRepoPayload();

        assertThat(GitHubUpdateWebhookConfigForRepoPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVerificationIsCopied() {
        final GitHubVerification fixture = CommonCatalogFixtures.verification();

        assertThat(GitHubVerificationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookConfigIsCopied() {
        final GitHubWebhookConfig fixture = CommonCatalogFixtures.webhookConfig();

        assertThat(GitHubWebhookConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
