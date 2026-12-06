package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class OrganizationsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenApiInsightsRouteStatIsCopied() {
        final GitHubApiInsightsRouteStat fixture = OrganizationsCatalogFixtures.apiInsightsRouteStat();

        assertThat(GitHubApiInsightsRouteStatBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApiInsightsRouteStatsFilterIsCopied() {
        final GitHubApiInsightsRouteStatsFilter fixture = OrganizationsCatalogFixtures.apiInsightsRouteStatsFilter();

        assertThat(GitHubApiInsightsRouteStatsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApiInsightsSubjectStatIsCopied() {
        final GitHubApiInsightsSubjectStat fixture = OrganizationsCatalogFixtures.apiInsightsSubjectStat();

        assertThat(GitHubApiInsightsSubjectStatBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApiInsightsSubjectStatsFilterIsCopied() {
        final GitHubApiInsightsSubjectStatsFilter fixture =
                OrganizationsCatalogFixtures.apiInsightsSubjectStatsFilter();

        assertThat(GitHubApiInsightsSubjectStatsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApiInsightsSummaryStatsIsCopied() {
        final GitHubApiInsightsSummaryStats fixture = OrganizationsCatalogFixtures.apiInsightsSummaryStats();

        assertThat(GitHubApiInsightsSummaryStatsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApiInsightsTimeStatIsCopied() {
        final GitHubApiInsightsTimeStat fixture = OrganizationsCatalogFixtures.apiInsightsTimeStat();

        assertThat(GitHubApiInsightsTimeStatBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApiInsightsTimeStatsFilterIsCopied() {
        final GitHubApiInsightsTimeStatsFilter fixture = OrganizationsCatalogFixtures.apiInsightsTimeStatsFilter();

        assertThat(GitHubApiInsightsTimeStatsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApiInsightsTimeWindowFilterIsCopied() {
        final GitHubApiInsightsTimeWindowFilter fixture = OrganizationsCatalogFixtures.apiInsightsTimeWindowFilter();

        assertThat(GitHubApiInsightsTimeWindowFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApiInsightsUserStatIsCopied() {
        final GitHubApiInsightsUserStat fixture = OrganizationsCatalogFixtures.apiInsightsUserStat();

        assertThat(GitHubApiInsightsUserStatBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApiInsightsUserStatsFilterIsCopied() {
        final GitHubApiInsightsUserStatsFilter fixture = OrganizationsCatalogFixtures.apiInsightsUserStatsFilter();

        assertThat(GitHubApiInsightsUserStatsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactClusterDeploymentRecordsJobIsCopied() {
        final GitHubArtifactClusterDeploymentRecordsJob fixture =
                OrganizationsCatalogFixtures.artifactClusterDeploymentRecordsJob();

        assertThat(GitHubArtifactClusterDeploymentRecordsJobBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactClusterDeploymentRecordsJobStatusIsCopied() {
        final GitHubArtifactClusterDeploymentRecordsJobStatus fixture =
                OrganizationsCatalogFixtures.artifactClusterDeploymentRecordsJobStatus();

        assertThat(GitHubArtifactClusterDeploymentRecordsJobStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactCreatedDeploymentRecordsIsCopied() {
        final GitHubArtifactCreatedDeploymentRecords fixture =
                OrganizationsCatalogFixtures.artifactCreatedDeploymentRecords();

        assertThat(GitHubArtifactCreatedDeploymentRecordsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactDeploymentErrorIsCopied() {
        final GitHubArtifactDeploymentError fixture = OrganizationsCatalogFixtures.artifactDeploymentError();

        assertThat(GitHubArtifactDeploymentErrorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactDeploymentErrorDeploymentIsCopied() {
        final GitHubArtifactDeploymentErrorDeployment fixture =
                OrganizationsCatalogFixtures.artifactDeploymentErrorDeployment();

        assertThat(GitHubArtifactDeploymentErrorDeploymentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactDeploymentRecordIsCopied() {
        final GitHubArtifactDeploymentRecord fixture = OrganizationsCatalogFixtures.artifactDeploymentRecord();

        assertThat(GitHubArtifactDeploymentRecordBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactDeploymentRecordsPageIsCopied() {
        final GitHubArtifactDeploymentRecordsPage fixture =
                OrganizationsCatalogFixtures.artifactDeploymentRecordsPage();

        assertThat(GitHubArtifactDeploymentRecordsPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactListedDeploymentRecordsIsCopied() {
        final GitHubArtifactListedDeploymentRecords fixture =
                OrganizationsCatalogFixtures.artifactListedDeploymentRecords();

        assertThat(GitHubArtifactListedDeploymentRecordsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactListedStorageRecordsIsCopied() {
        final GitHubArtifactListedStorageRecords fixture = OrganizationsCatalogFixtures.artifactListedStorageRecords();

        assertThat(GitHubArtifactListedStorageRecordsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactListedStorageRecordsStorageRecordIsCopied() {
        final GitHubArtifactListedStorageRecordsStorageRecord fixture =
                OrganizationsCatalogFixtures.artifactListedStorageRecordsStorageRecord();

        assertThat(GitHubArtifactListedStorageRecordsStorageRecordBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactStorageRecordIsCopied() {
        final GitHubArtifactStorageRecord fixture = OrganizationsCatalogFixtures.artifactStorageRecord();

        assertThat(GitHubArtifactStorageRecordBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactStorageRecordsPageIsCopied() {
        final GitHubArtifactStorageRecordsPage fixture = OrganizationsCatalogFixtures.artifactStorageRecordsPage();

        assertThat(GitHubArtifactStorageRecordsPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAttestationRepositoryIsCopied() {
        final GitHubAttestationRepository fixture = OrganizationsCatalogFixtures.attestationRepository();

        assertThat(GitHubAttestationRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenClusterDeploymentRecordItemIsCopied() {
        final GitHubClusterDeploymentRecordItem fixture = OrganizationsCatalogFixtures.clusterDeploymentRecordItem();

        assertThat(GitHubClusterDeploymentRecordItemBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenConvertMemberToOutsideCollaboratorPayloadIsCopied() {
        final GitHubConvertMemberToOutsideCollaboratorPayload fixture =
                OrganizationsCatalogFixtures.convertMemberToOutsideCollaboratorPayload();

        assertThat(GitHubConvertMemberToOutsideCollaboratorPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateArtifactDeploymentRecordPayloadIsCopied() {
        final GitHubCreateArtifactDeploymentRecordPayload fixture =
                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload();

        assertThat(GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateArtifactStorageRecordPayloadIsCopied() {
        final GitHubCreateArtifactStorageRecordPayload fixture =
                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload();

        assertThat(GitHubCreateArtifactStorageRecordPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateClusterDeploymentRecordsJobPayloadIsCopied() {
        final GitHubCreateClusterDeploymentRecordsJobPayload fixture =
                OrganizationsCatalogFixtures.createClusterDeploymentRecordsJobPayload();

        assertThat(GitHubCreateClusterDeploymentRecordsJobPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCustomOrganizationRolePayloadIsCopied() {
        final GitHubCreateCustomOrganizationRolePayload fixture =
                OrganizationsCatalogFixtures.createCustomOrganizationRolePayload();

        assertThat(GitHubCreateCustomOrganizationRolePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCustomRepoRolePayloadIsCopied() {
        final GitHubCreateCustomRepoRolePayload fixture = OrganizationsCatalogFixtures.createCustomRepoRolePayload();

        assertThat(GitHubCreateCustomRepoRolePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCustomRolePayloadIsCopied() {
        final GitHubCreateCustomRolePayload fixture = OrganizationsCatalogFixtures.createCustomRolePayload();

        assertThat(GitHubCreateCustomRolePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateIssueFieldOptionIsCopied() {
        final GitHubCreateIssueFieldOption fixture = OrganizationsCatalogFixtures.createIssueFieldOption();

        assertThat(GitHubCreateIssueFieldOptionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateIssueFieldPayloadIsCopied() {
        final GitHubCreateIssueFieldPayload fixture = OrganizationsCatalogFixtures.createIssueFieldPayload();

        assertThat(GitHubCreateIssueFieldPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateNetworkConfigurationPayloadIsCopied() {
        final GitHubCreateNetworkConfigurationPayload fixture =
                OrganizationsCatalogFixtures.createNetworkConfigurationPayload();

        assertThat(GitHubCreateNetworkConfigurationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrUpdateOrganizationDefinitionsPayloadIsCopied() {
        final GitHubCreateOrUpdateOrganizationDefinitionsPayload fixture =
                OrganizationsCatalogFixtures.createOrUpdateOrganizationDefinitionsPayload();

        assertThat(GitHubCreateOrUpdateOrganizationDefinitionsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrUpdateOrganizationValuesPayloadIsCopied() {
        final GitHubCreateOrUpdateOrganizationValuesPayload fixture =
                OrganizationsCatalogFixtures.createOrUpdateOrganizationValuesPayload();

        assertThat(GitHubCreateOrUpdateOrganizationValuesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrgRulesetPayloadIsCopied() {
        final GitHubCreateOrgRulesetPayload fixture = OrganizationsCatalogFixtures.createOrgRulesetPayload();

        assertThat(GitHubCreateOrgRulesetPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrgWebhookConfigIsCopied() {
        final GitHubCreateOrgWebhookConfig fixture = OrganizationsCatalogFixtures.createOrgWebhookConfig();

        assertThat(GitHubCreateOrgWebhookConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrgWebhookPayloadIsCopied() {
        final GitHubCreateOrgWebhookPayload fixture = OrganizationsCatalogFixtures.createOrgWebhookPayload();

        assertThat(GitHubCreateOrgWebhookPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrganizationInvitationPayloadIsCopied() {
        final GitHubCreateOrganizationInvitationPayload fixture =
                OrganizationsCatalogFixtures.createOrganizationInvitationPayload();

        assertThat(GitHubCreateOrganizationInvitationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCredentialAuthorizationIsCopied() {
        final GitHubCredentialAuthorization fixture = OrganizationsCatalogFixtures.credentialAuthorization();

        assertThat(GitHubCredentialAuthorizationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCustomPropertiesForOrgsCreateOrUpdateValuesPayloadIsCopied() {
        final GitHubCustomPropertiesForOrgsCreateOrUpdateValuesPayload fixture =
                OrganizationsCatalogFixtures.customPropertiesForOrgsCreateOrUpdateValuesPayload();

        assertThat(GitHubCustomPropertiesForOrgsCreateOrUpdateValuesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnableOrganizationSecurityProductPayloadIsCopied() {
        final GitHubEnableOrganizationSecurityProductPayload fixture =
                OrganizationsCatalogFixtures.enableOrganizationSecurityProductPayload();

        assertThat(GitHubEnableOrganizationSecurityProductPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenExternalPropertiesCreateOrUpdatePropertyValuesPayloadIsCopied() {
        final GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayload fixture =
                OrganizationsCatalogFixtures.externalPropertiesCreateOrUpdatePropertyValuesPayload();

        assertThat(GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenExternalPropertiesCreateOrUpdateValuesPayloadIsCopied() {
        final GitHubExternalPropertiesCreateOrUpdateValuesPayload fixture =
                OrganizationsCatalogFixtures.externalPropertiesCreateOrUpdateValuesPayload();

        assertThat(GitHubExternalPropertiesCreateOrUpdateValuesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenExternalPropertiesRegisterInstallationPayloadIsCopied() {
        final GitHubExternalPropertiesRegisterInstallationPayload fixture =
                OrganizationsCatalogFixtures.externalPropertiesRegisterInstallationPayload();

        assertThat(GitHubExternalPropertiesRegisterInstallationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenExternalPropertyIsCopied() {
        final GitHubExternalProperty fixture = OrganizationsCatalogFixtures.externalProperty();

        assertThat(GitHubExternalPropertyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetAuditLogFilterIsCopied() {
        final GitHubGetAuditLogFilter fixture = OrganizationsCatalogFixtures.getAuditLogFilter();

        assertThat(GitHubGetAuditLogFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetOrgRuleSuiteFilterIsCopied() {
        final GitHubGetOrgRuleSuiteFilter fixture = OrganizationsCatalogFixtures.getOrgRuleSuiteFilter();

        assertThat(GitHubGetOrgRuleSuiteFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenImmutableReleasesOrganizationSettingsIsCopied() {
        final GitHubImmutableReleasesOrganizationSettings fixture =
                OrganizationsCatalogFixtures.immutableReleasesOrganizationSettings();

        assertThat(GitHubImmutableReleasesOrganizationSettingsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenImmutableReleasesSelectedRepositoriesPageIsCopied() {
        final GitHubImmutableReleasesSelectedRepositoriesPage fixture =
                OrganizationsCatalogFixtures.immutableReleasesSelectedRepositoriesPage();

        assertThat(GitHubImmutableReleasesSelectedRepositoriesPageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueFieldIsCopied() {
        final GitHubIssueField fixture = OrganizationsCatalogFixtures.issueField();

        assertThat(GitHubIssueFieldBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueFieldOptionIsCopied() {
        final GitHubIssueFieldOption fixture = OrganizationsCatalogFixtures.issueFieldOption();

        assertThat(GitHubIssueFieldOptionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListCustomRepoRolesResponseIsCopied() {
        final GitHubListCustomRepoRolesResponse fixture = OrganizationsCatalogFixtures.listCustomRepoRolesResponse();

        assertThat(GitHubListCustomRepoRolesResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListOrgRuleSuitesFilterIsCopied() {
        final GitHubListOrgRuleSuitesFilter fixture = OrganizationsCatalogFixtures.listOrgRuleSuitesFilter();

        assertThat(GitHubListOrgRuleSuitesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListOrgRulesetsFilterIsCopied() {
        final GitHubListOrgRulesetsFilter fixture = OrganizationsCatalogFixtures.listOrgRulesetsFilter();

        assertThat(GitHubListOrgRulesetsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListPushBypassRequestsFilterIsCopied() {
        final GitHubListPushBypassRequestsFilter fixture = OrganizationsCatalogFixtures.listPushBypassRequestsFilter();

        assertThat(GitHubListPushBypassRequestsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListSamlSsoAuthorizationsFilterIsCopied() {
        final GitHubListSamlSsoAuthorizationsFilter fixture =
                OrganizationsCatalogFixtures.listSamlSsoAuthorizationsFilter();

        assertThat(GitHubListSamlSsoAuthorizationsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNetworkConfigurationsPageIsCopied() {
        final GitHubNetworkConfigurationsPage fixture = OrganizationsCatalogFixtures.networkConfigurationsPage();

        assertThat(GitHubNetworkConfigurationsPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrgHookIsCopied() {
        final GitHubOrgHook fixture = OrganizationsCatalogFixtures.orgHook();

        assertThat(GitHubOrgHookBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrgHookConfigIsCopied() {
        final GitHubOrgHookConfig fixture = OrganizationsCatalogFixtures.orgHookConfig();

        assertThat(GitHubOrgHookConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrgMembershipIsCopied() {
        final GitHubOrgMembership fixture = OrganizationsCatalogFixtures.orgMembership();

        assertThat(GitHubOrgMembershipBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrgMembershipPermissionsIsCopied() {
        final GitHubOrgMembershipPermissions fixture = OrganizationsCatalogFixtures.orgMembershipPermissions();

        assertThat(GitHubOrgMembershipPermissionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrgRepoCustomPropertyValuesIsCopied() {
        final GitHubOrgRepoCustomPropertyValues fixture = OrganizationsCatalogFixtures.orgRepoCustomPropertyValues();

        assertThat(GitHubOrgRepoCustomPropertyValuesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationCustomRepositoryRoleIsCopied() {
        final GitHubOrganizationCustomRepositoryRole fixture =
                OrganizationsCatalogFixtures.organizationCustomRepositoryRole();

        assertThat(GitHubOrganizationCustomRepositoryRoleBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationExternalPropertyInstallationIsCopied() {
        final GitHubOrganizationExternalPropertyInstallation fixture =
                OrganizationsCatalogFixtures.organizationExternalPropertyInstallation();

        assertThat(GitHubOrganizationExternalPropertyInstallationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationExternalPropertyInstallationInstallationIsCopied() {
        final GitHubOrganizationExternalPropertyInstallationInstallation fixture =
                OrganizationsCatalogFixtures.organizationExternalPropertyInstallationInstallation();

        assertThat(GitHubOrganizationExternalPropertyInstallationInstallationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationFineGrainedPermissionIsCopied() {
        final GitHubOrganizationFineGrainedPermission fixture =
                OrganizationsCatalogFixtures.organizationFineGrainedPermission();

        assertThat(GitHubOrganizationFineGrainedPermissionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationFullIsCopied() {
        final GitHubOrganizationFull fixture = OrganizationsCatalogFixtures.organizationFull();

        assertThat(GitHubOrganizationFullBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationInstallationsPageIsCopied() {
        final GitHubOrganizationInstallationsPage fixture =
                OrganizationsCatalogFixtures.organizationInstallationsPage();

        assertThat(GitHubOrganizationInstallationsPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationPatGrantIsCopied() {
        final GitHubOrganizationPatGrant fixture = OrganizationsCatalogFixtures.organizationPatGrant();

        assertThat(GitHubOrganizationPatGrantBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationPatGrantRequestIsCopied() {
        final GitHubOrganizationPatGrantRequest fixture = OrganizationsCatalogFixtures.organizationPatGrantRequest();

        assertThat(GitHubOrganizationPatGrantRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationPatPermissionsIsCopied() {
        final GitHubOrganizationPatPermissions fixture = OrganizationsCatalogFixtures.organizationPatPermissions();

        assertThat(GitHubOrganizationPatPermissionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationRoleIsCopied() {
        final GitHubOrganizationRole fixture = OrganizationsCatalogFixtures.organizationRole();

        assertThat(GitHubOrganizationRoleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationRolesPageIsCopied() {
        final GitHubOrganizationRolesPage fixture = OrganizationsCatalogFixtures.organizationRolesPage();

        assertThat(GitHubOrganizationRolesPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationsAuthenticatedMembershipsFilterIsCopied() {
        final GitHubOrganizationsAuthenticatedMembershipsFilter fixture =
                OrganizationsCatalogFixtures.organizationsAuthenticatedMembershipsFilter();

        assertThat(GitHubOrganizationsAuthenticatedMembershipsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationsCustomPropertyValuesFilterIsCopied() {
        final GitHubOrganizationsCustomPropertyValuesFilter fixture =
                OrganizationsCatalogFixtures.organizationsCustomPropertyValuesFilter();

        assertThat(GitHubOrganizationsCustomPropertyValuesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationsMembersFilterIsCopied() {
        final GitHubOrganizationsMembersFilter fixture = OrganizationsCatalogFixtures.organizationsMembersFilter();

        assertThat(GitHubOrganizationsMembersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationsOutsideCollaboratorsFilterIsCopied() {
        final GitHubOrganizationsOutsideCollaboratorsFilter fixture =
                OrganizationsCatalogFixtures.organizationsOutsideCollaboratorsFilter();

        assertThat(GitHubOrganizationsOutsideCollaboratorsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationsPendingInvitationsFilterIsCopied() {
        final GitHubOrganizationsPendingInvitationsFilter fixture =
                OrganizationsCatalogFixtures.organizationsPendingInvitationsFilter();

        assertThat(GitHubOrganizationsPendingInvitationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationsPersonalAccessTokensFilterIsCopied() {
        final GitHubOrganizationsPersonalAccessTokensFilter fixture =
                OrganizationsCatalogFixtures.organizationsPersonalAccessTokensFilter();

        assertThat(GitHubOrganizationsPersonalAccessTokensFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPatchCustomOrganizationRolePayloadIsCopied() {
        final GitHubPatchCustomOrganizationRolePayload fixture =
                OrganizationsCatalogFixtures.patchCustomOrganizationRolePayload();

        assertThat(GitHubPatchCustomOrganizationRolePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryExternalPropertyPayloadIsCopied() {
        final GitHubRepositoryExternalPropertyPayload fixture =
                OrganizationsCatalogFixtures.repositoryExternalPropertyPayload();

        assertThat(GitHubRepositoryExternalPropertyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryFineGrainedPermissionIsCopied() {
        final GitHubRepositoryFineGrainedPermission fixture =
                OrganizationsCatalogFixtures.repositoryFineGrainedPermission();

        assertThat(GitHubRepositoryFineGrainedPermissionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReviewPatGrantRequestPayloadIsCopied() {
        final GitHubReviewPatGrantRequestPayload fixture = OrganizationsCatalogFixtures.reviewPatGrantRequestPayload();

        assertThat(GitHubReviewPatGrantRequestPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReviewPatGrantRequestsInBulkPayloadIsCopied() {
        final GitHubReviewPatGrantRequestsInBulkPayload fixture =
                OrganizationsCatalogFixtures.reviewPatGrantRequestsInBulkPayload();

        assertThat(GitHubReviewPatGrantRequestsInBulkPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRevokeAllCredentialAuthorizationsResponseIsCopied() {
        final GitHubRevokeAllCredentialAuthorizationsResponse fixture =
                OrganizationsCatalogFixtures.revokeAllCredentialAuthorizationsResponse();

        assertThat(GitHubRevokeAllCredentialAuthorizationsResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRevokeCredentialAuthorizationsForUserResponseIsCopied() {
        final GitHubRevokeCredentialAuthorizationsForUserResponse fixture =
                OrganizationsCatalogFixtures.revokeCredentialAuthorizationsForUserResponse();

        assertThat(GitHubRevokeCredentialAuthorizationsForUserResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRevokeCredentialTypeForUserPayloadIsCopied() {
        final GitHubRevokeCredentialTypeForUserPayload fixture =
                OrganizationsCatalogFixtures.revokeCredentialTypeForUserPayload();

        assertThat(GitHubRevokeCredentialTypeForUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRevokeCredentialTypeForUserResponseIsCopied() {
        final GitHubRevokeCredentialTypeForUserResponse fixture =
                OrganizationsCatalogFixtures.revokeCredentialTypeForUserResponse();

        assertThat(GitHubRevokeCredentialTypeForUserResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRevokeCredentialTypePayloadIsCopied() {
        final GitHubRevokeCredentialTypePayload fixture = OrganizationsCatalogFixtures.revokeCredentialTypePayload();

        assertThat(GitHubRevokeCredentialTypePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRevokeCredentialTypeResponseIsCopied() {
        final GitHubRevokeCredentialTypeResponse fixture = OrganizationsCatalogFixtures.revokeCredentialTypeResponse();

        assertThat(GitHubRevokeCredentialTypeResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetClusterDeploymentRecordsPayloadIsCopied() {
        final GitHubSetClusterDeploymentRecordsPayload fixture =
                OrganizationsCatalogFixtures.setClusterDeploymentRecordsPayload();

        assertThat(GitHubSetClusterDeploymentRecordsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetImmutableReleasesSelectedRepositoriesPayloadIsCopied() {
        final GitHubSetImmutableReleasesSelectedRepositoriesPayload fixture =
                OrganizationsCatalogFixtures.setImmutableReleasesSelectedRepositoriesPayload();

        assertThat(GitHubSetImmutableReleasesSelectedRepositoriesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetImmutableReleasesSettingsPayloadIsCopied() {
        final GitHubSetImmutableReleasesSettingsPayload fixture =
                OrganizationsCatalogFixtures.setImmutableReleasesSettingsPayload();

        assertThat(GitHubSetImmutableReleasesSettingsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetOrganizationMembershipPayloadIsCopied() {
        final GitHubSetOrganizationMembershipPayload fixture =
                OrganizationsCatalogFixtures.setOrganizationMembershipPayload();

        assertThat(GitHubSetOrganizationMembershipPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTeamRoleAssignmentIsCopied() {
        final GitHubTeamRoleAssignment fixture = OrganizationsCatalogFixtures.teamRoleAssignment();

        assertThat(GitHubTeamRoleAssignmentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateAuthenticatedOrganizationMembershipPayloadIsCopied() {
        final GitHubUpdateAuthenticatedOrganizationMembershipPayload fixture =
                OrganizationsCatalogFixtures.updateAuthenticatedOrganizationMembershipPayload();

        assertThat(GitHubUpdateAuthenticatedOrganizationMembershipPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateCustomRepoRolePayloadIsCopied() {
        final GitHubUpdateCustomRepoRolePayload fixture = OrganizationsCatalogFixtures.updateCustomRepoRolePayload();

        assertThat(GitHubUpdateCustomRepoRolePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateCustomRolePayloadIsCopied() {
        final GitHubUpdateCustomRolePayload fixture = OrganizationsCatalogFixtures.updateCustomRolePayload();

        assertThat(GitHubUpdateCustomRolePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateIssueFieldOptionIsCopied() {
        final GitHubUpdateIssueFieldOption fixture = OrganizationsCatalogFixtures.updateIssueFieldOption();

        assertThat(GitHubUpdateIssueFieldOptionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateIssueFieldPayloadIsCopied() {
        final GitHubUpdateIssueFieldPayload fixture = OrganizationsCatalogFixtures.updateIssueFieldPayload();

        assertThat(GitHubUpdateIssueFieldPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateNetworkConfigurationPayloadIsCopied() {
        final GitHubUpdateNetworkConfigurationPayload fixture =
                OrganizationsCatalogFixtures.updateNetworkConfigurationPayload();

        assertThat(GitHubUpdateNetworkConfigurationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOrgRulesetPayloadIsCopied() {
        final GitHubUpdateOrgRulesetPayload fixture = OrganizationsCatalogFixtures.updateOrgRulesetPayload();

        assertThat(GitHubUpdateOrgRulesetPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOrgWebhookConfigIsCopied() {
        final GitHubUpdateOrgWebhookConfig fixture = OrganizationsCatalogFixtures.updateOrgWebhookConfig();

        assertThat(GitHubUpdateOrgWebhookConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOrgWebhookPayloadIsCopied() {
        final GitHubUpdateOrgWebhookPayload fixture = OrganizationsCatalogFixtures.updateOrgWebhookPayload();

        assertThat(GitHubUpdateOrgWebhookPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOrganizationPayloadIsCopied() {
        final GitHubUpdateOrganizationPayload fixture = OrganizationsCatalogFixtures.updateOrganizationPayload();

        assertThat(GitHubUpdateOrganizationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePatAccessPayloadIsCopied() {
        final GitHubUpdatePatAccessPayload fixture = OrganizationsCatalogFixtures.updatePatAccessPayload();

        assertThat(GitHubUpdatePatAccessPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePatAccessesPayloadIsCopied() {
        final GitHubUpdatePatAccessesPayload fixture = OrganizationsCatalogFixtures.updatePatAccessesPayload();

        assertThat(GitHubUpdatePatAccessesPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserRoleAssignmentIsCopied() {
        final GitHubUserRoleAssignment fixture = OrganizationsCatalogFixtures.userRoleAssignment();

        assertThat(GitHubUserRoleAssignmentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
