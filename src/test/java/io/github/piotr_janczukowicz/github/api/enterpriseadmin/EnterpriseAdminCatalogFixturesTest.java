package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class EnterpriseAdminCatalogFixturesTest {

    @Test
    void accessibleRepository_shouldEqualItsBuilderCopy() {
        final GitHubAccessibleRepository fixture = EnterpriseAdminCatalogFixtures.accessibleRepository();

        assertThat(GitHubAccessibleRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void amazonS3AccessKeysConfig_shouldEqualItsBuilderCopy() {
        final GitHubAmazonS3AccessKeysConfig fixture = EnterpriseAdminCatalogFixtures.amazonS3AccessKeysConfig();

        assertThat(GitHubAmazonS3AccessKeysConfigBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void amazonS3OidcConfig_shouldEqualItsBuilderCopy() {
        final GitHubAmazonS3OidcConfig fixture = EnterpriseAdminCatalogFixtures.amazonS3OidcConfig();

        assertThat(GitHubAmazonS3OidcConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void auditLogStreamKey_shouldEqualItsBuilderCopy() {
        final GitHubAuditLogStreamKey fixture = EnterpriseAdminCatalogFixtures.auditLogStreamKey();

        assertThat(GitHubAuditLogStreamKeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void azureBlobConfig_shouldEqualItsBuilderCopy() {
        final GitHubAzureBlobConfig fixture = EnterpriseAdminCatalogFixtures.azureBlobConfig();

        assertThat(GitHubAzureBlobConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void azureHubConfig_shouldEqualItsBuilderCopy() {
        final GitHubAzureHubConfig fixture = EnterpriseAdminCatalogFixtures.azureHubConfig();

        assertThat(GitHubAzureHubConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void changeRepositoryAccessSelectionPayload_shouldEqualItsBuilderCopy() {
        final GitHubChangeRepositoryAccessSelectionPayload fixture =
                EnterpriseAdminCatalogFixtures.changeRepositoryAccessSelectionPayload();

        assertThat(GitHubChangeRepositoryAccessSelectionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createAuditLogStreamPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateAuditLogStreamPayload fixture = EnterpriseAdminCatalogFixtures.createAuditLogStreamPayload();

        assertThat(GitHubCreateAuditLogStreamPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createEnterpriseRulesetPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateEnterpriseRulesetPayload fixture =
                EnterpriseAdminCatalogFixtures.createEnterpriseRulesetPayload();

        assertThat(GitHubCreateEnterpriseRulesetPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createEnterpriseTokenInventoryExportPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateEnterpriseTokenInventoryExportPayload fixture =
                EnterpriseAdminCatalogFixtures.createEnterpriseTokenInventoryExportPayload();

        assertThat(GitHubCreateEnterpriseTokenInventoryExportPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createGlobalWebhookPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateGlobalWebhookPayload fixture = EnterpriseAdminCatalogFixtures.createGlobalWebhookPayload();

        assertThat(GitHubCreateGlobalWebhookPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createGlobalWebhookPayloadConfig_shouldEqualItsBuilderCopy() {
        final GitHubCreateGlobalWebhookPayloadConfig fixture =
                EnterpriseAdminCatalogFixtures.createGlobalWebhookPayloadConfig();

        assertThat(GitHubCreateGlobalWebhookPayloadConfigBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createImpersonationOAuthTokenPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateImpersonationOAuthTokenPayload fixture =
                EnterpriseAdminCatalogFixtures.createImpersonationOAuthTokenPayload();

        assertThat(GitHubCreateImpersonationOAuthTokenPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createInstallationPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateInstallationPayload fixture = EnterpriseAdminCatalogFixtures.createInstallationPayload();

        assertThat(GitHubCreateInstallationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createNetworkConfigurationForEnterprisePayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateNetworkConfigurationForEnterprisePayload fixture =
                EnterpriseAdminCatalogFixtures.createNetworkConfigurationForEnterprisePayload();

        assertThat(GitHubCreateNetworkConfigurationForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrUpdateEnterpriseDefinitionsPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrUpdateEnterpriseDefinitionsPayload fixture =
                EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseDefinitionsPayload();

        assertThat(GitHubCreateOrUpdateEnterpriseDefinitionsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrUpdateEnterpriseValuesPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrUpdateEnterpriseValuesPayload fixture =
                EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseValuesPayload();

        assertThat(GitHubCreateOrUpdateEnterpriseValuesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrgPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrgPayload fixture = EnterpriseAdminCatalogFixtures.createOrgPayload();

        assertThat(GitHubCreateOrgPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createPreReceiveEnvironmentPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreatePreReceiveEnvironmentPayload fixture =
                EnterpriseAdminCatalogFixtures.createPreReceiveEnvironmentPayload();

        assertThat(GitHubCreatePreReceiveEnvironmentPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createPreReceiveHookPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreatePreReceiveHookPayload fixture = EnterpriseAdminCatalogFixtures.createPreReceiveHookPayload();

        assertThat(GitHubCreatePreReceiveHookPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createUserPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateUserPayload fixture = EnterpriseAdminCatalogFixtures.createUserPayload();

        assertThat(GitHubCreateUserPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void customPropertiesCreateOrUpdateEnterpriseDefinitionsPayload_shouldEqualItsBuilderCopy() {
        final GitHubCustomPropertiesCreateOrUpdateEnterpriseDefinitionsPayload fixture =
                EnterpriseAdminCatalogFixtures.customPropertiesCreateOrUpdateEnterpriseDefinitionsPayload();

        assertThat(GitHubCustomPropertiesCreateOrUpdateEnterpriseDefinitionsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void customPropertyBase_shouldEqualItsBuilderCopy() {
        final GitHubCustomPropertyBase fixture = EnterpriseAdminCatalogFixtures.customPropertyBase();

        assertThat(GitHubCustomPropertyBaseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void datadogConfig_shouldEqualItsBuilderCopy() {
        final GitHubDatadogConfig fixture = EnterpriseAdminCatalogFixtures.datadogConfig();

        assertThat(GitHubDatadogConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void enterpriseAccessRestrictions_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseAccessRestrictions fixture =
                EnterpriseAdminCatalogFixtures.enterpriseAccessRestrictions();

        assertThat(GitHubEnterpriseAccessRestrictionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseCommentOverview_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseCommentOverview fixture = EnterpriseAdminCatalogFixtures.enterpriseCommentOverview();

        assertThat(GitHubEnterpriseCommentOverviewBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseGistOverview_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseGistOverview fixture = EnterpriseAdminCatalogFixtures.enterpriseGistOverview();

        assertThat(GitHubEnterpriseGistOverviewBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void enterpriseHookOverview_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseHookOverview fixture = EnterpriseAdminCatalogFixtures.enterpriseHookOverview();

        assertThat(GitHubEnterpriseHookOverviewBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void enterpriseIssueOverview_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseIssueOverview fixture = EnterpriseAdminCatalogFixtures.enterpriseIssueOverview();

        assertThat(GitHubEnterpriseIssueOverviewBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseMilestoneOverview_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseMilestoneOverview fixture = EnterpriseAdminCatalogFixtures.enterpriseMilestoneOverview();

        assertThat(GitHubEnterpriseMilestoneOverviewBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseNetworkConfigurationsPage_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseNetworkConfigurationsPage fixture =
                EnterpriseAdminCatalogFixtures.enterpriseNetworkConfigurationsPage();

        assertThat(GitHubEnterpriseNetworkConfigurationsPageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOrgPropertyValues_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseOrgPropertyValues fixture = EnterpriseAdminCatalogFixtures.enterpriseOrgPropertyValues();

        assertThat(GitHubEnterpriseOrgPropertyValuesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOrganizationInstallation_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseOrganizationInstallation fixture =
                EnterpriseAdminCatalogFixtures.enterpriseOrganizationInstallation();

        assertThat(GitHubEnterpriseOrganizationInstallationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOrganizationOverview_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseOrganizationOverview fixture =
                EnterpriseAdminCatalogFixtures.enterpriseOrganizationOverview();

        assertThat(GitHubEnterpriseOrganizationOverviewBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseOverview_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseOverview fixture = EnterpriseAdminCatalogFixtures.enterpriseOverview();

        assertThat(GitHubEnterpriseOverviewBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void enterpriseOverviewPages_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseOverviewPages fixture = EnterpriseAdminCatalogFixtures.enterpriseOverviewPages();

        assertThat(GitHubEnterpriseOverviewPagesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void enterprisePageOverview_shouldEqualItsBuilderCopy() {
        final GitHubEnterprisePageOverview fixture = EnterpriseAdminCatalogFixtures.enterprisePageOverview();

        assertThat(GitHubEnterprisePageOverviewBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void enterprisePullRequestOverview_shouldEqualItsBuilderCopy() {
        final GitHubEnterprisePullRequestOverview fixture =
                EnterpriseAdminCatalogFixtures.enterprisePullRequestOverview();

        assertThat(GitHubEnterprisePullRequestOverviewBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseRepositoryOverview_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseRepositoryOverview fixture =
                EnterpriseAdminCatalogFixtures.enterpriseRepositoryOverview();

        assertThat(GitHubEnterpriseRepositoryOverviewBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseRole_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseRole fixture = EnterpriseAdminCatalogFixtures.enterpriseRole();

        assertThat(GitHubEnterpriseRoleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void enterpriseRoleList_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseRoleList fixture = EnterpriseAdminCatalogFixtures.enterpriseRoleList();

        assertThat(GitHubEnterpriseRoleListBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void enterpriseRulesetConditions_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseRulesetConditions fixture = EnterpriseAdminCatalogFixtures.enterpriseRulesetConditions();

        assertThat(GitHubEnterpriseRulesetConditionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseSecurityAnalysisSettings_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseSecurityAnalysisSettings fixture =
                EnterpriseAdminCatalogFixtures.enterpriseSecurityAnalysisSettings();

        assertThat(GitHubEnterpriseSecurityAnalysisSettingsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseSecurityProductsOverview_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseSecurityProductsOverview fixture =
                EnterpriseAdminCatalogFixtures.enterpriseSecurityProductsOverview();

        assertThat(GitHubEnterpriseSecurityProductsOverviewBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseTokenInventoryExport_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseTokenInventoryExport fixture =
                EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryExport();

        assertThat(GitHubEnterpriseTokenInventoryExportBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseTokenInventoryItem_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseTokenInventoryItem fixture =
                EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryItem();

        assertThat(GitHubEnterpriseTokenInventoryItemBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseTokenInventoryItemApplication_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseTokenInventoryItemApplication fixture =
                EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryItemApplication();

        assertThat(GitHubEnterpriseTokenInventoryItemApplicationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseTokenInventoryItemAuthorizedOrganization_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseTokenInventoryItemAuthorizedOrganization fixture =
                EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryItemAuthorizedOrganization();

        assertThat(GitHubEnterpriseTokenInventoryItemAuthorizedOrganizationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseTokenInventoryItemOwner_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseTokenInventoryItemOwner fixture =
                EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryItemOwner();

        assertThat(GitHubEnterpriseTokenInventoryItemOwnerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseUserOverview_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseUserOverview fixture = EnterpriseAdminCatalogFixtures.enterpriseUserOverview();

        assertThat(GitHubEnterpriseUserOverviewBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void enterpriseUserRoleAssignment_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseUserRoleAssignment fixture =
                EnterpriseAdminCatalogFixtures.enterpriseUserRoleAssignment();

        assertThat(GitHubEnterpriseUserRoleAssignmentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void externalVulnerabilitySyncAccepted_shouldEqualItsBuilderCopy() {
        final GitHubExternalVulnerabilitySyncAccepted fixture =
                EnterpriseAdminCatalogFixtures.externalVulnerabilitySyncAccepted();

        assertThat(GitHubExternalVulnerabilitySyncAcceptedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void externalVulnerabilitySyncResult_shouldEqualItsBuilderCopy() {
        final GitHubExternalVulnerabilitySyncResult fixture =
                EnterpriseAdminCatalogFixtures.externalVulnerabilitySyncResult();

        assertThat(GitHubExternalVulnerabilitySyncResultBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void externalVulnerabilitySyncResultItem_shouldEqualItsBuilderCopy() {
        final GitHubExternalVulnerabilitySyncResultItem fixture =
                EnterpriseAdminCatalogFixtures.externalVulnerabilitySyncResultItem();

        assertThat(GitHubExternalVulnerabilitySyncResultItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void externalVulnerabilitySyncStatus_shouldEqualItsBuilderCopy() {
        final GitHubExternalVulnerabilitySyncStatus fixture =
                EnterpriseAdminCatalogFixtures.externalVulnerabilitySyncStatus();

        assertThat(GitHubExternalVulnerabilitySyncStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getAuditLogFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetAuditLogFilter fixture = EnterpriseAdminCatalogFixtures.getAuditLogFilter();

        assertThat(GitHubGetAuditLogFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getAuditLogStreamConfig_shouldEqualItsBuilderCopy() {
        final GitHubGetAuditLogStreamConfig fixture = EnterpriseAdminCatalogFixtures.getAuditLogStreamConfig();

        assertThat(GitHubGetAuditLogStreamConfigBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getAuditLogStreamConfigsItem_shouldEqualItsBuilderCopy() {
        final GitHubGetAuditLogStreamConfigsItem fixture =
                EnterpriseAdminCatalogFixtures.getAuditLogStreamConfigsItem();

        assertThat(GitHubGetAuditLogStreamConfigsItemBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getConfigNodesFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetConfigNodesFilter fixture = EnterpriseAdminCatalogFixtures.getConfigNodesFilter();

        assertThat(GitHubGetConfigNodesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getConsumedLicenses_shouldEqualItsBuilderCopy() {
        final GitHubGetConsumedLicenses fixture = EnterpriseAdminCatalogFixtures.getConsumedLicenses();

        assertThat(GitHubGetConsumedLicensesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getConsumedLicensesUser_shouldEqualItsBuilderCopy() {
        final GitHubGetConsumedLicensesUser fixture = EnterpriseAdminCatalogFixtures.getConsumedLicensesUser();

        assertThat(GitHubGetConsumedLicensesUserBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getEnterpriseAppsModelPoliciesResponse_shouldEqualItsBuilderCopy() {
        final GitHubGetEnterpriseAppsModelPoliciesResponse fixture =
                EnterpriseAdminCatalogFixtures.getEnterpriseAppsModelPoliciesResponse();

        assertThat(GitHubGetEnterpriseAppsModelPoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getEnterpriseAppsModelPoliciesResponseModel_shouldEqualItsBuilderCopy() {
        final GitHubGetEnterpriseAppsModelPoliciesResponseModel fixture =
                EnterpriseAdminCatalogFixtures.getEnterpriseAppsModelPoliciesResponseModel();

        assertThat(GitHubGetEnterpriseAppsModelPoliciesResponseModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getEnterpriseFeaturePoliciesResponse_shouldEqualItsBuilderCopy() {
        final GitHubGetEnterpriseFeaturePoliciesResponse fixture =
                EnterpriseAdminCatalogFixtures.getEnterpriseFeaturePoliciesResponse();

        assertThat(GitHubGetEnterpriseFeaturePoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getEnterpriseFeaturePoliciesResponseDefaultAvailability_shouldEqualItsBuilderCopy() {
        final GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailability fixture =
                EnterpriseAdminCatalogFixtures.getEnterpriseFeaturePoliciesResponseDefaultAvailability();

        assertThat(GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getEnterpriseFusionModelPoliciesResponse_shouldEqualItsBuilderCopy() {
        final GitHubGetEnterpriseFusionModelPoliciesResponse fixture =
                EnterpriseAdminCatalogFixtures.getEnterpriseFusionModelPoliciesResponse();

        assertThat(GitHubGetEnterpriseFusionModelPoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getEnterpriseFusionModelPoliciesResponseModel_shouldEqualItsBuilderCopy() {
        final GitHubGetEnterpriseFusionModelPoliciesResponseModel fixture =
                EnterpriseAdminCatalogFixtures.getEnterpriseFusionModelPoliciesResponseModel();

        assertThat(GitHubGetEnterpriseFusionModelPoliciesResponseModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getEnterpriseInnersourceVulnerabilitySyncStatusResponseError_shouldEqualItsBuilderCopy() {
        final GitHubGetEnterpriseInnersourceVulnerabilitySyncStatusResponseError fixture =
                EnterpriseAdminCatalogFixtures.getEnterpriseInnersourceVulnerabilitySyncStatusResponseError();

        assertThat(GitHubGetEnterpriseInnersourceVulnerabilitySyncStatusResponseErrorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getEnterpriseModelPoliciesResponse_shouldEqualItsBuilderCopy() {
        final GitHubGetEnterpriseModelPoliciesResponse fixture =
                EnterpriseAdminCatalogFixtures.getEnterpriseModelPoliciesResponse();

        assertThat(GitHubGetEnterpriseModelPoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getEnterpriseModelPoliciesResponseDefaultAvailability_shouldEqualItsBuilderCopy() {
        final GitHubGetEnterpriseModelPoliciesResponseDefaultAvailability fixture =
                EnterpriseAdminCatalogFixtures.getEnterpriseModelPoliciesResponseDefaultAvailability();

        assertThat(GitHubGetEnterpriseModelPoliciesResponseDefaultAvailabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getEnterpriseModelPoliciesResponseModel_shouldEqualItsBuilderCopy() {
        final GitHubGetEnterpriseModelPoliciesResponseModel fixture =
                EnterpriseAdminCatalogFixtures.getEnterpriseModelPoliciesResponseModel();

        assertThat(GitHubGetEnterpriseModelPoliciesResponseModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getEnterpriseTeamModelPoliciesResponse_shouldEqualItsBuilderCopy() {
        final GitHubGetEnterpriseTeamModelPoliciesResponse fixture =
                EnterpriseAdminCatalogFixtures.getEnterpriseTeamModelPoliciesResponse();

        assertThat(GitHubGetEnterpriseTeamModelPoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getEnterpriseTeamModelPoliciesResponseModel_shouldEqualItsBuilderCopy() {
        final GitHubGetEnterpriseTeamModelPoliciesResponseModel fixture =
                EnterpriseAdminCatalogFixtures.getEnterpriseTeamModelPoliciesResponseModel();

        assertThat(GitHubGetEnterpriseTeamModelPoliciesResponseModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getGithubAdvancedSecurityBillingGheFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetGithubAdvancedSecurityBillingGheFilter fixture =
                EnterpriseAdminCatalogFixtures.getGithubAdvancedSecurityBillingGheFilter();

        assertThat(GitHubGetGithubAdvancedSecurityBillingGheFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getLicenseSyncStatus_shouldEqualItsBuilderCopy() {
        final GitHubGetLicenseSyncStatus fixture = EnterpriseAdminCatalogFixtures.getLicenseSyncStatus();

        assertThat(GitHubGetLicenseSyncStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getLicenseSyncStatusLastSync_shouldEqualItsBuilderCopy() {
        final GitHubGetLicenseSyncStatusLastSync fixture =
                EnterpriseAdminCatalogFixtures.getLicenseSyncStatusLastSync();

        assertThat(GitHubGetLicenseSyncStatusLastSyncBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getLicenseSyncStatusServerInstance_shouldEqualItsBuilderCopy() {
        final GitHubGetLicenseSyncStatusServerInstance fixture =
                EnterpriseAdminCatalogFixtures.getLicenseSyncStatusServerInstance();

        assertThat(GitHubGetLicenseSyncStatusServerInstanceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getManageConfigApplyEventsFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetManageConfigApplyEventsFilter fixture =
                EnterpriseAdminCatalogFixtures.getManageConfigApplyEventsFilter();

        assertThat(GitHubGetManageConfigApplyEventsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getManageConfigApplyStatusFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetManageConfigApplyStatusFilter fixture =
                EnterpriseAdminCatalogFixtures.getManageConfigApplyStatusFilter();

        assertThat(GitHubGetManageConfigApplyStatusFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getManageMaintenanceFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetManageMaintenanceFilter fixture = EnterpriseAdminCatalogFixtures.getManageMaintenanceFilter();

        assertThat(GitHubGetManageMaintenanceFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getManageUpgradeDownloadStatusFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetManageUpgradeDownloadStatusFilter fixture =
                EnterpriseAdminCatalogFixtures.getManageUpgradeDownloadStatusFilter();

        assertThat(GitHubGetManageUpgradeDownloadStatusFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getManageUpgradeStatusFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetManageUpgradeStatusFilter fixture =
                EnterpriseAdminCatalogFixtures.getManageUpgradeStatusFilter();

        assertThat(GitHubGetManageUpgradeStatusFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getProvisioningInformationForEnterpriseGroupFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetProvisioningInformationForEnterpriseGroupFilter fixture =
                EnterpriseAdminCatalogFixtures.getProvisioningInformationForEnterpriseGroupFilter();

        assertThat(GitHubGetProvisioningInformationForEnterpriseGroupFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getReplicationStatusFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetReplicationStatusFilter fixture = EnterpriseAdminCatalogFixtures.getReplicationStatusFilter();

        assertThat(GitHubGetReplicationStatusFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getServerStatisticsFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetServerStatisticsFilter fixture = EnterpriseAdminCatalogFixtures.getServerStatisticsFilter();

        assertThat(GitHubGetServerStatisticsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getVersionFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetVersionFilter fixture = EnterpriseAdminCatalogFixtures.getVersionFilter();

        assertThat(GitHubGetVersionFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void globalHook_shouldEqualItsBuilderCopy() {
        final GitHubGlobalHook fixture = EnterpriseAdminCatalogFixtures.globalHook();

        assertThat(GitHubGlobalHookBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void globalHookConfig_shouldEqualItsBuilderCopy() {
        final GitHubGlobalHookConfig fixture = EnterpriseAdminCatalogFixtures.globalHookConfig();

        assertThat(GitHubGlobalHookConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void globalHookWithoutSecret_shouldEqualItsBuilderCopy() {
        final GitHubGlobalHookWithoutSecret fixture = EnterpriseAdminCatalogFixtures.globalHookWithoutSecret();

        assertThat(GitHubGlobalHookWithoutSecretBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void globalHookWithoutSecretConfig_shouldEqualItsBuilderCopy() {
        final GitHubGlobalHookWithoutSecretConfig fixture =
                EnterpriseAdminCatalogFixtures.globalHookWithoutSecretConfig();

        assertThat(GitHubGlobalHookWithoutSecretConfigBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void googleCloudConfig_shouldEqualItsBuilderCopy() {
        final GitHubGoogleCloudConfig fixture = EnterpriseAdminCatalogFixtures.googleCloudConfig();

        assertThat(GitHubGoogleCloudConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void grantCredentialAuthorizationsPayload_shouldEqualItsBuilderCopy() {
        final GitHubGrantCredentialAuthorizationsPayload fixture =
                EnterpriseAdminCatalogFixtures.grantCredentialAuthorizationsPayload();

        assertThat(GitHubGrantCredentialAuthorizationsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void grantCredentialAuthorizationsResponseClassicPat_shouldEqualItsBuilderCopy() {
        final GitHubGrantCredentialAuthorizationsResponseClassicPat fixture =
                EnterpriseAdminCatalogFixtures.grantCredentialAuthorizationsResponseClassicPat();

        assertThat(GitHubGrantCredentialAuthorizationsResponseClassicPatBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void grantCredentialAuthorizationsResponseSshKey_shouldEqualItsBuilderCopy() {
        final GitHubGrantCredentialAuthorizationsResponseSshKey fixture =
                EnterpriseAdminCatalogFixtures.grantCredentialAuthorizationsResponseSshKey();

        assertThat(GitHubGrantCredentialAuthorizationsResponseSshKeyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void grantRepositoryAccessPayload_shouldEqualItsBuilderCopy() {
        final GitHubGrantRepositoryAccessPayload fixture =
                EnterpriseAdminCatalogFixtures.grantRepositoryAccessPayload();

        assertThat(GitHubGrantRepositoryAccessPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void groupResponse_shouldEqualItsBuilderCopy() {
        final GitHubGroupResponse fixture = EnterpriseAdminCatalogFixtures.groupResponse();

        assertThat(GitHubGroupResponseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void groupResponseMember_shouldEqualItsBuilderCopy() {
        final GitHubGroupResponseMember fixture = EnterpriseAdminCatalogFixtures.groupResponseMember();

        assertThat(GitHubGroupResponseMemberBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void hecConfig_shouldEqualItsBuilderCopy() {
        final GitHubHecConfig fixture = EnterpriseAdminCatalogFixtures.hecConfig();

        assertThat(GitHubHecConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void installableOrganization_shouldEqualItsBuilderCopy() {
        final GitHubInstallableOrganization fixture = EnterpriseAdminCatalogFixtures.installableOrganization();

        assertThat(GitHubInstallableOrganizationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void ldapMappingTeam_shouldEqualItsBuilderCopy() {
        final GitHubLdapMappingTeam fixture = EnterpriseAdminCatalogFixtures.ldapMappingTeam();

        assertThat(GitHubLdapMappingTeamBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void ldapMappingUser_shouldEqualItsBuilderCopy() {
        final GitHubLdapMappingUser fixture = EnterpriseAdminCatalogFixtures.ldapMappingUser();

        assertThat(GitHubLdapMappingUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void ldapMappingUserPlan_shouldEqualItsBuilderCopy() {
        final GitHubLdapMappingUserPlan fixture = EnterpriseAdminCatalogFixtures.ldapMappingUserPlan();

        assertThat(GitHubLdapMappingUserPlanBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void licenseInfo_shouldEqualItsBuilderCopy() {
        final GitHubLicenseInfo fixture = EnterpriseAdminCatalogFixtures.licenseInfo();

        assertThat(GitHubLicenseInfoBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void licenseUploadFilter_shouldEqualItsBuilderCopy() {
        final GitHubLicenseUploadFilter fixture = EnterpriseAdminCatalogFixtures.licenseUploadFilter();

        assertThat(GitHubLicenseUploadFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listEnterpriseTokenInventoryFilter_shouldEqualItsBuilderCopy() {
        final GitHubListEnterpriseTokenInventoryFilter fixture =
                EnterpriseAdminCatalogFixtures.listEnterpriseTokenInventoryFilter();

        assertThat(GitHubListEnterpriseTokenInventoryFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listPreReceiveEnvironmentsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListPreReceiveEnvironmentsFilter fixture =
                EnterpriseAdminCatalogFixtures.listPreReceiveEnvironmentsFilter();

        assertThat(GitHubListPreReceiveEnvironmentsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listPreReceiveHooksFilter_shouldEqualItsBuilderCopy() {
        final GitHubListPreReceiveHooksFilter fixture = EnterpriseAdminCatalogFixtures.listPreReceiveHooksFilter();

        assertThat(GitHubListPreReceiveHooksFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listPreReceiveHooksForOrgFilter_shouldEqualItsBuilderCopy() {
        final GitHubListPreReceiveHooksForOrgFilter fixture =
                EnterpriseAdminCatalogFixtures.listPreReceiveHooksForOrgFilter();

        assertThat(GitHubListPreReceiveHooksForOrgFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listPreReceiveHooksForRepoFilter_shouldEqualItsBuilderCopy() {
        final GitHubListPreReceiveHooksForRepoFilter fixture =
                EnterpriseAdminCatalogFixtures.listPreReceiveHooksForRepoFilter();

        assertThat(GitHubListPreReceiveHooksForRepoFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listProvisionedGroupsEnterpriseFilter_shouldEqualItsBuilderCopy() {
        final GitHubListProvisionedGroupsEnterpriseFilter fixture =
                EnterpriseAdminCatalogFixtures.listProvisionedGroupsEnterpriseFilter();

        assertThat(GitHubListProvisionedGroupsEnterpriseFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listProvisionedIdentitiesEnterpriseFilter_shouldEqualItsBuilderCopy() {
        final GitHubListProvisionedIdentitiesEnterpriseFilter fixture =
                EnterpriseAdminCatalogFixtures.listProvisionedIdentitiesEnterpriseFilter();

        assertThat(GitHubListProvisionedIdentitiesEnterpriseFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listPublicKeysFilter_shouldEqualItsBuilderCopy() {
        final GitHubListPublicKeysFilter fixture = EnterpriseAdminCatalogFixtures.listPublicKeysFilter();

        assertThat(GitHubListPublicKeysFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listPushBypassRequestsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListPushBypassRequestsFilter fixture =
                EnterpriseAdminCatalogFixtures.listPushBypassRequestsFilter();

        assertThat(GitHubListPushBypassRequestsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listVssFilter_shouldEqualItsBuilderCopy() {
        final GitHubListVssFilter fixture = EnterpriseAdminCatalogFixtures.listVssFilter();

        assertThat(GitHubListVssFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void liveMigrationCreatePayload_shouldEqualItsBuilderCopy() {
        final GitHubLiveMigrationCreatePayload fixture = EnterpriseAdminCatalogFixtures.liveMigrationCreatePayload();

        assertThat(GitHubLiveMigrationCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void liveMigrationCreateResponse_shouldEqualItsBuilderCopy() {
        final GitHubLiveMigrationCreateResponse fixture = EnterpriseAdminCatalogFixtures.liveMigrationCreateResponse();

        assertThat(GitHubLiveMigrationCreateResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void liveMigrationCutoverPayload_shouldEqualItsBuilderCopy() {
        final GitHubLiveMigrationCutoverPayload fixture = EnterpriseAdminCatalogFixtures.liveMigrationCutoverPayload();

        assertThat(GitHubLiveMigrationCutoverPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void liveMigrationDetails_shouldEqualItsBuilderCopy() {
        final GitHubLiveMigrationDetails fixture = EnterpriseAdminCatalogFixtures.liveMigrationDetails();

        assertThat(GitHubLiveMigrationDetailsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void liveMigrationDetailsCombinedState_shouldEqualItsBuilderCopy() {
        final GitHubLiveMigrationDetailsCombinedState fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsCombinedState();

        assertThat(GitHubLiveMigrationDetailsCombinedStateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void liveMigrationDetailsCombinedStateRepository_shouldEqualItsBuilderCopy() {
        final GitHubLiveMigrationDetailsCombinedStateRepository fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsCombinedStateRepository();

        assertThat(GitHubLiveMigrationDetailsCombinedStateRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void liveMigrationDetailsCombinedStateTerminalFailure_shouldEqualItsBuilderCopy() {
        final GitHubLiveMigrationDetailsCombinedStateTerminalFailure fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsCombinedStateTerminalFailure();

        assertThat(GitHubLiveMigrationDetailsCombinedStateTerminalFailureBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void liveMigrationDetailsMessage_shouldEqualItsBuilderCopy() {
        final GitHubLiveMigrationDetailsMessage fixture = EnterpriseAdminCatalogFixtures.liveMigrationDetailsMessage();

        assertThat(GitHubLiveMigrationDetailsMessageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void liveMigrationDetailsMigration_shouldEqualItsBuilderCopy() {
        final GitHubLiveMigrationDetailsMigration fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsMigration();

        assertThat(GitHubLiveMigrationDetailsMigrationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void liveMigrationDetailsMigrationRepository_shouldEqualItsBuilderCopy() {
        final GitHubLiveMigrationDetailsMigrationRepository fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsMigrationRepository();

        assertThat(GitHubLiveMigrationDetailsMigrationRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void liveMigrationDetailsTargetState_shouldEqualItsBuilderCopy() {
        final GitHubLiveMigrationDetailsTargetState fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsTargetState();

        assertThat(GitHubLiveMigrationDetailsTargetStateBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void liveMigrationDetailsTargetStateRepositoryProgress_shouldEqualItsBuilderCopy() {
        final GitHubLiveMigrationDetailsTargetStateRepositoryProgress fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsTargetStateRepositoryProgress();

        assertThat(GitHubLiveMigrationDetailsTargetStateRepositoryProgressBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void liveMigrationDetailsTargetStateRepositorySummary_shouldEqualItsBuilderCopy() {
        final GitHubLiveMigrationDetailsTargetStateRepositorySummary fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsTargetStateRepositorySummary();

        assertThat(GitHubLiveMigrationDetailsTargetStateRepositorySummaryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void liveMigrationDetailsTargetStateRepositorySummaryBackfill_shouldEqualItsBuilderCopy() {
        final GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfill fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsTargetStateRepositorySummaryBackfill();

        assertThat(GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void liveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdown_shouldEqualItsBuilderCopy() {
        final GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdown fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdown();

        assertThat(GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdownBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void liveMigrationDetailsTargetStateRepositorySummaryLiveUpdate_shouldEqualItsBuilderCopy() {
        final GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdate fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsTargetStateRepositorySummaryLiveUpdate();

        assertThat(GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void liveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdown_shouldEqualItsBuilderCopy() {
        final GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdown fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdown();

        assertThat(GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdownBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void liveMigrationDetailsTargetStateTerminalFailure_shouldEqualItsBuilderCopy() {
        final GitHubLiveMigrationDetailsTargetStateTerminalFailure fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsTargetStateTerminalFailure();

        assertThat(GitHubLiveMigrationDetailsTargetStateTerminalFailureBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void liveMigrationList_shouldEqualItsBuilderCopy() {
        final GitHubLiveMigrationList fixture = EnterpriseAdminCatalogFixtures.liveMigrationList();

        assertThat(GitHubLiveMigrationListBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void liveMigrationListFilter_shouldEqualItsBuilderCopy() {
        final GitHubLiveMigrationListFilter fixture = EnterpriseAdminCatalogFixtures.liveMigrationListFilter();

        assertThat(GitHubLiveMigrationListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void liveMigrationListMigration_shouldEqualItsBuilderCopy() {
        final GitHubLiveMigrationListMigration fixture = EnterpriseAdminCatalogFixtures.liveMigrationListMigration();

        assertThat(GitHubLiveMigrationListMigrationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void liveMigrationListMigrationRepository_shouldEqualItsBuilderCopy() {
        final GitHubLiveMigrationListMigrationRepository fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationListMigrationRepository();

        assertThat(GitHubLiveMigrationListMigrationRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void liveMigrationRevertCutoverResult_shouldEqualItsBuilderCopy() {
        final GitHubLiveMigrationRevertCutoverResult fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationRevertCutoverResult();

        assertThat(GitHubLiveMigrationRevertCutoverResultBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void manageApplyUpgradePayload_shouldEqualItsBuilderCopy() {
        final GitHubManageApplyUpgradePayload fixture = EnterpriseAdminCatalogFixtures.manageApplyUpgradePayload();

        assertThat(GitHubManageApplyUpgradePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manageApplyUpgradeResult_shouldEqualItsBuilderCopy() {
        final GitHubManageApplyUpgradeResult fixture = EnterpriseAdminCatalogFixtures.manageApplyUpgradeResult();

        assertThat(GitHubManageApplyUpgradeResultBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manageClusterStatus_shouldEqualItsBuilderCopy() {
        final GitHubManageClusterStatus fixture = EnterpriseAdminCatalogFixtures.manageClusterStatus();

        assertThat(GitHubManageClusterStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manageClusterStatusNode_shouldEqualItsBuilderCopy() {
        final GitHubManageClusterStatusNode fixture = EnterpriseAdminCatalogFixtures.manageClusterStatusNode();

        assertThat(GitHubManageClusterStatusNodeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manageClusterStatusNodeService_shouldEqualItsBuilderCopy() {
        final GitHubManageClusterStatusNodeService fixture =
                EnterpriseAdminCatalogFixtures.manageClusterStatusNodeService();

        assertThat(GitHubManageClusterStatusNodeServiceBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manageConfigApplyEvents_shouldEqualItsBuilderCopy() {
        final GitHubManageConfigApplyEvents fixture = EnterpriseAdminCatalogFixtures.manageConfigApplyEvents();

        assertThat(GitHubManageConfigApplyEventsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manageConfigApplyEventsNode_shouldEqualItsBuilderCopy() {
        final GitHubManageConfigApplyEventsNode fixture = EnterpriseAdminCatalogFixtures.manageConfigApplyEventsNode();

        assertThat(GitHubManageConfigApplyEventsNodeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manageConfigApplyEventsNodeEvent_shouldEqualItsBuilderCopy() {
        final GitHubManageConfigApplyEventsNodeEvent fixture =
                EnterpriseAdminCatalogFixtures.manageConfigApplyEventsNodeEvent();

        assertThat(GitHubManageConfigApplyEventsNodeEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void manageConfigApplyStatus_shouldEqualItsBuilderCopy() {
        final GitHubManageConfigApplyStatus fixture = EnterpriseAdminCatalogFixtures.manageConfigApplyStatus();

        assertThat(GitHubManageConfigApplyStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manageConfigApplyStatusNode_shouldEqualItsBuilderCopy() {
        final GitHubManageConfigApplyStatusNode fixture = EnterpriseAdminCatalogFixtures.manageConfigApplyStatusNode();

        assertThat(GitHubManageConfigApplyStatusNodeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manageConfigNodes_shouldEqualItsBuilderCopy() {
        final GitHubManageConfigNodes fixture = EnterpriseAdminCatalogFixtures.manageConfigNodes();

        assertThat(GitHubManageConfigNodesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manageConfigNodesNode_shouldEqualItsBuilderCopy() {
        final GitHubManageConfigNodesNode fixture = EnterpriseAdminCatalogFixtures.manageConfigNodesNode();

        assertThat(GitHubManageConfigNodesNodeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manageDeleteSshPayload_shouldEqualItsBuilderCopy() {
        final GitHubManageDeleteSshPayload fixture = EnterpriseAdminCatalogFixtures.manageDeleteSshPayload();

        assertThat(GitHubManageDeleteSshPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manageDeleteSshResult_shouldEqualItsBuilderCopy() {
        final GitHubManageDeleteSshResult fixture = EnterpriseAdminCatalogFixtures.manageDeleteSshResult();

        assertThat(GitHubManageDeleteSshResultBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manageDownloadUpgradeNodeResult_shouldEqualItsBuilderCopy() {
        final GitHubManageDownloadUpgradeNodeResult fixture =
                EnterpriseAdminCatalogFixtures.manageDownloadUpgradeNodeResult();

        assertThat(GitHubManageDownloadUpgradeNodeResultBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manageDownloadUpgradeOrchestration_shouldEqualItsBuilderCopy() {
        final GitHubManageDownloadUpgradeOrchestration fixture =
                EnterpriseAdminCatalogFixtures.manageDownloadUpgradeOrchestration();

        assertThat(GitHubManageDownloadUpgradeOrchestrationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void manageDownloadUpgradePayload_shouldEqualItsBuilderCopy() {
        final GitHubManageDownloadUpgradePayload fixture =
                EnterpriseAdminCatalogFixtures.manageDownloadUpgradePayload();

        assertThat(GitHubManageDownloadUpgradePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manageLicenseCheck_shouldEqualItsBuilderCopy() {
        final GitHubManageLicenseCheck fixture = EnterpriseAdminCatalogFixtures.manageLicenseCheck();

        assertThat(GitHubManageLicenseCheckBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manageLicenseInfo_shouldEqualItsBuilderCopy() {
        final GitHubManageLicenseInfo fixture = EnterpriseAdminCatalogFixtures.manageLicenseInfo();

        assertThat(GitHubManageLicenseInfoBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manageMaintenanceStatus_shouldEqualItsBuilderCopy() {
        final GitHubManageMaintenanceStatus fixture = EnterpriseAdminCatalogFixtures.manageMaintenanceStatus();

        assertThat(GitHubManageMaintenanceStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manageMaintenanceStatusConnectionService_shouldEqualItsBuilderCopy() {
        final GitHubManageMaintenanceStatusConnectionService fixture =
                EnterpriseAdminCatalogFixtures.manageMaintenanceStatusConnectionService();

        assertThat(GitHubManageMaintenanceStatusConnectionServiceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void manageReplicationStatus_shouldEqualItsBuilderCopy() {
        final GitHubManageReplicationStatus fixture = EnterpriseAdminCatalogFixtures.manageReplicationStatus();

        assertThat(GitHubManageReplicationStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manageReplicationStatusNode_shouldEqualItsBuilderCopy() {
        final GitHubManageReplicationStatusNode fixture = EnterpriseAdminCatalogFixtures.manageReplicationStatusNode();

        assertThat(GitHubManageReplicationStatusNodeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manageReplicationStatusNodeService_shouldEqualItsBuilderCopy() {
        final GitHubManageReplicationStatusNodeService fixture =
                EnterpriseAdminCatalogFixtures.manageReplicationStatusNodeService();

        assertThat(GitHubManageReplicationStatusNodeServiceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void manageRunConfigApplyPayload_shouldEqualItsBuilderCopy() {
        final GitHubManageRunConfigApplyPayload fixture = EnterpriseAdminCatalogFixtures.manageRunConfigApplyPayload();

        assertThat(GitHubManageRunConfigApplyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manageRunConfigApplyResult_shouldEqualItsBuilderCopy() {
        final GitHubManageRunConfigApplyResult fixture = EnterpriseAdminCatalogFixtures.manageRunConfigApplyResult();

        assertThat(GitHubManageRunConfigApplyResultBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manageSetMaintenancePayload_shouldEqualItsBuilderCopy() {
        final GitHubManageSetMaintenancePayload fixture = EnterpriseAdminCatalogFixtures.manageSetMaintenancePayload();

        assertThat(GitHubManageSetMaintenancePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manageSetMaintenanceResult_shouldEqualItsBuilderCopy() {
        final GitHubManageSetMaintenanceResult fixture = EnterpriseAdminCatalogFixtures.manageSetMaintenanceResult();

        assertThat(GitHubManageSetMaintenanceResultBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manageSetSshPayload_shouldEqualItsBuilderCopy() {
        final GitHubManageSetSshPayload fixture = EnterpriseAdminCatalogFixtures.manageSetSshPayload();

        assertThat(GitHubManageSetSshPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manageSetSshResult_shouldEqualItsBuilderCopy() {
        final GitHubManageSetSshResult fixture = EnterpriseAdminCatalogFixtures.manageSetSshResult();

        assertThat(GitHubManageSetSshResultBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manageSettings_shouldEqualItsBuilderCopy() {
        final GitHubManageSettings fixture = EnterpriseAdminCatalogFixtures.manageSettings();

        assertThat(GitHubManageSettingsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manageSettingsAvatar_shouldEqualItsBuilderCopy() {
        final GitHubManageSettingsAvatar fixture = EnterpriseAdminCatalogFixtures.manageSettingsAvatar();

        assertThat(GitHubManageSettingsAvatarBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manageSettingsCas_shouldEqualItsBuilderCopy() {
        final GitHubManageSettingsCas fixture = EnterpriseAdminCatalogFixtures.manageSettingsCas();

        assertThat(GitHubManageSettingsCasBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manageSettingsCollectd_shouldEqualItsBuilderCopy() {
        final GitHubManageSettingsCollectd fixture = EnterpriseAdminCatalogFixtures.manageSettingsCollectd();

        assertThat(GitHubManageSettingsCollectdBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manageSettingsCustomer_shouldEqualItsBuilderCopy() {
        final GitHubManageSettingsCustomer fixture = EnterpriseAdminCatalogFixtures.manageSettingsCustomer();

        assertThat(GitHubManageSettingsCustomerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manageSettingsGithubOauth_shouldEqualItsBuilderCopy() {
        final GitHubManageSettingsGithubOauth fixture = EnterpriseAdminCatalogFixtures.manageSettingsGithubOauth();

        assertThat(GitHubManageSettingsGithubOauthBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manageSettingsGithubSsl_shouldEqualItsBuilderCopy() {
        final GitHubManageSettingsGithubSsl fixture = EnterpriseAdminCatalogFixtures.manageSettingsGithubSsl();

        assertThat(GitHubManageSettingsGithubSslBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manageSettingsLdap_shouldEqualItsBuilderCopy() {
        final GitHubManageSettingsLdap fixture = EnterpriseAdminCatalogFixtures.manageSettingsLdap();

        assertThat(GitHubManageSettingsLdapBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manageSettingsLdapProfile_shouldEqualItsBuilderCopy() {
        final GitHubManageSettingsLdapProfile fixture = EnterpriseAdminCatalogFixtures.manageSettingsLdapProfile();

        assertThat(GitHubManageSettingsLdapProfileBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manageSettingsLdapReconciliation_shouldEqualItsBuilderCopy() {
        final GitHubManageSettingsLdapReconciliation fixture =
                EnterpriseAdminCatalogFixtures.manageSettingsLdapReconciliation();

        assertThat(GitHubManageSettingsLdapReconciliationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void manageSettingsLicense_shouldEqualItsBuilderCopy() {
        final GitHubManageSettingsLicense fixture = EnterpriseAdminCatalogFixtures.manageSettingsLicense();

        assertThat(GitHubManageSettingsLicenseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manageSettingsMapping_shouldEqualItsBuilderCopy() {
        final GitHubManageSettingsMapping fixture = EnterpriseAdminCatalogFixtures.manageSettingsMapping();

        assertThat(GitHubManageSettingsMappingBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manageSettingsNtp_shouldEqualItsBuilderCopy() {
        final GitHubManageSettingsNtp fixture = EnterpriseAdminCatalogFixtures.manageSettingsNtp();

        assertThat(GitHubManageSettingsNtpBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manageSettingsPages_shouldEqualItsBuilderCopy() {
        final GitHubManageSettingsPages fixture = EnterpriseAdminCatalogFixtures.manageSettingsPages();

        assertThat(GitHubManageSettingsPagesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manageSettingsPrometheus_shouldEqualItsBuilderCopy() {
        final GitHubManageSettingsPrometheus fixture = EnterpriseAdminCatalogFixtures.manageSettingsPrometheus();

        assertThat(GitHubManageSettingsPrometheusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manageSettingsSaml_shouldEqualItsBuilderCopy() {
        final GitHubManageSettingsSaml fixture = EnterpriseAdminCatalogFixtures.manageSettingsSaml();

        assertThat(GitHubManageSettingsSamlBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manageSettingsSmtp_shouldEqualItsBuilderCopy() {
        final GitHubManageSettingsSmtp fixture = EnterpriseAdminCatalogFixtures.manageSettingsSmtp();

        assertThat(GitHubManageSettingsSmtpBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manageSettingsSnmp_shouldEqualItsBuilderCopy() {
        final GitHubManageSettingsSnmp fixture = EnterpriseAdminCatalogFixtures.manageSettingsSnmp();

        assertThat(GitHubManageSettingsSnmpBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manageSettingsSyslog_shouldEqualItsBuilderCopy() {
        final GitHubManageSettingsSyslog fixture = EnterpriseAdminCatalogFixtures.manageSettingsSyslog();

        assertThat(GitHubManageSettingsSyslogBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manageSshKey_shouldEqualItsBuilderCopy() {
        final GitHubManageSshKey fixture = EnterpriseAdminCatalogFixtures.manageSshKey();

        assertThat(GitHubManageSshKeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manageSystemRequirements_shouldEqualItsBuilderCopy() {
        final GitHubManageSystemRequirements fixture = EnterpriseAdminCatalogFixtures.manageSystemRequirements();

        assertThat(GitHubManageSystemRequirementsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manageSystemRequirementsNode_shouldEqualItsBuilderCopy() {
        final GitHubManageSystemRequirementsNode fixture =
                EnterpriseAdminCatalogFixtures.manageSystemRequirementsNode();

        assertThat(GitHubManageSystemRequirementsNodeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manageSystemRequirementsNodeRolesStatu_shouldEqualItsBuilderCopy() {
        final GitHubManageSystemRequirementsNodeRolesStatu fixture =
                EnterpriseAdminCatalogFixtures.manageSystemRequirementsNodeRolesStatu();

        assertThat(GitHubManageSystemRequirementsNodeRolesStatuBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void manageUpgradeDownloadStatus_shouldEqualItsBuilderCopy() {
        final GitHubManageUpgradeDownloadStatus fixture = EnterpriseAdminCatalogFixtures.manageUpgradeDownloadStatus();

        assertThat(GitHubManageUpgradeDownloadStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manageUpgradeDownloadStatusNode_shouldEqualItsBuilderCopy() {
        final GitHubManageUpgradeDownloadStatusNode fixture =
                EnterpriseAdminCatalogFixtures.manageUpgradeDownloadStatusNode();

        assertThat(GitHubManageUpgradeDownloadStatusNodeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manageUpgradeDownloadStatusOrchestration_shouldEqualItsBuilderCopy() {
        final GitHubManageUpgradeDownloadStatusOrchestration fixture =
                EnterpriseAdminCatalogFixtures.manageUpgradeDownloadStatusOrchestration();

        assertThat(GitHubManageUpgradeDownloadStatusOrchestrationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void manageUpgradeStatus_shouldEqualItsBuilderCopy() {
        final GitHubManageUpgradeStatus fixture = EnterpriseAdminCatalogFixtures.manageUpgradeStatus();

        assertThat(GitHubManageUpgradeStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manageUpgradeStatusStep_shouldEqualItsBuilderCopy() {
        final GitHubManageUpgradeStatusStep fixture = EnterpriseAdminCatalogFixtures.manageUpgradeStatusStep();

        assertThat(GitHubManageUpgradeStatusStepBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void manageVersion_shouldEqualItsBuilderCopy() {
        final GitHubManageVersion fixture = EnterpriseAdminCatalogFixtures.manageVersion();

        assertThat(GitHubManageVersionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void manageVersionVersion_shouldEqualItsBuilderCopy() {
        final GitHubManageVersionVersion fixture = EnterpriseAdminCatalogFixtures.manageVersionVersion();

        assertThat(GitHubManageVersionVersionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void meta_shouldEqualItsBuilderCopy() {
        final GitHubMeta fixture = EnterpriseAdminCatalogFixtures.meta();

        assertThat(GitHubMetaBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void orgPreReceiveHook_shouldEqualItsBuilderCopy() {
        final GitHubOrgPreReceiveHook fixture = EnterpriseAdminCatalogFixtures.orgPreReceiveHook();

        assertThat(GitHubOrgPreReceiveHookBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void organizationCustomProperty_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationCustomProperty fixture = EnterpriseAdminCatalogFixtures.organizationCustomProperty();

        assertThat(GitHubOrganizationCustomPropertyBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationCustomPropertyPayload_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationCustomPropertyPayload fixture =
                EnterpriseAdminCatalogFixtures.organizationCustomPropertyPayload();

        assertThat(GitHubOrganizationCustomPropertyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void osvVulnerability_shouldEqualItsBuilderCopy() {
        final GitHubOsvVulnerability fixture = EnterpriseAdminCatalogFixtures.osvVulnerability();

        assertThat(GitHubOsvVulnerabilityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void osvVulnerabilityAffected_shouldEqualItsBuilderCopy() {
        final GitHubOsvVulnerabilityAffected fixture = EnterpriseAdminCatalogFixtures.osvVulnerabilityAffected();

        assertThat(GitHubOsvVulnerabilityAffectedBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void osvVulnerabilityAffectedPackage_shouldEqualItsBuilderCopy() {
        final GitHubOsvVulnerabilityAffectedPackage fixture =
                EnterpriseAdminCatalogFixtures.osvVulnerabilityAffectedPackage();

        assertThat(GitHubOsvVulnerabilityAffectedPackageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void osvVulnerabilityAffectedRange_shouldEqualItsBuilderCopy() {
        final GitHubOsvVulnerabilityAffectedRange fixture =
                EnterpriseAdminCatalogFixtures.osvVulnerabilityAffectedRange();

        assertThat(GitHubOsvVulnerabilityAffectedRangeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void osvVulnerabilityAffectedRangeEvent_shouldEqualItsBuilderCopy() {
        final GitHubOsvVulnerabilityAffectedRangeEvent fixture =
                EnterpriseAdminCatalogFixtures.osvVulnerabilityAffectedRangeEvent();

        assertThat(GitHubOsvVulnerabilityAffectedRangeEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void osvVulnerabilityReference_shouldEqualItsBuilderCopy() {
        final GitHubOsvVulnerabilityReference fixture = EnterpriseAdminCatalogFixtures.osvVulnerabilityReference();

        assertThat(GitHubOsvVulnerabilityReferenceBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void osvVulnerabilitySeverity_shouldEqualItsBuilderCopy() {
        final GitHubOsvVulnerabilitySeverity fixture = EnterpriseAdminCatalogFixtures.osvVulnerabilitySeverity();

        assertThat(GitHubOsvVulnerabilitySeverityBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void patchSchema_shouldEqualItsBuilderCopy() {
        final GitHubPatchSchema fixture = EnterpriseAdminCatalogFixtures.patchSchema();

        assertThat(GitHubPatchSchemaBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void patchSchemaOperation_shouldEqualItsBuilderCopy() {
        final GitHubPatchSchemaOperation fixture = EnterpriseAdminCatalogFixtures.patchSchemaOperation();

        assertThat(GitHubPatchSchemaOperationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void patchSecurityAnalysisSettingsForEnterprisePayload_shouldEqualItsBuilderCopy() {
        final GitHubPatchSecurityAnalysisSettingsForEnterprisePayload fixture =
                EnterpriseAdminCatalogFixtures.patchSecurityAnalysisSettingsForEnterprisePayload();

        assertThat(GitHubPatchSecurityAnalysisSettingsForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void preReceiveEnvironment_shouldEqualItsBuilderCopy() {
        final GitHubPreReceiveEnvironment fixture = EnterpriseAdminCatalogFixtures.preReceiveEnvironment();

        assertThat(GitHubPreReceiveEnvironmentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void preReceiveEnvironmentDownload_shouldEqualItsBuilderCopy() {
        final GitHubPreReceiveEnvironmentDownload fixture =
                EnterpriseAdminCatalogFixtures.preReceiveEnvironmentDownload();

        assertThat(GitHubPreReceiveEnvironmentDownloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void preReceiveEnvironmentDownloadStatus_shouldEqualItsBuilderCopy() {
        final GitHubPreReceiveEnvironmentDownloadStatus fixture =
                EnterpriseAdminCatalogFixtures.preReceiveEnvironmentDownloadStatus();

        assertThat(GitHubPreReceiveEnvironmentDownloadStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void preReceiveHook_shouldEqualItsBuilderCopy() {
        final GitHubPreReceiveHook fixture = EnterpriseAdminCatalogFixtures.preReceiveHook();

        assertThat(GitHubPreReceiveHookBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void preReceiveHookEnvironment_shouldEqualItsBuilderCopy() {
        final GitHubPreReceiveHookEnvironment fixture = EnterpriseAdminCatalogFixtures.preReceiveHookEnvironment();

        assertThat(GitHubPreReceiveHookEnvironmentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void preReceiveHookEnvironmentDownload_shouldEqualItsBuilderCopy() {
        final GitHubPreReceiveHookEnvironmentDownload fixture =
                EnterpriseAdminCatalogFixtures.preReceiveHookEnvironmentDownload();

        assertThat(GitHubPreReceiveHookEnvironmentDownloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void preReceiveHookScriptRepository_shouldEqualItsBuilderCopy() {
        final GitHubPreReceiveHookScriptRepository fixture =
                EnterpriseAdminCatalogFixtures.preReceiveHookScriptRepository();

        assertThat(GitHubPreReceiveHookScriptRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void publicKeyFull_shouldEqualItsBuilderCopy() {
        final GitHubPublicKeyFull fixture = EnterpriseAdminCatalogFixtures.publicKeyFull();

        assertThat(GitHubPublicKeyFullBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void removeRepositoryAccessPayload_shouldEqualItsBuilderCopy() {
        final GitHubRemoveRepositoryAccessPayload fixture =
                EnterpriseAdminCatalogFixtures.removeRepositoryAccessPayload();

        assertThat(GitHubRemoveRepositoryAccessPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryPreReceiveHook_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryPreReceiveHook fixture = EnterpriseAdminCatalogFixtures.repositoryPreReceiveHook();

        assertThat(GitHubRepositoryPreReceiveHookBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void revokeAllCredentialAuthorizationsPayload_shouldEqualItsBuilderCopy() {
        final GitHubRevokeAllCredentialAuthorizationsPayload fixture =
                EnterpriseAdminCatalogFixtures.revokeAllCredentialAuthorizationsPayload();

        assertThat(GitHubRevokeAllCredentialAuthorizationsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void revokeAllCredentialAuthorizationsResponse_shouldEqualItsBuilderCopy() {
        final GitHubRevokeAllCredentialAuthorizationsResponse fixture =
                EnterpriseAdminCatalogFixtures.revokeAllCredentialAuthorizationsResponse();

        assertThat(GitHubRevokeAllCredentialAuthorizationsResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void revokeCredentialAuthorizationsForUserPayload_shouldEqualItsBuilderCopy() {
        final GitHubRevokeCredentialAuthorizationsForUserPayload fixture =
                EnterpriseAdminCatalogFixtures.revokeCredentialAuthorizationsForUserPayload();

        assertThat(GitHubRevokeCredentialAuthorizationsForUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void revokeCredentialAuthorizationsForUserResponse_shouldEqualItsBuilderCopy() {
        final GitHubRevokeCredentialAuthorizationsForUserResponse fixture =
                EnterpriseAdminCatalogFixtures.revokeCredentialAuthorizationsForUserResponse();

        assertThat(GitHubRevokeCredentialAuthorizationsForUserResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void revokeCredentialTypeForEnterprisePayload_shouldEqualItsBuilderCopy() {
        final GitHubRevokeCredentialTypeForEnterprisePayload fixture =
                EnterpriseAdminCatalogFixtures.revokeCredentialTypeForEnterprisePayload();

        assertThat(GitHubRevokeCredentialTypeForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void revokeCredentialTypeForEnterpriseResponse_shouldEqualItsBuilderCopy() {
        final GitHubRevokeCredentialTypeForEnterpriseResponse fixture =
                EnterpriseAdminCatalogFixtures.revokeCredentialTypeForEnterpriseResponse();

        assertThat(GitHubRevokeCredentialTypeForEnterpriseResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void revokeCredentialTypeForUserPayload_shouldEqualItsBuilderCopy() {
        final GitHubRevokeCredentialTypeForUserPayload fixture =
                EnterpriseAdminCatalogFixtures.revokeCredentialTypeForUserPayload();

        assertThat(GitHubRevokeCredentialTypeForUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void revokeCredentialTypeForUserResponse_shouldEqualItsBuilderCopy() {
        final GitHubRevokeCredentialTypeForUserResponse fixture =
                EnterpriseAdminCatalogFixtures.revokeCredentialTypeForUserResponse();

        assertThat(GitHubRevokeCredentialTypeForUserResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void revokeDelegatedCredentialAuthorizationsFilter_shouldEqualItsBuilderCopy() {
        final GitHubRevokeDelegatedCredentialAuthorizationsFilter fixture =
                EnterpriseAdminCatalogFixtures.revokeDelegatedCredentialAuthorizationsFilter();

        assertThat(GitHubRevokeDelegatedCredentialAuthorizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void revokeDelegatedCredentialAuthorizationsResponse_shouldEqualItsBuilderCopy() {
        final GitHubRevokeDelegatedCredentialAuthorizationsResponse fixture =
                EnterpriseAdminCatalogFixtures.revokeDelegatedCredentialAuthorizationsResponse();

        assertThat(GitHubRevokeDelegatedCredentialAuthorizationsResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void scimEnterpriseGroup_shouldEqualItsBuilderCopy() {
        final GitHubScimEnterpriseGroup fixture = EnterpriseAdminCatalogFixtures.scimEnterpriseGroup();

        assertThat(GitHubScimEnterpriseGroupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void scimEnterpriseGroupList_shouldEqualItsBuilderCopy() {
        final GitHubScimEnterpriseGroupList fixture = EnterpriseAdminCatalogFixtures.scimEnterpriseGroupList();

        assertThat(GitHubScimEnterpriseGroupListBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void scimEnterpriseGroupMember_shouldEqualItsBuilderCopy() {
        final GitHubScimEnterpriseGroupMember fixture = EnterpriseAdminCatalogFixtures.scimEnterpriseGroupMember();

        assertThat(GitHubScimEnterpriseGroupMemberBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void scimEnterpriseGroupResponse_shouldEqualItsBuilderCopy() {
        final GitHubScimEnterpriseGroupResponse fixture = EnterpriseAdminCatalogFixtures.scimEnterpriseGroupResponse();

        assertThat(GitHubScimEnterpriseGroupResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void scimEnterpriseUser_shouldEqualItsBuilderCopy() {
        final GitHubScimEnterpriseUser fixture = EnterpriseAdminCatalogFixtures.scimEnterpriseUser();

        assertThat(GitHubScimEnterpriseUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void scimEnterpriseUserGroup_shouldEqualItsBuilderCopy() {
        final GitHubScimEnterpriseUserGroup fixture = EnterpriseAdminCatalogFixtures.scimEnterpriseUserGroup();

        assertThat(GitHubScimEnterpriseUserGroupBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void scimEnterpriseUserList_shouldEqualItsBuilderCopy() {
        final GitHubScimEnterpriseUserList fixture = EnterpriseAdminCatalogFixtures.scimEnterpriseUserList();

        assertThat(GitHubScimEnterpriseUserListBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void scimEnterpriseUserResponse_shouldEqualItsBuilderCopy() {
        final GitHubScimEnterpriseUserResponse fixture = EnterpriseAdminCatalogFixtures.scimEnterpriseUserResponse();

        assertThat(GitHubScimEnterpriseUserResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void serverStatistics_shouldEqualItsBuilderCopy() {
        final GitHubServerStatistics fixture = EnterpriseAdminCatalogFixtures.serverStatistics();

        assertThat(GitHubServerStatisticsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void serverStatisticsActions_shouldEqualItsBuilderCopy() {
        final GitHubServerStatisticsActions fixture = EnterpriseAdminCatalogFixtures.serverStatisticsActions();

        assertThat(GitHubServerStatisticsActionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void serverStatisticsDormantUsers_shouldEqualItsBuilderCopy() {
        final GitHubServerStatisticsDormantUsers fixture =
                EnterpriseAdminCatalogFixtures.serverStatisticsDormantUsers();

        assertThat(GitHubServerStatisticsDormantUsersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void serverStatisticsGheStats_shouldEqualItsBuilderCopy() {
        final GitHubServerStatisticsGheStats fixture = EnterpriseAdminCatalogFixtures.serverStatisticsGheStats();

        assertThat(GitHubServerStatisticsGheStatsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void serverStatisticsGheStatsComments_shouldEqualItsBuilderCopy() {
        final GitHubServerStatisticsGheStatsComments fixture =
                EnterpriseAdminCatalogFixtures.serverStatisticsGheStatsComments();

        assertThat(GitHubServerStatisticsGheStatsCommentsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void serverStatisticsGheStatsGists_shouldEqualItsBuilderCopy() {
        final GitHubServerStatisticsGheStatsGists fixture =
                EnterpriseAdminCatalogFixtures.serverStatisticsGheStatsGists();

        assertThat(GitHubServerStatisticsGheStatsGistsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void serverStatisticsGheStatsHooks_shouldEqualItsBuilderCopy() {
        final GitHubServerStatisticsGheStatsHooks fixture =
                EnterpriseAdminCatalogFixtures.serverStatisticsGheStatsHooks();

        assertThat(GitHubServerStatisticsGheStatsHooksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void serverStatisticsGheStatsIssues_shouldEqualItsBuilderCopy() {
        final GitHubServerStatisticsGheStatsIssues fixture =
                EnterpriseAdminCatalogFixtures.serverStatisticsGheStatsIssues();

        assertThat(GitHubServerStatisticsGheStatsIssuesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void serverStatisticsGheStatsMilestones_shouldEqualItsBuilderCopy() {
        final GitHubServerStatisticsGheStatsMilestones fixture =
                EnterpriseAdminCatalogFixtures.serverStatisticsGheStatsMilestones();

        assertThat(GitHubServerStatisticsGheStatsMilestonesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void serverStatisticsGheStatsOrgs_shouldEqualItsBuilderCopy() {
        final GitHubServerStatisticsGheStatsOrgs fixture =
                EnterpriseAdminCatalogFixtures.serverStatisticsGheStatsOrgs();

        assertThat(GitHubServerStatisticsGheStatsOrgsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void serverStatisticsGheStatsPages_shouldEqualItsBuilderCopy() {
        final GitHubServerStatisticsGheStatsPages fixture =
                EnterpriseAdminCatalogFixtures.serverStatisticsGheStatsPages();

        assertThat(GitHubServerStatisticsGheStatsPagesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void serverStatisticsGheStatsPulls_shouldEqualItsBuilderCopy() {
        final GitHubServerStatisticsGheStatsPulls fixture =
                EnterpriseAdminCatalogFixtures.serverStatisticsGheStatsPulls();

        assertThat(GitHubServerStatisticsGheStatsPullsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void serverStatisticsGheStatsRepos_shouldEqualItsBuilderCopy() {
        final GitHubServerStatisticsGheStatsRepos fixture =
                EnterpriseAdminCatalogFixtures.serverStatisticsGheStatsRepos();

        assertThat(GitHubServerStatisticsGheStatsReposBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void serverStatisticsGheStatsUsers_shouldEqualItsBuilderCopy() {
        final GitHubServerStatisticsGheStatsUsers fixture =
                EnterpriseAdminCatalogFixtures.serverStatisticsGheStatsUsers();

        assertThat(GitHubServerStatisticsGheStatsUsersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void serverStatisticsGithubConnect_shouldEqualItsBuilderCopy() {
        final GitHubServerStatisticsGithubConnect fixture =
                EnterpriseAdminCatalogFixtures.serverStatisticsGithubConnect();

        assertThat(GitHubServerStatisticsGithubConnectBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void serverStatisticsPackages_shouldEqualItsBuilderCopy() {
        final GitHubServerStatisticsPackages fixture = EnterpriseAdminCatalogFixtures.serverStatisticsPackages();

        assertThat(GitHubServerStatisticsPackagesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void serverStatisticsPackagesEcosystem_shouldEqualItsBuilderCopy() {
        final GitHubServerStatisticsPackagesEcosystem fixture =
                EnterpriseAdminCatalogFixtures.serverStatisticsPackagesEcosystem();

        assertThat(GitHubServerStatisticsPackagesEcosystemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void splunkConfig_shouldEqualItsBuilderCopy() {
        final GitHubSplunkConfig fixture = EnterpriseAdminCatalogFixtures.splunkConfig();

        assertThat(GitHubSplunkConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void suspendUserPayload_shouldEqualItsBuilderCopy() {
        final GitHubSuspendUserPayload fixture = EnterpriseAdminCatalogFixtures.suspendUserPayload();

        assertThat(GitHubSuspendUserPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void syncEnterpriseInnersourceVulnerabilitiesPayload_shouldEqualItsBuilderCopy() {
        final GitHubSyncEnterpriseInnersourceVulnerabilitiesPayload fixture =
                EnterpriseAdminCatalogFixtures.syncEnterpriseInnersourceVulnerabilitiesPayload();

        assertThat(GitHubSyncEnterpriseInnersourceVulnerabilitiesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void syncLdapMappingForTeam_shouldEqualItsBuilderCopy() {
        final GitHubSyncLdapMappingForTeam fixture = EnterpriseAdminCatalogFixtures.syncLdapMappingForTeam();

        assertThat(GitHubSyncLdapMappingForTeamBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void syncLdapMappingForUser_shouldEqualItsBuilderCopy() {
        final GitHubSyncLdapMappingForUser fixture = EnterpriseAdminCatalogFixtures.syncLdapMappingForUser();

        assertThat(GitHubSyncLdapMappingForUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void unsuspendUserPayload_shouldEqualItsBuilderCopy() {
        final GitHubUnsuspendUserPayload fixture = EnterpriseAdminCatalogFixtures.unsuspendUserPayload();

        assertThat(GitHubUnsuspendUserPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateAuditLogStreamEmptyVendorSpecific_shouldEqualItsBuilderCopy() {
        final GitHubUpdateAuditLogStreamEmptyVendorSpecific fixture =
                EnterpriseAdminCatalogFixtures.updateAuditLogStreamEmptyVendorSpecific();

        assertThat(GitHubUpdateAuditLogStreamEmptyVendorSpecificBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateAuditLogStreamPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateAuditLogStreamPayload fixture = EnterpriseAdminCatalogFixtures.updateAuditLogStreamPayload();

        assertThat(GitHubUpdateAuditLogStreamPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseAppsModelPoliciesModel_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterpriseAppsModelPoliciesModel fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseAppsModelPoliciesModel();

        assertThat(GitHubUpdateEnterpriseAppsModelPoliciesModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseAppsModelPoliciesPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterpriseAppsModelPoliciesPayload fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseAppsModelPoliciesPayload();

        assertThat(GitHubUpdateEnterpriseAppsModelPoliciesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseAppsModelPoliciesResponse_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterpriseAppsModelPoliciesResponse fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseAppsModelPoliciesResponse();

        assertThat(GitHubUpdateEnterpriseAppsModelPoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseAppsModelPoliciesResponseModel_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterpriseAppsModelPoliciesResponseModel fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseAppsModelPoliciesResponseModel();

        assertThat(GitHubUpdateEnterpriseAppsModelPoliciesResponseModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseFeaturePoliciesDefaultAvailability_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailability fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseFeaturePoliciesDefaultAvailability();

        assertThat(GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseFeaturePoliciesPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterpriseFeaturePoliciesPayload fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseFeaturePoliciesPayload();

        assertThat(GitHubUpdateEnterpriseFeaturePoliciesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseFeaturePoliciesResponse_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterpriseFeaturePoliciesResponse fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseFeaturePoliciesResponse();

        assertThat(GitHubUpdateEnterpriseFeaturePoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseFeaturePoliciesResponseDefaultAvailability_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailability fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseFeaturePoliciesResponseDefaultAvailability();

        assertThat(GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseFusionModelPoliciesModel_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterpriseFusionModelPoliciesModel fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseFusionModelPoliciesModel();

        assertThat(GitHubUpdateEnterpriseFusionModelPoliciesModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseFusionModelPoliciesPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterpriseFusionModelPoliciesPayload fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseFusionModelPoliciesPayload();

        assertThat(GitHubUpdateEnterpriseFusionModelPoliciesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseFusionModelPoliciesResponse_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterpriseFusionModelPoliciesResponse fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseFusionModelPoliciesResponse();

        assertThat(GitHubUpdateEnterpriseFusionModelPoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseFusionModelPoliciesResponseModel_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterpriseFusionModelPoliciesResponseModel fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseFusionModelPoliciesResponseModel();

        assertThat(GitHubUpdateEnterpriseFusionModelPoliciesResponseModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseModelPoliciesPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterpriseModelPoliciesPayload fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesPayload();

        assertThat(GitHubUpdateEnterpriseModelPoliciesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseModelPoliciesPayloadDefaultAvailability_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailability fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesPayloadDefaultAvailability();

        assertThat(GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseModelPoliciesPayloadModel_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterpriseModelPoliciesPayloadModel fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesPayloadModel();

        assertThat(GitHubUpdateEnterpriseModelPoliciesPayloadModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseModelPoliciesResponse_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterpriseModelPoliciesResponse fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesResponse();

        assertThat(GitHubUpdateEnterpriseModelPoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseModelPoliciesResponseDefaultAvailability_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailability fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesResponseDefaultAvailability();

        assertThat(GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseModelPoliciesResponseModel_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterpriseModelPoliciesResponseModel fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesResponseModel();

        assertThat(GitHubUpdateEnterpriseModelPoliciesResponseModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseRulesetPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterpriseRulesetPayload fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseRulesetPayload();

        assertThat(GitHubUpdateEnterpriseRulesetPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseTeamModelPoliciesModel_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterpriseTeamModelPoliciesModel fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseTeamModelPoliciesModel();

        assertThat(GitHubUpdateEnterpriseTeamModelPoliciesModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseTeamModelPoliciesPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterpriseTeamModelPoliciesPayload fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseTeamModelPoliciesPayload();

        assertThat(GitHubUpdateEnterpriseTeamModelPoliciesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseTeamModelPoliciesResponse_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterpriseTeamModelPoliciesResponse fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseTeamModelPoliciesResponse();

        assertThat(GitHubUpdateEnterpriseTeamModelPoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseTeamModelPoliciesResponseModel_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterpriseTeamModelPoliciesResponseModel fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseTeamModelPoliciesResponseModel();

        assertThat(GitHubUpdateEnterpriseTeamModelPoliciesResponseModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateGlobalWebhookPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateGlobalWebhookPayload fixture = EnterpriseAdminCatalogFixtures.updateGlobalWebhookPayload();

        assertThat(GitHubUpdateGlobalWebhookPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateGlobalWebhookPayloadConfig_shouldEqualItsBuilderCopy() {
        final GitHubUpdateGlobalWebhookPayloadConfig fixture =
                EnterpriseAdminCatalogFixtures.updateGlobalWebhookPayloadConfig();

        assertThat(GitHubUpdateGlobalWebhookPayloadConfigBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateLdapMappingForTeamPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateLdapMappingForTeamPayload fixture =
                EnterpriseAdminCatalogFixtures.updateLdapMappingForTeamPayload();

        assertThat(GitHubUpdateLdapMappingForTeamPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateLdapMappingForUserPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateLdapMappingForUserPayload fixture =
                EnterpriseAdminCatalogFixtures.updateLdapMappingForUserPayload();

        assertThat(GitHubUpdateLdapMappingForUserPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateNetworkConfigurationForEnterprisePayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateNetworkConfigurationForEnterprisePayload fixture =
                EnterpriseAdminCatalogFixtures.updateNetworkConfigurationForEnterprisePayload();

        assertThat(GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateOrgName_shouldEqualItsBuilderCopy() {
        final GitHubUpdateOrgName fixture = EnterpriseAdminCatalogFixtures.updateOrgName();

        assertThat(GitHubUpdateOrgNameBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateOrgNamePayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateOrgNamePayload fixture = EnterpriseAdminCatalogFixtures.updateOrgNamePayload();

        assertThat(GitHubUpdateOrgNamePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updatePreReceiveEnvironmentPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdatePreReceiveEnvironmentPayload fixture =
                EnterpriseAdminCatalogFixtures.updatePreReceiveEnvironmentPayload();

        assertThat(GitHubUpdatePreReceiveEnvironmentPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updatePreReceiveHookEnforcementForOrgPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdatePreReceiveHookEnforcementForOrgPayload fixture =
                EnterpriseAdminCatalogFixtures.updatePreReceiveHookEnforcementForOrgPayload();

        assertThat(GitHubUpdatePreReceiveHookEnforcementForOrgPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updatePreReceiveHookEnforcementForRepoPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdatePreReceiveHookEnforcementForRepoPayload fixture =
                EnterpriseAdminCatalogFixtures.updatePreReceiveHookEnforcementForRepoPayload();

        assertThat(GitHubUpdatePreReceiveHookEnforcementForRepoPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updatePreReceiveHookPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdatePreReceiveHookPayload fixture = EnterpriseAdminCatalogFixtures.updatePreReceiveHookPayload();

        assertThat(GitHubUpdatePreReceiveHookPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateUsernameForUserPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateUsernameForUserPayload fixture =
                EnterpriseAdminCatalogFixtures.updateUsernameForUserPayload();

        assertThat(GitHubUpdateUsernameForUserPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateUsernameForUserResponse_shouldEqualItsBuilderCopy() {
        final GitHubUpdateUsernameForUserResponse fixture =
                EnterpriseAdminCatalogFixtures.updateUsernameForUserResponse();

        assertThat(GitHubUpdateUsernameForUserResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateVssManualMatchPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateVssManualMatchPayload fixture = EnterpriseAdminCatalogFixtures.updateVssManualMatchPayload();

        assertThat(GitHubUpdateVssManualMatchPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void userEmail_shouldEqualItsBuilderCopy() {
        final GitHubUserEmail fixture = EnterpriseAdminCatalogFixtures.userEmail();

        assertThat(GitHubUserEmailBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userEmailResponse_shouldEqualItsBuilderCopy() {
        final GitHubUserEmailResponse fixture = EnterpriseAdminCatalogFixtures.userEmailResponse();

        assertThat(GitHubUserEmailResponseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userName_shouldEqualItsBuilderCopy() {
        final GitHubUserName fixture = EnterpriseAdminCatalogFixtures.userName();

        assertThat(GitHubUserNameBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userNameResponse_shouldEqualItsBuilderCopy() {
        final GitHubUserNameResponse fixture = EnterpriseAdminCatalogFixtures.userNameResponse();

        assertThat(GitHubUserNameResponseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userResponse_shouldEqualItsBuilderCopy() {
        final GitHubUserResponse fixture = EnterpriseAdminCatalogFixtures.userResponse();

        assertThat(GitHubUserResponseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userRole_shouldEqualItsBuilderCopy() {
        final GitHubUserRole fixture = EnterpriseAdminCatalogFixtures.userRole();

        assertThat(GitHubUserRoleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void visualStudioSubscriptionAssignment_shouldEqualItsBuilderCopy() {
        final GitHubVisualStudioSubscriptionAssignment fixture =
                EnterpriseAdminCatalogFixtures.visualStudioSubscriptionAssignment();

        assertThat(GitHubVisualStudioSubscriptionAssignmentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void visualStudioSubscriptionsPage_shouldEqualItsBuilderCopy() {
        final GitHubVisualStudioSubscriptionsPage fixture =
                EnterpriseAdminCatalogFixtures.visualStudioSubscriptionsPage();

        assertThat(GitHubVisualStudioSubscriptionsPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
