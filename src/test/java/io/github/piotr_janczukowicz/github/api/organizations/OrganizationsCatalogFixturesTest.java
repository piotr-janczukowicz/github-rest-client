package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class OrganizationsCatalogFixturesTest {

    @Test
    void apiInsightsRouteStat_shouldEqualItsBuilderCopy() {
        final GitHubApiInsightsRouteStat fixture = OrganizationsCatalogFixtures.apiInsightsRouteStat();

        assertThat(GitHubApiInsightsRouteStatBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void apiInsightsRouteStatsFilter_shouldEqualItsBuilderCopy() {
        final GitHubApiInsightsRouteStatsFilter fixture = OrganizationsCatalogFixtures.apiInsightsRouteStatsFilter();

        assertThat(GitHubApiInsightsRouteStatsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void apiInsightsSubjectStat_shouldEqualItsBuilderCopy() {
        final GitHubApiInsightsSubjectStat fixture = OrganizationsCatalogFixtures.apiInsightsSubjectStat();

        assertThat(GitHubApiInsightsSubjectStatBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void apiInsightsSubjectStatsFilter_shouldEqualItsBuilderCopy() {
        final GitHubApiInsightsSubjectStatsFilter fixture =
                OrganizationsCatalogFixtures.apiInsightsSubjectStatsFilter();

        assertThat(GitHubApiInsightsSubjectStatsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void apiInsightsSummaryStats_shouldEqualItsBuilderCopy() {
        final GitHubApiInsightsSummaryStats fixture = OrganizationsCatalogFixtures.apiInsightsSummaryStats();

        assertThat(GitHubApiInsightsSummaryStatsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void apiInsightsTimeStat_shouldEqualItsBuilderCopy() {
        final GitHubApiInsightsTimeStat fixture = OrganizationsCatalogFixtures.apiInsightsTimeStat();

        assertThat(GitHubApiInsightsTimeStatBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void apiInsightsTimeStatsFilter_shouldEqualItsBuilderCopy() {
        final GitHubApiInsightsTimeStatsFilter fixture = OrganizationsCatalogFixtures.apiInsightsTimeStatsFilter();

        assertThat(GitHubApiInsightsTimeStatsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void apiInsightsTimeWindowFilter_shouldEqualItsBuilderCopy() {
        final GitHubApiInsightsTimeWindowFilter fixture = OrganizationsCatalogFixtures.apiInsightsTimeWindowFilter();

        assertThat(GitHubApiInsightsTimeWindowFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void apiInsightsUserStat_shouldEqualItsBuilderCopy() {
        final GitHubApiInsightsUserStat fixture = OrganizationsCatalogFixtures.apiInsightsUserStat();

        assertThat(GitHubApiInsightsUserStatBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void apiInsightsUserStatsFilter_shouldEqualItsBuilderCopy() {
        final GitHubApiInsightsUserStatsFilter fixture = OrganizationsCatalogFixtures.apiInsightsUserStatsFilter();

        assertThat(GitHubApiInsightsUserStatsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void artifactClusterDeploymentRecordsJob_shouldEqualItsBuilderCopy() {
        final GitHubArtifactClusterDeploymentRecordsJob fixture =
                OrganizationsCatalogFixtures.artifactClusterDeploymentRecordsJob();

        assertThat(GitHubArtifactClusterDeploymentRecordsJobBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void artifactClusterDeploymentRecordsJobStatus_shouldEqualItsBuilderCopy() {
        final GitHubArtifactClusterDeploymentRecordsJobStatus fixture =
                OrganizationsCatalogFixtures.artifactClusterDeploymentRecordsJobStatus();

        assertThat(GitHubArtifactClusterDeploymentRecordsJobStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void artifactCreatedDeploymentRecords_shouldEqualItsBuilderCopy() {
        final GitHubArtifactCreatedDeploymentRecords fixture =
                OrganizationsCatalogFixtures.artifactCreatedDeploymentRecords();

        assertThat(GitHubArtifactCreatedDeploymentRecordsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void artifactDeploymentError_shouldEqualItsBuilderCopy() {
        final GitHubArtifactDeploymentError fixture = OrganizationsCatalogFixtures.artifactDeploymentError();

        assertThat(GitHubArtifactDeploymentErrorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void artifactDeploymentErrorDeployment_shouldEqualItsBuilderCopy() {
        final GitHubArtifactDeploymentErrorDeployment fixture =
                OrganizationsCatalogFixtures.artifactDeploymentErrorDeployment();

        assertThat(GitHubArtifactDeploymentErrorDeploymentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void artifactDeploymentRecord_shouldEqualItsBuilderCopy() {
        final GitHubArtifactDeploymentRecord fixture = OrganizationsCatalogFixtures.artifactDeploymentRecord();

        assertThat(GitHubArtifactDeploymentRecordBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void artifactDeploymentRecordsPage_shouldEqualItsBuilderCopy() {
        final GitHubArtifactDeploymentRecordsPage fixture =
                OrganizationsCatalogFixtures.artifactDeploymentRecordsPage();

        assertThat(GitHubArtifactDeploymentRecordsPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void artifactListedDeploymentRecords_shouldEqualItsBuilderCopy() {
        final GitHubArtifactListedDeploymentRecords fixture =
                OrganizationsCatalogFixtures.artifactListedDeploymentRecords();

        assertThat(GitHubArtifactListedDeploymentRecordsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void artifactListedStorageRecords_shouldEqualItsBuilderCopy() {
        final GitHubArtifactListedStorageRecords fixture = OrganizationsCatalogFixtures.artifactListedStorageRecords();

        assertThat(GitHubArtifactListedStorageRecordsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void artifactListedStorageRecordsStorageRecord_shouldEqualItsBuilderCopy() {
        final GitHubArtifactListedStorageRecordsStorageRecord fixture =
                OrganizationsCatalogFixtures.artifactListedStorageRecordsStorageRecord();

        assertThat(GitHubArtifactListedStorageRecordsStorageRecordBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void artifactStorageRecord_shouldEqualItsBuilderCopy() {
        final GitHubArtifactStorageRecord fixture = OrganizationsCatalogFixtures.artifactStorageRecord();

        assertThat(GitHubArtifactStorageRecordBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void artifactStorageRecordsPage_shouldEqualItsBuilderCopy() {
        final GitHubArtifactStorageRecordsPage fixture = OrganizationsCatalogFixtures.artifactStorageRecordsPage();

        assertThat(GitHubArtifactStorageRecordsPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void attestationRepository_shouldEqualItsBuilderCopy() {
        final GitHubAttestationRepository fixture = OrganizationsCatalogFixtures.attestationRepository();

        assertThat(GitHubAttestationRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void clusterDeploymentRecordItem_shouldEqualItsBuilderCopy() {
        final GitHubClusterDeploymentRecordItem fixture = OrganizationsCatalogFixtures.clusterDeploymentRecordItem();

        assertThat(GitHubClusterDeploymentRecordItemBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void convertMemberToOutsideCollaboratorPayload_shouldEqualItsBuilderCopy() {
        final GitHubConvertMemberToOutsideCollaboratorPayload fixture =
                OrganizationsCatalogFixtures.convertMemberToOutsideCollaboratorPayload();

        assertThat(GitHubConvertMemberToOutsideCollaboratorPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createArtifactDeploymentRecordPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateArtifactDeploymentRecordPayload fixture =
                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload();

        assertThat(GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createArtifactStorageRecordPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateArtifactStorageRecordPayload fixture =
                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload();

        assertThat(GitHubCreateArtifactStorageRecordPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createClusterDeploymentRecordsJobPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateClusterDeploymentRecordsJobPayload fixture =
                OrganizationsCatalogFixtures.createClusterDeploymentRecordsJobPayload();

        assertThat(GitHubCreateClusterDeploymentRecordsJobPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createCustomOrganizationRolePayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateCustomOrganizationRolePayload fixture =
                OrganizationsCatalogFixtures.createCustomOrganizationRolePayload();

        assertThat(GitHubCreateCustomOrganizationRolePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createCustomRepoRolePayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateCustomRepoRolePayload fixture = OrganizationsCatalogFixtures.createCustomRepoRolePayload();

        assertThat(GitHubCreateCustomRepoRolePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createCustomRolePayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateCustomRolePayload fixture = OrganizationsCatalogFixtures.createCustomRolePayload();

        assertThat(GitHubCreateCustomRolePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createIssueFieldOption_shouldEqualItsBuilderCopy() {
        final GitHubCreateIssueFieldOption fixture = OrganizationsCatalogFixtures.createIssueFieldOption();

        assertThat(GitHubCreateIssueFieldOptionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createIssueFieldPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateIssueFieldPayload fixture = OrganizationsCatalogFixtures.createIssueFieldPayload();

        assertThat(GitHubCreateIssueFieldPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createNetworkConfigurationPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateNetworkConfigurationPayload fixture =
                OrganizationsCatalogFixtures.createNetworkConfigurationPayload();

        assertThat(GitHubCreateNetworkConfigurationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrUpdateOrganizationDefinitionsPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrUpdateOrganizationDefinitionsPayload fixture =
                OrganizationsCatalogFixtures.createOrUpdateOrganizationDefinitionsPayload();

        assertThat(GitHubCreateOrUpdateOrganizationDefinitionsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrUpdateOrganizationValuesPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrUpdateOrganizationValuesPayload fixture =
                OrganizationsCatalogFixtures.createOrUpdateOrganizationValuesPayload();

        assertThat(GitHubCreateOrUpdateOrganizationValuesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrgRulesetPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrgRulesetPayload fixture = OrganizationsCatalogFixtures.createOrgRulesetPayload();

        assertThat(GitHubCreateOrgRulesetPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrgWebhookConfig_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrgWebhookConfig fixture = OrganizationsCatalogFixtures.createOrgWebhookConfig();

        assertThat(GitHubCreateOrgWebhookConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createOrgWebhookPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrgWebhookPayload fixture = OrganizationsCatalogFixtures.createOrgWebhookPayload();

        assertThat(GitHubCreateOrgWebhookPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrganizationInvitationPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrganizationInvitationPayload fixture =
                OrganizationsCatalogFixtures.createOrganizationInvitationPayload();

        assertThat(GitHubCreateOrganizationInvitationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void credentialAuthorization_shouldEqualItsBuilderCopy() {
        final GitHubCredentialAuthorization fixture = OrganizationsCatalogFixtures.credentialAuthorization();

        assertThat(GitHubCredentialAuthorizationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void customPropertiesForOrgsCreateOrUpdateValuesPayload_shouldEqualItsBuilderCopy() {
        final GitHubCustomPropertiesForOrgsCreateOrUpdateValuesPayload fixture =
                OrganizationsCatalogFixtures.customPropertiesForOrgsCreateOrUpdateValuesPayload();

        assertThat(GitHubCustomPropertiesForOrgsCreateOrUpdateValuesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enableOrganizationSecurityProductPayload_shouldEqualItsBuilderCopy() {
        final GitHubEnableOrganizationSecurityProductPayload fixture =
                OrganizationsCatalogFixtures.enableOrganizationSecurityProductPayload();

        assertThat(GitHubEnableOrganizationSecurityProductPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void externalPropertiesCreateOrUpdatePropertyValuesPayload_shouldEqualItsBuilderCopy() {
        final GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayload fixture =
                OrganizationsCatalogFixtures.externalPropertiesCreateOrUpdatePropertyValuesPayload();

        assertThat(GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void externalPropertiesCreateOrUpdateValuesPayload_shouldEqualItsBuilderCopy() {
        final GitHubExternalPropertiesCreateOrUpdateValuesPayload fixture =
                OrganizationsCatalogFixtures.externalPropertiesCreateOrUpdateValuesPayload();

        assertThat(GitHubExternalPropertiesCreateOrUpdateValuesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void externalPropertiesRegisterInstallationPayload_shouldEqualItsBuilderCopy() {
        final GitHubExternalPropertiesRegisterInstallationPayload fixture =
                OrganizationsCatalogFixtures.externalPropertiesRegisterInstallationPayload();

        assertThat(GitHubExternalPropertiesRegisterInstallationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void externalProperty_shouldEqualItsBuilderCopy() {
        final GitHubExternalProperty fixture = OrganizationsCatalogFixtures.externalProperty();

        assertThat(GitHubExternalPropertyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getAuditLogFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetAuditLogFilter fixture = OrganizationsCatalogFixtures.getAuditLogFilter();

        assertThat(GitHubGetAuditLogFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getOrgRuleSuiteFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetOrgRuleSuiteFilter fixture = OrganizationsCatalogFixtures.getOrgRuleSuiteFilter();

        assertThat(GitHubGetOrgRuleSuiteFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void immutableReleasesOrganizationSettings_shouldEqualItsBuilderCopy() {
        final GitHubImmutableReleasesOrganizationSettings fixture =
                OrganizationsCatalogFixtures.immutableReleasesOrganizationSettings();

        assertThat(GitHubImmutableReleasesOrganizationSettingsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void immutableReleasesSelectedRepositoriesPage_shouldEqualItsBuilderCopy() {
        final GitHubImmutableReleasesSelectedRepositoriesPage fixture =
                OrganizationsCatalogFixtures.immutableReleasesSelectedRepositoriesPage();

        assertThat(GitHubImmutableReleasesSelectedRepositoriesPageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void issueField_shouldEqualItsBuilderCopy() {
        final GitHubIssueField fixture = OrganizationsCatalogFixtures.issueField();

        assertThat(GitHubIssueFieldBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueFieldOption_shouldEqualItsBuilderCopy() {
        final GitHubIssueFieldOption fixture = OrganizationsCatalogFixtures.issueFieldOption();

        assertThat(GitHubIssueFieldOptionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listCustomRepoRolesResponse_shouldEqualItsBuilderCopy() {
        final GitHubListCustomRepoRolesResponse fixture = OrganizationsCatalogFixtures.listCustomRepoRolesResponse();

        assertThat(GitHubListCustomRepoRolesResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listOrgRuleSuitesFilter_shouldEqualItsBuilderCopy() {
        final GitHubListOrgRuleSuitesFilter fixture = OrganizationsCatalogFixtures.listOrgRuleSuitesFilter();

        assertThat(GitHubListOrgRuleSuitesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listOrgRulesetsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListOrgRulesetsFilter fixture = OrganizationsCatalogFixtures.listOrgRulesetsFilter();

        assertThat(GitHubListOrgRulesetsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listPushBypassRequestsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListPushBypassRequestsFilter fixture = OrganizationsCatalogFixtures.listPushBypassRequestsFilter();

        assertThat(GitHubListPushBypassRequestsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listSamlSsoAuthorizationsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListSamlSsoAuthorizationsFilter fixture =
                OrganizationsCatalogFixtures.listSamlSsoAuthorizationsFilter();

        assertThat(GitHubListSamlSsoAuthorizationsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void networkConfigurationsPage_shouldEqualItsBuilderCopy() {
        final GitHubNetworkConfigurationsPage fixture = OrganizationsCatalogFixtures.networkConfigurationsPage();

        assertThat(GitHubNetworkConfigurationsPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void orgHook_shouldEqualItsBuilderCopy() {
        final GitHubOrgHook fixture = OrganizationsCatalogFixtures.orgHook();

        assertThat(GitHubOrgHookBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void orgHookConfig_shouldEqualItsBuilderCopy() {
        final GitHubOrgHookConfig fixture = OrganizationsCatalogFixtures.orgHookConfig();

        assertThat(GitHubOrgHookConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void orgMembership_shouldEqualItsBuilderCopy() {
        final GitHubOrgMembership fixture = OrganizationsCatalogFixtures.orgMembership();

        assertThat(GitHubOrgMembershipBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void orgMembershipPermissions_shouldEqualItsBuilderCopy() {
        final GitHubOrgMembershipPermissions fixture = OrganizationsCatalogFixtures.orgMembershipPermissions();

        assertThat(GitHubOrgMembershipPermissionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void orgRepoCustomPropertyValues_shouldEqualItsBuilderCopy() {
        final GitHubOrgRepoCustomPropertyValues fixture = OrganizationsCatalogFixtures.orgRepoCustomPropertyValues();

        assertThat(GitHubOrgRepoCustomPropertyValuesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationCustomRepositoryRole_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationCustomRepositoryRole fixture =
                OrganizationsCatalogFixtures.organizationCustomRepositoryRole();

        assertThat(GitHubOrganizationCustomRepositoryRoleBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationExternalPropertyInstallation_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationExternalPropertyInstallation fixture =
                OrganizationsCatalogFixtures.organizationExternalPropertyInstallation();

        assertThat(GitHubOrganizationExternalPropertyInstallationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationExternalPropertyInstallationInstallation_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationExternalPropertyInstallationInstallation fixture =
                OrganizationsCatalogFixtures.organizationExternalPropertyInstallationInstallation();

        assertThat(GitHubOrganizationExternalPropertyInstallationInstallationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationFineGrainedPermission_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationFineGrainedPermission fixture =
                OrganizationsCatalogFixtures.organizationFineGrainedPermission();

        assertThat(GitHubOrganizationFineGrainedPermissionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationFull_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationFull fixture = OrganizationsCatalogFixtures.organizationFull();

        assertThat(GitHubOrganizationFullBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void organizationInstallationsPage_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationInstallationsPage fixture =
                OrganizationsCatalogFixtures.organizationInstallationsPage();

        assertThat(GitHubOrganizationInstallationsPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationPatGrant_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationPatGrant fixture = OrganizationsCatalogFixtures.organizationPatGrant();

        assertThat(GitHubOrganizationPatGrantBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void organizationPatGrantRequest_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationPatGrantRequest fixture = OrganizationsCatalogFixtures.organizationPatGrantRequest();

        assertThat(GitHubOrganizationPatGrantRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationPatPermissions_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationPatPermissions fixture = OrganizationsCatalogFixtures.organizationPatPermissions();

        assertThat(GitHubOrganizationPatPermissionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationRole_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationRole fixture = OrganizationsCatalogFixtures.organizationRole();

        assertThat(GitHubOrganizationRoleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void organizationRolesPage_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationRolesPage fixture = OrganizationsCatalogFixtures.organizationRolesPage();

        assertThat(GitHubOrganizationRolesPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void organizationsAuthenticatedMembershipsFilter_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationsAuthenticatedMembershipsFilter fixture =
                OrganizationsCatalogFixtures.organizationsAuthenticatedMembershipsFilter();

        assertThat(GitHubOrganizationsAuthenticatedMembershipsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationsCustomPropertyValuesFilter_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationsCustomPropertyValuesFilter fixture =
                OrganizationsCatalogFixtures.organizationsCustomPropertyValuesFilter();

        assertThat(GitHubOrganizationsCustomPropertyValuesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationsMembersFilter_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationsMembersFilter fixture = OrganizationsCatalogFixtures.organizationsMembersFilter();

        assertThat(GitHubOrganizationsMembersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationsOutsideCollaboratorsFilter_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationsOutsideCollaboratorsFilter fixture =
                OrganizationsCatalogFixtures.organizationsOutsideCollaboratorsFilter();

        assertThat(GitHubOrganizationsOutsideCollaboratorsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationsPendingInvitationsFilter_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationsPendingInvitationsFilter fixture =
                OrganizationsCatalogFixtures.organizationsPendingInvitationsFilter();

        assertThat(GitHubOrganizationsPendingInvitationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationsPersonalAccessTokensFilter_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationsPersonalAccessTokensFilter fixture =
                OrganizationsCatalogFixtures.organizationsPersonalAccessTokensFilter();

        assertThat(GitHubOrganizationsPersonalAccessTokensFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void patchCustomOrganizationRolePayload_shouldEqualItsBuilderCopy() {
        final GitHubPatchCustomOrganizationRolePayload fixture =
                OrganizationsCatalogFixtures.patchCustomOrganizationRolePayload();

        assertThat(GitHubPatchCustomOrganizationRolePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryExternalPropertyPayload_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryExternalPropertyPayload fixture =
                OrganizationsCatalogFixtures.repositoryExternalPropertyPayload();

        assertThat(GitHubRepositoryExternalPropertyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryFineGrainedPermission_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryFineGrainedPermission fixture =
                OrganizationsCatalogFixtures.repositoryFineGrainedPermission();

        assertThat(GitHubRepositoryFineGrainedPermissionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void reviewPatGrantRequestPayload_shouldEqualItsBuilderCopy() {
        final GitHubReviewPatGrantRequestPayload fixture = OrganizationsCatalogFixtures.reviewPatGrantRequestPayload();

        assertThat(GitHubReviewPatGrantRequestPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void reviewPatGrantRequestsInBulkPayload_shouldEqualItsBuilderCopy() {
        final GitHubReviewPatGrantRequestsInBulkPayload fixture =
                OrganizationsCatalogFixtures.reviewPatGrantRequestsInBulkPayload();

        assertThat(GitHubReviewPatGrantRequestsInBulkPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void revokeAllCredentialAuthorizationsResponse_shouldEqualItsBuilderCopy() {
        final GitHubRevokeAllCredentialAuthorizationsResponse fixture =
                OrganizationsCatalogFixtures.revokeAllCredentialAuthorizationsResponse();

        assertThat(GitHubRevokeAllCredentialAuthorizationsResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void revokeCredentialAuthorizationsForUserResponse_shouldEqualItsBuilderCopy() {
        final GitHubRevokeCredentialAuthorizationsForUserResponse fixture =
                OrganizationsCatalogFixtures.revokeCredentialAuthorizationsForUserResponse();

        assertThat(GitHubRevokeCredentialAuthorizationsForUserResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void revokeCredentialTypeForUserPayload_shouldEqualItsBuilderCopy() {
        final GitHubRevokeCredentialTypeForUserPayload fixture =
                OrganizationsCatalogFixtures.revokeCredentialTypeForUserPayload();

        assertThat(GitHubRevokeCredentialTypeForUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void revokeCredentialTypeForUserResponse_shouldEqualItsBuilderCopy() {
        final GitHubRevokeCredentialTypeForUserResponse fixture =
                OrganizationsCatalogFixtures.revokeCredentialTypeForUserResponse();

        assertThat(GitHubRevokeCredentialTypeForUserResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void revokeCredentialTypePayload_shouldEqualItsBuilderCopy() {
        final GitHubRevokeCredentialTypePayload fixture = OrganizationsCatalogFixtures.revokeCredentialTypePayload();

        assertThat(GitHubRevokeCredentialTypePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void revokeCredentialTypeResponse_shouldEqualItsBuilderCopy() {
        final GitHubRevokeCredentialTypeResponse fixture = OrganizationsCatalogFixtures.revokeCredentialTypeResponse();

        assertThat(GitHubRevokeCredentialTypeResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void setClusterDeploymentRecordsPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetClusterDeploymentRecordsPayload fixture =
                OrganizationsCatalogFixtures.setClusterDeploymentRecordsPayload();

        assertThat(GitHubSetClusterDeploymentRecordsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setImmutableReleasesSelectedRepositoriesPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetImmutableReleasesSelectedRepositoriesPayload fixture =
                OrganizationsCatalogFixtures.setImmutableReleasesSelectedRepositoriesPayload();

        assertThat(GitHubSetImmutableReleasesSelectedRepositoriesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setImmutableReleasesSettingsPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetImmutableReleasesSettingsPayload fixture =
                OrganizationsCatalogFixtures.setImmutableReleasesSettingsPayload();

        assertThat(GitHubSetImmutableReleasesSettingsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setOrganizationMembershipPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetOrganizationMembershipPayload fixture =
                OrganizationsCatalogFixtures.setOrganizationMembershipPayload();

        assertThat(GitHubSetOrganizationMembershipPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void teamRoleAssignment_shouldEqualItsBuilderCopy() {
        final GitHubTeamRoleAssignment fixture = OrganizationsCatalogFixtures.teamRoleAssignment();

        assertThat(GitHubTeamRoleAssignmentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateAuthenticatedOrganizationMembershipPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateAuthenticatedOrganizationMembershipPayload fixture =
                OrganizationsCatalogFixtures.updateAuthenticatedOrganizationMembershipPayload();

        assertThat(GitHubUpdateAuthenticatedOrganizationMembershipPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateCustomRepoRolePayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateCustomRepoRolePayload fixture = OrganizationsCatalogFixtures.updateCustomRepoRolePayload();

        assertThat(GitHubUpdateCustomRepoRolePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateCustomRolePayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateCustomRolePayload fixture = OrganizationsCatalogFixtures.updateCustomRolePayload();

        assertThat(GitHubUpdateCustomRolePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateIssueFieldOption_shouldEqualItsBuilderCopy() {
        final GitHubUpdateIssueFieldOption fixture = OrganizationsCatalogFixtures.updateIssueFieldOption();

        assertThat(GitHubUpdateIssueFieldOptionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateIssueFieldPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateIssueFieldPayload fixture = OrganizationsCatalogFixtures.updateIssueFieldPayload();

        assertThat(GitHubUpdateIssueFieldPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateNetworkConfigurationPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateNetworkConfigurationPayload fixture =
                OrganizationsCatalogFixtures.updateNetworkConfigurationPayload();

        assertThat(GitHubUpdateNetworkConfigurationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateOrgRulesetPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateOrgRulesetPayload fixture = OrganizationsCatalogFixtures.updateOrgRulesetPayload();

        assertThat(GitHubUpdateOrgRulesetPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateOrgWebhookConfig_shouldEqualItsBuilderCopy() {
        final GitHubUpdateOrgWebhookConfig fixture = OrganizationsCatalogFixtures.updateOrgWebhookConfig();

        assertThat(GitHubUpdateOrgWebhookConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateOrgWebhookPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateOrgWebhookPayload fixture = OrganizationsCatalogFixtures.updateOrgWebhookPayload();

        assertThat(GitHubUpdateOrgWebhookPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateOrganizationPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateOrganizationPayload fixture = OrganizationsCatalogFixtures.updateOrganizationPayload();

        assertThat(GitHubUpdateOrganizationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updatePatAccessPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdatePatAccessPayload fixture = OrganizationsCatalogFixtures.updatePatAccessPayload();

        assertThat(GitHubUpdatePatAccessPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updatePatAccessesPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdatePatAccessesPayload fixture = OrganizationsCatalogFixtures.updatePatAccessesPayload();

        assertThat(GitHubUpdatePatAccessesPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void userRoleAssignment_shouldEqualItsBuilderCopy() {
        final GitHubUserRoleAssignment fixture = OrganizationsCatalogFixtures.userRoleAssignment();

        assertThat(GitHubUserRoleAssignmentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
