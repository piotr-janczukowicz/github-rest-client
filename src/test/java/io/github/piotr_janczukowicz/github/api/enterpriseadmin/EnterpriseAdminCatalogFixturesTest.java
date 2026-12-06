package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class EnterpriseAdminCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAccessibleRepositoryIsCopied() {
        final GitHubAccessibleRepository fixture = EnterpriseAdminCatalogFixtures.accessibleRepository();

        assertThat(GitHubAccessibleRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAmazonS3AccessKeysConfigIsCopied() {
        final GitHubAmazonS3AccessKeysConfig fixture = EnterpriseAdminCatalogFixtures.amazonS3AccessKeysConfig();

        assertThat(GitHubAmazonS3AccessKeysConfigBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAmazonS3OidcConfigIsCopied() {
        final GitHubAmazonS3OidcConfig fixture = EnterpriseAdminCatalogFixtures.amazonS3OidcConfig();

        assertThat(GitHubAmazonS3OidcConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuditLogStreamKeyIsCopied() {
        final GitHubAuditLogStreamKey fixture = EnterpriseAdminCatalogFixtures.auditLogStreamKey();

        assertThat(GitHubAuditLogStreamKeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAzureBlobConfigIsCopied() {
        final GitHubAzureBlobConfig fixture = EnterpriseAdminCatalogFixtures.azureBlobConfig();

        assertThat(GitHubAzureBlobConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAzureHubConfigIsCopied() {
        final GitHubAzureHubConfig fixture = EnterpriseAdminCatalogFixtures.azureHubConfig();

        assertThat(GitHubAzureHubConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenChangeRepositoryAccessSelectionPayloadIsCopied() {
        final GitHubChangeRepositoryAccessSelectionPayload fixture =
                EnterpriseAdminCatalogFixtures.changeRepositoryAccessSelectionPayload();

        assertThat(GitHubChangeRepositoryAccessSelectionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateAuditLogStreamPayloadIsCopied() {
        final GitHubCreateAuditLogStreamPayload fixture = EnterpriseAdminCatalogFixtures.createAuditLogStreamPayload();

        assertThat(GitHubCreateAuditLogStreamPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateEnterpriseRulesetPayloadIsCopied() {
        final GitHubCreateEnterpriseRulesetPayload fixture =
                EnterpriseAdminCatalogFixtures.createEnterpriseRulesetPayload();

        assertThat(GitHubCreateEnterpriseRulesetPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateEnterpriseTokenInventoryExportPayloadIsCopied() {
        final GitHubCreateEnterpriseTokenInventoryExportPayload fixture =
                EnterpriseAdminCatalogFixtures.createEnterpriseTokenInventoryExportPayload();

        assertThat(GitHubCreateEnterpriseTokenInventoryExportPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateGlobalWebhookPayloadIsCopied() {
        final GitHubCreateGlobalWebhookPayload fixture = EnterpriseAdminCatalogFixtures.createGlobalWebhookPayload();

        assertThat(GitHubCreateGlobalWebhookPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateGlobalWebhookPayloadConfigIsCopied() {
        final GitHubCreateGlobalWebhookPayloadConfig fixture =
                EnterpriseAdminCatalogFixtures.createGlobalWebhookPayloadConfig();

        assertThat(GitHubCreateGlobalWebhookPayloadConfigBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateImpersonationOAuthTokenPayloadIsCopied() {
        final GitHubCreateImpersonationOAuthTokenPayload fixture =
                EnterpriseAdminCatalogFixtures.createImpersonationOAuthTokenPayload();

        assertThat(GitHubCreateImpersonationOAuthTokenPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateInstallationPayloadIsCopied() {
        final GitHubCreateInstallationPayload fixture = EnterpriseAdminCatalogFixtures.createInstallationPayload();

        assertThat(GitHubCreateInstallationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateNetworkConfigurationForEnterprisePayloadIsCopied() {
        final GitHubCreateNetworkConfigurationForEnterprisePayload fixture =
                EnterpriseAdminCatalogFixtures.createNetworkConfigurationForEnterprisePayload();

        assertThat(GitHubCreateNetworkConfigurationForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrUpdateEnterpriseDefinitionsPayloadIsCopied() {
        final GitHubCreateOrUpdateEnterpriseDefinitionsPayload fixture =
                EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseDefinitionsPayload();

        assertThat(GitHubCreateOrUpdateEnterpriseDefinitionsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrUpdateEnterpriseValuesPayloadIsCopied() {
        final GitHubCreateOrUpdateEnterpriseValuesPayload fixture =
                EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseValuesPayload();

        assertThat(GitHubCreateOrUpdateEnterpriseValuesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrgPayloadIsCopied() {
        final GitHubCreateOrgPayload fixture = EnterpriseAdminCatalogFixtures.createOrgPayload();

        assertThat(GitHubCreateOrgPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreatePreReceiveEnvironmentPayloadIsCopied() {
        final GitHubCreatePreReceiveEnvironmentPayload fixture =
                EnterpriseAdminCatalogFixtures.createPreReceiveEnvironmentPayload();

        assertThat(GitHubCreatePreReceiveEnvironmentPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreatePreReceiveHookPayloadIsCopied() {
        final GitHubCreatePreReceiveHookPayload fixture = EnterpriseAdminCatalogFixtures.createPreReceiveHookPayload();

        assertThat(GitHubCreatePreReceiveHookPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateUserPayloadIsCopied() {
        final GitHubCreateUserPayload fixture = EnterpriseAdminCatalogFixtures.createUserPayload();

        assertThat(GitHubCreateUserPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCustomPropertiesCreateOrUpdateEnterpriseDefinitionsPayloadIsCopied() {
        final GitHubCustomPropertiesCreateOrUpdateEnterpriseDefinitionsPayload fixture =
                EnterpriseAdminCatalogFixtures.customPropertiesCreateOrUpdateEnterpriseDefinitionsPayload();

        assertThat(GitHubCustomPropertiesCreateOrUpdateEnterpriseDefinitionsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCustomPropertyBaseIsCopied() {
        final GitHubCustomPropertyBase fixture = EnterpriseAdminCatalogFixtures.customPropertyBase();

        assertThat(GitHubCustomPropertyBaseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDatadogConfigIsCopied() {
        final GitHubDatadogConfig fixture = EnterpriseAdminCatalogFixtures.datadogConfig();

        assertThat(GitHubDatadogConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseAccessRestrictionsIsCopied() {
        final GitHubEnterpriseAccessRestrictions fixture =
                EnterpriseAdminCatalogFixtures.enterpriseAccessRestrictions();

        assertThat(GitHubEnterpriseAccessRestrictionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseCommentOverviewIsCopied() {
        final GitHubEnterpriseCommentOverview fixture = EnterpriseAdminCatalogFixtures.enterpriseCommentOverview();

        assertThat(GitHubEnterpriseCommentOverviewBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseGistOverviewIsCopied() {
        final GitHubEnterpriseGistOverview fixture = EnterpriseAdminCatalogFixtures.enterpriseGistOverview();

        assertThat(GitHubEnterpriseGistOverviewBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseHookOverviewIsCopied() {
        final GitHubEnterpriseHookOverview fixture = EnterpriseAdminCatalogFixtures.enterpriseHookOverview();

        assertThat(GitHubEnterpriseHookOverviewBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseIssueOverviewIsCopied() {
        final GitHubEnterpriseIssueOverview fixture = EnterpriseAdminCatalogFixtures.enterpriseIssueOverview();

        assertThat(GitHubEnterpriseIssueOverviewBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseMilestoneOverviewIsCopied() {
        final GitHubEnterpriseMilestoneOverview fixture = EnterpriseAdminCatalogFixtures.enterpriseMilestoneOverview();

        assertThat(GitHubEnterpriseMilestoneOverviewBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseNetworkConfigurationsPageIsCopied() {
        final GitHubEnterpriseNetworkConfigurationsPage fixture =
                EnterpriseAdminCatalogFixtures.enterpriseNetworkConfigurationsPage();

        assertThat(GitHubEnterpriseNetworkConfigurationsPageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseOrgPropertyValuesIsCopied() {
        final GitHubEnterpriseOrgPropertyValues fixture = EnterpriseAdminCatalogFixtures.enterpriseOrgPropertyValues();

        assertThat(GitHubEnterpriseOrgPropertyValuesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseOrganizationInstallationIsCopied() {
        final GitHubEnterpriseOrganizationInstallation fixture =
                EnterpriseAdminCatalogFixtures.enterpriseOrganizationInstallation();

        assertThat(GitHubEnterpriseOrganizationInstallationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseOrganizationOverviewIsCopied() {
        final GitHubEnterpriseOrganizationOverview fixture =
                EnterpriseAdminCatalogFixtures.enterpriseOrganizationOverview();

        assertThat(GitHubEnterpriseOrganizationOverviewBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseOverviewIsCopied() {
        final GitHubEnterpriseOverview fixture = EnterpriseAdminCatalogFixtures.enterpriseOverview();

        assertThat(GitHubEnterpriseOverviewBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseOverviewPagesIsCopied() {
        final GitHubEnterpriseOverviewPages fixture = EnterpriseAdminCatalogFixtures.enterpriseOverviewPages();

        assertThat(GitHubEnterpriseOverviewPagesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterprisePageOverviewIsCopied() {
        final GitHubEnterprisePageOverview fixture = EnterpriseAdminCatalogFixtures.enterprisePageOverview();

        assertThat(GitHubEnterprisePageOverviewBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterprisePullRequestOverviewIsCopied() {
        final GitHubEnterprisePullRequestOverview fixture =
                EnterpriseAdminCatalogFixtures.enterprisePullRequestOverview();

        assertThat(GitHubEnterprisePullRequestOverviewBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseRepositoryOverviewIsCopied() {
        final GitHubEnterpriseRepositoryOverview fixture =
                EnterpriseAdminCatalogFixtures.enterpriseRepositoryOverview();

        assertThat(GitHubEnterpriseRepositoryOverviewBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseRoleIsCopied() {
        final GitHubEnterpriseRole fixture = EnterpriseAdminCatalogFixtures.enterpriseRole();

        assertThat(GitHubEnterpriseRoleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseRoleListIsCopied() {
        final GitHubEnterpriseRoleList fixture = EnterpriseAdminCatalogFixtures.enterpriseRoleList();

        assertThat(GitHubEnterpriseRoleListBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseRulesetConditionsIsCopied() {
        final GitHubEnterpriseRulesetConditions fixture = EnterpriseAdminCatalogFixtures.enterpriseRulesetConditions();

        assertThat(GitHubEnterpriseRulesetConditionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseSecurityAnalysisSettingsIsCopied() {
        final GitHubEnterpriseSecurityAnalysisSettings fixture =
                EnterpriseAdminCatalogFixtures.enterpriseSecurityAnalysisSettings();

        assertThat(GitHubEnterpriseSecurityAnalysisSettingsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseSecurityProductsOverviewIsCopied() {
        final GitHubEnterpriseSecurityProductsOverview fixture =
                EnterpriseAdminCatalogFixtures.enterpriseSecurityProductsOverview();

        assertThat(GitHubEnterpriseSecurityProductsOverviewBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseTokenInventoryExportIsCopied() {
        final GitHubEnterpriseTokenInventoryExport fixture =
                EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryExport();

        assertThat(GitHubEnterpriseTokenInventoryExportBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseTokenInventoryItemIsCopied() {
        final GitHubEnterpriseTokenInventoryItem fixture =
                EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryItem();

        assertThat(GitHubEnterpriseTokenInventoryItemBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseTokenInventoryItemApplicationIsCopied() {
        final GitHubEnterpriseTokenInventoryItemApplication fixture =
                EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryItemApplication();

        assertThat(GitHubEnterpriseTokenInventoryItemApplicationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseTokenInventoryItemAuthorizedOrganizationIsCopied() {
        final GitHubEnterpriseTokenInventoryItemAuthorizedOrganization fixture =
                EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryItemAuthorizedOrganization();

        assertThat(GitHubEnterpriseTokenInventoryItemAuthorizedOrganizationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseTokenInventoryItemOwnerIsCopied() {
        final GitHubEnterpriseTokenInventoryItemOwner fixture =
                EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryItemOwner();

        assertThat(GitHubEnterpriseTokenInventoryItemOwnerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseUserOverviewIsCopied() {
        final GitHubEnterpriseUserOverview fixture = EnterpriseAdminCatalogFixtures.enterpriseUserOverview();

        assertThat(GitHubEnterpriseUserOverviewBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseUserRoleAssignmentIsCopied() {
        final GitHubEnterpriseUserRoleAssignment fixture =
                EnterpriseAdminCatalogFixtures.enterpriseUserRoleAssignment();

        assertThat(GitHubEnterpriseUserRoleAssignmentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenExternalVulnerabilitySyncAcceptedIsCopied() {
        final GitHubExternalVulnerabilitySyncAccepted fixture =
                EnterpriseAdminCatalogFixtures.externalVulnerabilitySyncAccepted();

        assertThat(GitHubExternalVulnerabilitySyncAcceptedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenExternalVulnerabilitySyncResultIsCopied() {
        final GitHubExternalVulnerabilitySyncResult fixture =
                EnterpriseAdminCatalogFixtures.externalVulnerabilitySyncResult();

        assertThat(GitHubExternalVulnerabilitySyncResultBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenExternalVulnerabilitySyncResultItemIsCopied() {
        final GitHubExternalVulnerabilitySyncResultItem fixture =
                EnterpriseAdminCatalogFixtures.externalVulnerabilitySyncResultItem();

        assertThat(GitHubExternalVulnerabilitySyncResultItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenExternalVulnerabilitySyncStatusIsCopied() {
        final GitHubExternalVulnerabilitySyncStatus fixture =
                EnterpriseAdminCatalogFixtures.externalVulnerabilitySyncStatus();

        assertThat(GitHubExternalVulnerabilitySyncStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetAuditLogFilterIsCopied() {
        final GitHubGetAuditLogFilter fixture = EnterpriseAdminCatalogFixtures.getAuditLogFilter();

        assertThat(GitHubGetAuditLogFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetAuditLogStreamConfigIsCopied() {
        final GitHubGetAuditLogStreamConfig fixture = EnterpriseAdminCatalogFixtures.getAuditLogStreamConfig();

        assertThat(GitHubGetAuditLogStreamConfigBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetAuditLogStreamConfigsItemIsCopied() {
        final GitHubGetAuditLogStreamConfigsItem fixture =
                EnterpriseAdminCatalogFixtures.getAuditLogStreamConfigsItem();

        assertThat(GitHubGetAuditLogStreamConfigsItemBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetConfigNodesFilterIsCopied() {
        final GitHubGetConfigNodesFilter fixture = EnterpriseAdminCatalogFixtures.getConfigNodesFilter();

        assertThat(GitHubGetConfigNodesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetConsumedLicensesIsCopied() {
        final GitHubGetConsumedLicenses fixture = EnterpriseAdminCatalogFixtures.getConsumedLicenses();

        assertThat(GitHubGetConsumedLicensesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetConsumedLicensesUserIsCopied() {
        final GitHubGetConsumedLicensesUser fixture = EnterpriseAdminCatalogFixtures.getConsumedLicensesUser();

        assertThat(GitHubGetConsumedLicensesUserBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetEnterpriseAppsModelPoliciesResponseIsCopied() {
        final GitHubGetEnterpriseAppsModelPoliciesResponse fixture =
                EnterpriseAdminCatalogFixtures.getEnterpriseAppsModelPoliciesResponse();

        assertThat(GitHubGetEnterpriseAppsModelPoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetEnterpriseAppsModelPoliciesResponseModelIsCopied() {
        final GitHubGetEnterpriseAppsModelPoliciesResponseModel fixture =
                EnterpriseAdminCatalogFixtures.getEnterpriseAppsModelPoliciesResponseModel();

        assertThat(GitHubGetEnterpriseAppsModelPoliciesResponseModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetEnterpriseFeaturePoliciesResponseIsCopied() {
        final GitHubGetEnterpriseFeaturePoliciesResponse fixture =
                EnterpriseAdminCatalogFixtures.getEnterpriseFeaturePoliciesResponse();

        assertThat(GitHubGetEnterpriseFeaturePoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetEnterpriseFeaturePoliciesResponseDefaultAvailabilityIsCopied() {
        final GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailability fixture =
                EnterpriseAdminCatalogFixtures.getEnterpriseFeaturePoliciesResponseDefaultAvailability();

        assertThat(GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetEnterpriseFusionModelPoliciesResponseIsCopied() {
        final GitHubGetEnterpriseFusionModelPoliciesResponse fixture =
                EnterpriseAdminCatalogFixtures.getEnterpriseFusionModelPoliciesResponse();

        assertThat(GitHubGetEnterpriseFusionModelPoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetEnterpriseFusionModelPoliciesResponseModelIsCopied() {
        final GitHubGetEnterpriseFusionModelPoliciesResponseModel fixture =
                EnterpriseAdminCatalogFixtures.getEnterpriseFusionModelPoliciesResponseModel();

        assertThat(GitHubGetEnterpriseFusionModelPoliciesResponseModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetEnterpriseInnersourceVulnerabilitySyncStatusResponseErrorIsCopied() {
        final GitHubGetEnterpriseInnersourceVulnerabilitySyncStatusResponseError fixture =
                EnterpriseAdminCatalogFixtures.getEnterpriseInnersourceVulnerabilitySyncStatusResponseError();

        assertThat(GitHubGetEnterpriseInnersourceVulnerabilitySyncStatusResponseErrorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetEnterpriseModelPoliciesResponseIsCopied() {
        final GitHubGetEnterpriseModelPoliciesResponse fixture =
                EnterpriseAdminCatalogFixtures.getEnterpriseModelPoliciesResponse();

        assertThat(GitHubGetEnterpriseModelPoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetEnterpriseModelPoliciesResponseDefaultAvailabilityIsCopied() {
        final GitHubGetEnterpriseModelPoliciesResponseDefaultAvailability fixture =
                EnterpriseAdminCatalogFixtures.getEnterpriseModelPoliciesResponseDefaultAvailability();

        assertThat(GitHubGetEnterpriseModelPoliciesResponseDefaultAvailabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetEnterpriseModelPoliciesResponseModelIsCopied() {
        final GitHubGetEnterpriseModelPoliciesResponseModel fixture =
                EnterpriseAdminCatalogFixtures.getEnterpriseModelPoliciesResponseModel();

        assertThat(GitHubGetEnterpriseModelPoliciesResponseModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetEnterpriseTeamModelPoliciesResponseIsCopied() {
        final GitHubGetEnterpriseTeamModelPoliciesResponse fixture =
                EnterpriseAdminCatalogFixtures.getEnterpriseTeamModelPoliciesResponse();

        assertThat(GitHubGetEnterpriseTeamModelPoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetEnterpriseTeamModelPoliciesResponseModelIsCopied() {
        final GitHubGetEnterpriseTeamModelPoliciesResponseModel fixture =
                EnterpriseAdminCatalogFixtures.getEnterpriseTeamModelPoliciesResponseModel();

        assertThat(GitHubGetEnterpriseTeamModelPoliciesResponseModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetGithubAdvancedSecurityBillingGheFilterIsCopied() {
        final GitHubGetGithubAdvancedSecurityBillingGheFilter fixture =
                EnterpriseAdminCatalogFixtures.getGithubAdvancedSecurityBillingGheFilter();

        assertThat(GitHubGetGithubAdvancedSecurityBillingGheFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetLicenseSyncStatusIsCopied() {
        final GitHubGetLicenseSyncStatus fixture = EnterpriseAdminCatalogFixtures.getLicenseSyncStatus();

        assertThat(GitHubGetLicenseSyncStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetLicenseSyncStatusLastSyncIsCopied() {
        final GitHubGetLicenseSyncStatusLastSync fixture =
                EnterpriseAdminCatalogFixtures.getLicenseSyncStatusLastSync();

        assertThat(GitHubGetLicenseSyncStatusLastSyncBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetLicenseSyncStatusServerInstanceIsCopied() {
        final GitHubGetLicenseSyncStatusServerInstance fixture =
                EnterpriseAdminCatalogFixtures.getLicenseSyncStatusServerInstance();

        assertThat(GitHubGetLicenseSyncStatusServerInstanceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetManageConfigApplyEventsFilterIsCopied() {
        final GitHubGetManageConfigApplyEventsFilter fixture =
                EnterpriseAdminCatalogFixtures.getManageConfigApplyEventsFilter();

        assertThat(GitHubGetManageConfigApplyEventsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetManageConfigApplyStatusFilterIsCopied() {
        final GitHubGetManageConfigApplyStatusFilter fixture =
                EnterpriseAdminCatalogFixtures.getManageConfigApplyStatusFilter();

        assertThat(GitHubGetManageConfigApplyStatusFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetManageMaintenanceFilterIsCopied() {
        final GitHubGetManageMaintenanceFilter fixture = EnterpriseAdminCatalogFixtures.getManageMaintenanceFilter();

        assertThat(GitHubGetManageMaintenanceFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetManageUpgradeDownloadStatusFilterIsCopied() {
        final GitHubGetManageUpgradeDownloadStatusFilter fixture =
                EnterpriseAdminCatalogFixtures.getManageUpgradeDownloadStatusFilter();

        assertThat(GitHubGetManageUpgradeDownloadStatusFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetManageUpgradeStatusFilterIsCopied() {
        final GitHubGetManageUpgradeStatusFilter fixture =
                EnterpriseAdminCatalogFixtures.getManageUpgradeStatusFilter();

        assertThat(GitHubGetManageUpgradeStatusFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetProvisioningInformationForEnterpriseGroupFilterIsCopied() {
        final GitHubGetProvisioningInformationForEnterpriseGroupFilter fixture =
                EnterpriseAdminCatalogFixtures.getProvisioningInformationForEnterpriseGroupFilter();

        assertThat(GitHubGetProvisioningInformationForEnterpriseGroupFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetReplicationStatusFilterIsCopied() {
        final GitHubGetReplicationStatusFilter fixture = EnterpriseAdminCatalogFixtures.getReplicationStatusFilter();

        assertThat(GitHubGetReplicationStatusFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetServerStatisticsFilterIsCopied() {
        final GitHubGetServerStatisticsFilter fixture = EnterpriseAdminCatalogFixtures.getServerStatisticsFilter();

        assertThat(GitHubGetServerStatisticsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetVersionFilterIsCopied() {
        final GitHubGetVersionFilter fixture = EnterpriseAdminCatalogFixtures.getVersionFilter();

        assertThat(GitHubGetVersionFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGlobalHookIsCopied() {
        final GitHubGlobalHook fixture = EnterpriseAdminCatalogFixtures.globalHook();

        assertThat(GitHubGlobalHookBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGlobalHookConfigIsCopied() {
        final GitHubGlobalHookConfig fixture = EnterpriseAdminCatalogFixtures.globalHookConfig();

        assertThat(GitHubGlobalHookConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGlobalHookWithoutSecretIsCopied() {
        final GitHubGlobalHookWithoutSecret fixture = EnterpriseAdminCatalogFixtures.globalHookWithoutSecret();

        assertThat(GitHubGlobalHookWithoutSecretBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGlobalHookWithoutSecretConfigIsCopied() {
        final GitHubGlobalHookWithoutSecretConfig fixture =
                EnterpriseAdminCatalogFixtures.globalHookWithoutSecretConfig();

        assertThat(GitHubGlobalHookWithoutSecretConfigBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGoogleCloudConfigIsCopied() {
        final GitHubGoogleCloudConfig fixture = EnterpriseAdminCatalogFixtures.googleCloudConfig();

        assertThat(GitHubGoogleCloudConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGrantCredentialAuthorizationsPayloadIsCopied() {
        final GitHubGrantCredentialAuthorizationsPayload fixture =
                EnterpriseAdminCatalogFixtures.grantCredentialAuthorizationsPayload();

        assertThat(GitHubGrantCredentialAuthorizationsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGrantCredentialAuthorizationsResponseClassicPatIsCopied() {
        final GitHubGrantCredentialAuthorizationsResponseClassicPat fixture =
                EnterpriseAdminCatalogFixtures.grantCredentialAuthorizationsResponseClassicPat();

        assertThat(GitHubGrantCredentialAuthorizationsResponseClassicPatBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGrantCredentialAuthorizationsResponseSshKeyIsCopied() {
        final GitHubGrantCredentialAuthorizationsResponseSshKey fixture =
                EnterpriseAdminCatalogFixtures.grantCredentialAuthorizationsResponseSshKey();

        assertThat(GitHubGrantCredentialAuthorizationsResponseSshKeyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGrantRepositoryAccessPayloadIsCopied() {
        final GitHubGrantRepositoryAccessPayload fixture =
                EnterpriseAdminCatalogFixtures.grantRepositoryAccessPayload();

        assertThat(GitHubGrantRepositoryAccessPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupResponseIsCopied() {
        final GitHubGroupResponse fixture = EnterpriseAdminCatalogFixtures.groupResponse();

        assertThat(GitHubGroupResponseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupResponseMemberIsCopied() {
        final GitHubGroupResponseMember fixture = EnterpriseAdminCatalogFixtures.groupResponseMember();

        assertThat(GitHubGroupResponseMemberBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenHecConfigIsCopied() {
        final GitHubHecConfig fixture = EnterpriseAdminCatalogFixtures.hecConfig();

        assertThat(GitHubHecConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstallableOrganizationIsCopied() {
        final GitHubInstallableOrganization fixture = EnterpriseAdminCatalogFixtures.installableOrganization();

        assertThat(GitHubInstallableOrganizationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLdapMappingTeamIsCopied() {
        final GitHubLdapMappingTeam fixture = EnterpriseAdminCatalogFixtures.ldapMappingTeam();

        assertThat(GitHubLdapMappingTeamBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLdapMappingUserIsCopied() {
        final GitHubLdapMappingUser fixture = EnterpriseAdminCatalogFixtures.ldapMappingUser();

        assertThat(GitHubLdapMappingUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLdapMappingUserPlanIsCopied() {
        final GitHubLdapMappingUserPlan fixture = EnterpriseAdminCatalogFixtures.ldapMappingUserPlan();

        assertThat(GitHubLdapMappingUserPlanBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLicenseInfoIsCopied() {
        final GitHubLicenseInfo fixture = EnterpriseAdminCatalogFixtures.licenseInfo();

        assertThat(GitHubLicenseInfoBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLicenseUploadFilterIsCopied() {
        final GitHubLicenseUploadFilter fixture = EnterpriseAdminCatalogFixtures.licenseUploadFilter();

        assertThat(GitHubLicenseUploadFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListEnterpriseTokenInventoryFilterIsCopied() {
        final GitHubListEnterpriseTokenInventoryFilter fixture =
                EnterpriseAdminCatalogFixtures.listEnterpriseTokenInventoryFilter();

        assertThat(GitHubListEnterpriseTokenInventoryFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListPreReceiveEnvironmentsFilterIsCopied() {
        final GitHubListPreReceiveEnvironmentsFilter fixture =
                EnterpriseAdminCatalogFixtures.listPreReceiveEnvironmentsFilter();

        assertThat(GitHubListPreReceiveEnvironmentsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListPreReceiveHooksFilterIsCopied() {
        final GitHubListPreReceiveHooksFilter fixture = EnterpriseAdminCatalogFixtures.listPreReceiveHooksFilter();

        assertThat(GitHubListPreReceiveHooksFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListPreReceiveHooksForOrgFilterIsCopied() {
        final GitHubListPreReceiveHooksForOrgFilter fixture =
                EnterpriseAdminCatalogFixtures.listPreReceiveHooksForOrgFilter();

        assertThat(GitHubListPreReceiveHooksForOrgFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListPreReceiveHooksForRepoFilterIsCopied() {
        final GitHubListPreReceiveHooksForRepoFilter fixture =
                EnterpriseAdminCatalogFixtures.listPreReceiveHooksForRepoFilter();

        assertThat(GitHubListPreReceiveHooksForRepoFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListProvisionedGroupsEnterpriseFilterIsCopied() {
        final GitHubListProvisionedGroupsEnterpriseFilter fixture =
                EnterpriseAdminCatalogFixtures.listProvisionedGroupsEnterpriseFilter();

        assertThat(GitHubListProvisionedGroupsEnterpriseFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListProvisionedIdentitiesEnterpriseFilterIsCopied() {
        final GitHubListProvisionedIdentitiesEnterpriseFilter fixture =
                EnterpriseAdminCatalogFixtures.listProvisionedIdentitiesEnterpriseFilter();

        assertThat(GitHubListProvisionedIdentitiesEnterpriseFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListPublicKeysFilterIsCopied() {
        final GitHubListPublicKeysFilter fixture = EnterpriseAdminCatalogFixtures.listPublicKeysFilter();

        assertThat(GitHubListPublicKeysFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListPushBypassRequestsFilterIsCopied() {
        final GitHubListPushBypassRequestsFilter fixture =
                EnterpriseAdminCatalogFixtures.listPushBypassRequestsFilter();

        assertThat(GitHubListPushBypassRequestsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListVssFilterIsCopied() {
        final GitHubListVssFilter fixture = EnterpriseAdminCatalogFixtures.listVssFilter();

        assertThat(GitHubListVssFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLiveMigrationCreatePayloadIsCopied() {
        final GitHubLiveMigrationCreatePayload fixture = EnterpriseAdminCatalogFixtures.liveMigrationCreatePayload();

        assertThat(GitHubLiveMigrationCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLiveMigrationCreateResponseIsCopied() {
        final GitHubLiveMigrationCreateResponse fixture = EnterpriseAdminCatalogFixtures.liveMigrationCreateResponse();

        assertThat(GitHubLiveMigrationCreateResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLiveMigrationCutoverPayloadIsCopied() {
        final GitHubLiveMigrationCutoverPayload fixture = EnterpriseAdminCatalogFixtures.liveMigrationCutoverPayload();

        assertThat(GitHubLiveMigrationCutoverPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLiveMigrationDetailsIsCopied() {
        final GitHubLiveMigrationDetails fixture = EnterpriseAdminCatalogFixtures.liveMigrationDetails();

        assertThat(GitHubLiveMigrationDetailsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLiveMigrationDetailsCombinedStateIsCopied() {
        final GitHubLiveMigrationDetailsCombinedState fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsCombinedState();

        assertThat(GitHubLiveMigrationDetailsCombinedStateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLiveMigrationDetailsCombinedStateRepositoryIsCopied() {
        final GitHubLiveMigrationDetailsCombinedStateRepository fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsCombinedStateRepository();

        assertThat(GitHubLiveMigrationDetailsCombinedStateRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLiveMigrationDetailsCombinedStateTerminalFailureIsCopied() {
        final GitHubLiveMigrationDetailsCombinedStateTerminalFailure fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsCombinedStateTerminalFailure();

        assertThat(GitHubLiveMigrationDetailsCombinedStateTerminalFailureBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLiveMigrationDetailsMessageIsCopied() {
        final GitHubLiveMigrationDetailsMessage fixture = EnterpriseAdminCatalogFixtures.liveMigrationDetailsMessage();

        assertThat(GitHubLiveMigrationDetailsMessageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLiveMigrationDetailsMigrationIsCopied() {
        final GitHubLiveMigrationDetailsMigration fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsMigration();

        assertThat(GitHubLiveMigrationDetailsMigrationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLiveMigrationDetailsMigrationRepositoryIsCopied() {
        final GitHubLiveMigrationDetailsMigrationRepository fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsMigrationRepository();

        assertThat(GitHubLiveMigrationDetailsMigrationRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLiveMigrationDetailsTargetStateIsCopied() {
        final GitHubLiveMigrationDetailsTargetState fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsTargetState();

        assertThat(GitHubLiveMigrationDetailsTargetStateBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLiveMigrationDetailsTargetStateRepositoryProgressIsCopied() {
        final GitHubLiveMigrationDetailsTargetStateRepositoryProgress fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsTargetStateRepositoryProgress();

        assertThat(GitHubLiveMigrationDetailsTargetStateRepositoryProgressBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLiveMigrationDetailsTargetStateRepositorySummaryIsCopied() {
        final GitHubLiveMigrationDetailsTargetStateRepositorySummary fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsTargetStateRepositorySummary();

        assertThat(GitHubLiveMigrationDetailsTargetStateRepositorySummaryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLiveMigrationDetailsTargetStateRepositorySummaryBackfillIsCopied() {
        final GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfill fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsTargetStateRepositorySummaryBackfill();

        assertThat(GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLiveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdownIsCopied() {
        final GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdown fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdown();

        assertThat(GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdownBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateIsCopied() {
        final GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdate fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsTargetStateRepositorySummaryLiveUpdate();

        assertThat(GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdownIsCopied() {
        final GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdown fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdown();

        assertThat(GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdownBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLiveMigrationDetailsTargetStateTerminalFailureIsCopied() {
        final GitHubLiveMigrationDetailsTargetStateTerminalFailure fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsTargetStateTerminalFailure();

        assertThat(GitHubLiveMigrationDetailsTargetStateTerminalFailureBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLiveMigrationListIsCopied() {
        final GitHubLiveMigrationList fixture = EnterpriseAdminCatalogFixtures.liveMigrationList();

        assertThat(GitHubLiveMigrationListBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLiveMigrationListFilterIsCopied() {
        final GitHubLiveMigrationListFilter fixture = EnterpriseAdminCatalogFixtures.liveMigrationListFilter();

        assertThat(GitHubLiveMigrationListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLiveMigrationListMigrationIsCopied() {
        final GitHubLiveMigrationListMigration fixture = EnterpriseAdminCatalogFixtures.liveMigrationListMigration();

        assertThat(GitHubLiveMigrationListMigrationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLiveMigrationListMigrationRepositoryIsCopied() {
        final GitHubLiveMigrationListMigrationRepository fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationListMigrationRepository();

        assertThat(GitHubLiveMigrationListMigrationRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLiveMigrationRevertCutoverResultIsCopied() {
        final GitHubLiveMigrationRevertCutoverResult fixture =
                EnterpriseAdminCatalogFixtures.liveMigrationRevertCutoverResult();

        assertThat(GitHubLiveMigrationRevertCutoverResultBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageApplyUpgradePayloadIsCopied() {
        final GitHubManageApplyUpgradePayload fixture = EnterpriseAdminCatalogFixtures.manageApplyUpgradePayload();

        assertThat(GitHubManageApplyUpgradePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageApplyUpgradeResultIsCopied() {
        final GitHubManageApplyUpgradeResult fixture = EnterpriseAdminCatalogFixtures.manageApplyUpgradeResult();

        assertThat(GitHubManageApplyUpgradeResultBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageClusterStatusIsCopied() {
        final GitHubManageClusterStatus fixture = EnterpriseAdminCatalogFixtures.manageClusterStatus();

        assertThat(GitHubManageClusterStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageClusterStatusNodeIsCopied() {
        final GitHubManageClusterStatusNode fixture = EnterpriseAdminCatalogFixtures.manageClusterStatusNode();

        assertThat(GitHubManageClusterStatusNodeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageClusterStatusNodeServiceIsCopied() {
        final GitHubManageClusterStatusNodeService fixture =
                EnterpriseAdminCatalogFixtures.manageClusterStatusNodeService();

        assertThat(GitHubManageClusterStatusNodeServiceBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageConfigApplyEventsIsCopied() {
        final GitHubManageConfigApplyEvents fixture = EnterpriseAdminCatalogFixtures.manageConfigApplyEvents();

        assertThat(GitHubManageConfigApplyEventsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageConfigApplyEventsNodeIsCopied() {
        final GitHubManageConfigApplyEventsNode fixture = EnterpriseAdminCatalogFixtures.manageConfigApplyEventsNode();

        assertThat(GitHubManageConfigApplyEventsNodeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageConfigApplyEventsNodeEventIsCopied() {
        final GitHubManageConfigApplyEventsNodeEvent fixture =
                EnterpriseAdminCatalogFixtures.manageConfigApplyEventsNodeEvent();

        assertThat(GitHubManageConfigApplyEventsNodeEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageConfigApplyStatusIsCopied() {
        final GitHubManageConfigApplyStatus fixture = EnterpriseAdminCatalogFixtures.manageConfigApplyStatus();

        assertThat(GitHubManageConfigApplyStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageConfigApplyStatusNodeIsCopied() {
        final GitHubManageConfigApplyStatusNode fixture = EnterpriseAdminCatalogFixtures.manageConfigApplyStatusNode();

        assertThat(GitHubManageConfigApplyStatusNodeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageConfigNodesIsCopied() {
        final GitHubManageConfigNodes fixture = EnterpriseAdminCatalogFixtures.manageConfigNodes();

        assertThat(GitHubManageConfigNodesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageConfigNodesNodeIsCopied() {
        final GitHubManageConfigNodesNode fixture = EnterpriseAdminCatalogFixtures.manageConfigNodesNode();

        assertThat(GitHubManageConfigNodesNodeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageDeleteSshPayloadIsCopied() {
        final GitHubManageDeleteSshPayload fixture = EnterpriseAdminCatalogFixtures.manageDeleteSshPayload();

        assertThat(GitHubManageDeleteSshPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageDeleteSshResultIsCopied() {
        final GitHubManageDeleteSshResult fixture = EnterpriseAdminCatalogFixtures.manageDeleteSshResult();

        assertThat(GitHubManageDeleteSshResultBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageDownloadUpgradeNodeResultIsCopied() {
        final GitHubManageDownloadUpgradeNodeResult fixture =
                EnterpriseAdminCatalogFixtures.manageDownloadUpgradeNodeResult();

        assertThat(GitHubManageDownloadUpgradeNodeResultBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageDownloadUpgradeOrchestrationIsCopied() {
        final GitHubManageDownloadUpgradeOrchestration fixture =
                EnterpriseAdminCatalogFixtures.manageDownloadUpgradeOrchestration();

        assertThat(GitHubManageDownloadUpgradeOrchestrationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageDownloadUpgradePayloadIsCopied() {
        final GitHubManageDownloadUpgradePayload fixture =
                EnterpriseAdminCatalogFixtures.manageDownloadUpgradePayload();

        assertThat(GitHubManageDownloadUpgradePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageLicenseCheckIsCopied() {
        final GitHubManageLicenseCheck fixture = EnterpriseAdminCatalogFixtures.manageLicenseCheck();

        assertThat(GitHubManageLicenseCheckBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageLicenseInfoIsCopied() {
        final GitHubManageLicenseInfo fixture = EnterpriseAdminCatalogFixtures.manageLicenseInfo();

        assertThat(GitHubManageLicenseInfoBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageMaintenanceStatusIsCopied() {
        final GitHubManageMaintenanceStatus fixture = EnterpriseAdminCatalogFixtures.manageMaintenanceStatus();

        assertThat(GitHubManageMaintenanceStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageMaintenanceStatusConnectionServiceIsCopied() {
        final GitHubManageMaintenanceStatusConnectionService fixture =
                EnterpriseAdminCatalogFixtures.manageMaintenanceStatusConnectionService();

        assertThat(GitHubManageMaintenanceStatusConnectionServiceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageReplicationStatusIsCopied() {
        final GitHubManageReplicationStatus fixture = EnterpriseAdminCatalogFixtures.manageReplicationStatus();

        assertThat(GitHubManageReplicationStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageReplicationStatusNodeIsCopied() {
        final GitHubManageReplicationStatusNode fixture = EnterpriseAdminCatalogFixtures.manageReplicationStatusNode();

        assertThat(GitHubManageReplicationStatusNodeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageReplicationStatusNodeServiceIsCopied() {
        final GitHubManageReplicationStatusNodeService fixture =
                EnterpriseAdminCatalogFixtures.manageReplicationStatusNodeService();

        assertThat(GitHubManageReplicationStatusNodeServiceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageRunConfigApplyPayloadIsCopied() {
        final GitHubManageRunConfigApplyPayload fixture = EnterpriseAdminCatalogFixtures.manageRunConfigApplyPayload();

        assertThat(GitHubManageRunConfigApplyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageRunConfigApplyResultIsCopied() {
        final GitHubManageRunConfigApplyResult fixture = EnterpriseAdminCatalogFixtures.manageRunConfigApplyResult();

        assertThat(GitHubManageRunConfigApplyResultBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSetMaintenancePayloadIsCopied() {
        final GitHubManageSetMaintenancePayload fixture = EnterpriseAdminCatalogFixtures.manageSetMaintenancePayload();

        assertThat(GitHubManageSetMaintenancePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSetMaintenanceResultIsCopied() {
        final GitHubManageSetMaintenanceResult fixture = EnterpriseAdminCatalogFixtures.manageSetMaintenanceResult();

        assertThat(GitHubManageSetMaintenanceResultBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSetSshPayloadIsCopied() {
        final GitHubManageSetSshPayload fixture = EnterpriseAdminCatalogFixtures.manageSetSshPayload();

        assertThat(GitHubManageSetSshPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSetSshResultIsCopied() {
        final GitHubManageSetSshResult fixture = EnterpriseAdminCatalogFixtures.manageSetSshResult();

        assertThat(GitHubManageSetSshResultBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSettingsIsCopied() {
        final GitHubManageSettings fixture = EnterpriseAdminCatalogFixtures.manageSettings();

        assertThat(GitHubManageSettingsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSettingsAvatarIsCopied() {
        final GitHubManageSettingsAvatar fixture = EnterpriseAdminCatalogFixtures.manageSettingsAvatar();

        assertThat(GitHubManageSettingsAvatarBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSettingsCasIsCopied() {
        final GitHubManageSettingsCas fixture = EnterpriseAdminCatalogFixtures.manageSettingsCas();

        assertThat(GitHubManageSettingsCasBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSettingsCollectdIsCopied() {
        final GitHubManageSettingsCollectd fixture = EnterpriseAdminCatalogFixtures.manageSettingsCollectd();

        assertThat(GitHubManageSettingsCollectdBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSettingsCustomerIsCopied() {
        final GitHubManageSettingsCustomer fixture = EnterpriseAdminCatalogFixtures.manageSettingsCustomer();

        assertThat(GitHubManageSettingsCustomerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSettingsGithubOauthIsCopied() {
        final GitHubManageSettingsGithubOauth fixture = EnterpriseAdminCatalogFixtures.manageSettingsGithubOauth();

        assertThat(GitHubManageSettingsGithubOauthBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSettingsGithubSslIsCopied() {
        final GitHubManageSettingsGithubSsl fixture = EnterpriseAdminCatalogFixtures.manageSettingsGithubSsl();

        assertThat(GitHubManageSettingsGithubSslBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSettingsLdapIsCopied() {
        final GitHubManageSettingsLdap fixture = EnterpriseAdminCatalogFixtures.manageSettingsLdap();

        assertThat(GitHubManageSettingsLdapBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSettingsLdapProfileIsCopied() {
        final GitHubManageSettingsLdapProfile fixture = EnterpriseAdminCatalogFixtures.manageSettingsLdapProfile();

        assertThat(GitHubManageSettingsLdapProfileBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSettingsLdapReconciliationIsCopied() {
        final GitHubManageSettingsLdapReconciliation fixture =
                EnterpriseAdminCatalogFixtures.manageSettingsLdapReconciliation();

        assertThat(GitHubManageSettingsLdapReconciliationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSettingsLicenseIsCopied() {
        final GitHubManageSettingsLicense fixture = EnterpriseAdminCatalogFixtures.manageSettingsLicense();

        assertThat(GitHubManageSettingsLicenseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSettingsMappingIsCopied() {
        final GitHubManageSettingsMapping fixture = EnterpriseAdminCatalogFixtures.manageSettingsMapping();

        assertThat(GitHubManageSettingsMappingBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSettingsNtpIsCopied() {
        final GitHubManageSettingsNtp fixture = EnterpriseAdminCatalogFixtures.manageSettingsNtp();

        assertThat(GitHubManageSettingsNtpBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSettingsPagesIsCopied() {
        final GitHubManageSettingsPages fixture = EnterpriseAdminCatalogFixtures.manageSettingsPages();

        assertThat(GitHubManageSettingsPagesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSettingsPrometheusIsCopied() {
        final GitHubManageSettingsPrometheus fixture = EnterpriseAdminCatalogFixtures.manageSettingsPrometheus();

        assertThat(GitHubManageSettingsPrometheusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSettingsSamlIsCopied() {
        final GitHubManageSettingsSaml fixture = EnterpriseAdminCatalogFixtures.manageSettingsSaml();

        assertThat(GitHubManageSettingsSamlBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSettingsSmtpIsCopied() {
        final GitHubManageSettingsSmtp fixture = EnterpriseAdminCatalogFixtures.manageSettingsSmtp();

        assertThat(GitHubManageSettingsSmtpBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSettingsSnmpIsCopied() {
        final GitHubManageSettingsSnmp fixture = EnterpriseAdminCatalogFixtures.manageSettingsSnmp();

        assertThat(GitHubManageSettingsSnmpBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSettingsSyslogIsCopied() {
        final GitHubManageSettingsSyslog fixture = EnterpriseAdminCatalogFixtures.manageSettingsSyslog();

        assertThat(GitHubManageSettingsSyslogBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSshKeyIsCopied() {
        final GitHubManageSshKey fixture = EnterpriseAdminCatalogFixtures.manageSshKey();

        assertThat(GitHubManageSshKeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSystemRequirementsIsCopied() {
        final GitHubManageSystemRequirements fixture = EnterpriseAdminCatalogFixtures.manageSystemRequirements();

        assertThat(GitHubManageSystemRequirementsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSystemRequirementsNodeIsCopied() {
        final GitHubManageSystemRequirementsNode fixture =
                EnterpriseAdminCatalogFixtures.manageSystemRequirementsNode();

        assertThat(GitHubManageSystemRequirementsNodeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageSystemRequirementsNodeRolesStatusIsCopied() {
        final GitHubManageSystemRequirementsNodeRolesStatus fixture =
                EnterpriseAdminCatalogFixtures.manageSystemRequirementsNodeRolesStatus();

        assertThat(GitHubManageSystemRequirementsNodeRolesStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageUpgradeDownloadStatusIsCopied() {
        final GitHubManageUpgradeDownloadStatus fixture = EnterpriseAdminCatalogFixtures.manageUpgradeDownloadStatus();

        assertThat(GitHubManageUpgradeDownloadStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageUpgradeDownloadStatusNodeIsCopied() {
        final GitHubManageUpgradeDownloadStatusNode fixture =
                EnterpriseAdminCatalogFixtures.manageUpgradeDownloadStatusNode();

        assertThat(GitHubManageUpgradeDownloadStatusNodeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageUpgradeDownloadStatusOrchestrationIsCopied() {
        final GitHubManageUpgradeDownloadStatusOrchestration fixture =
                EnterpriseAdminCatalogFixtures.manageUpgradeDownloadStatusOrchestration();

        assertThat(GitHubManageUpgradeDownloadStatusOrchestrationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageUpgradeStatusIsCopied() {
        final GitHubManageUpgradeStatus fixture = EnterpriseAdminCatalogFixtures.manageUpgradeStatus();

        assertThat(GitHubManageUpgradeStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageUpgradeStatusStepIsCopied() {
        final GitHubManageUpgradeStatusStep fixture = EnterpriseAdminCatalogFixtures.manageUpgradeStatusStep();

        assertThat(GitHubManageUpgradeStatusStepBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageVersionIsCopied() {
        final GitHubManageVersion fixture = EnterpriseAdminCatalogFixtures.manageVersion();

        assertThat(GitHubManageVersionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenManageVersionVersionIsCopied() {
        final GitHubManageVersionVersion fixture = EnterpriseAdminCatalogFixtures.manageVersionVersion();

        assertThat(GitHubManageVersionVersionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMetaIsCopied() {
        final GitHubMeta fixture = EnterpriseAdminCatalogFixtures.meta();

        assertThat(GitHubMetaBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrgPreReceiveHookIsCopied() {
        final GitHubOrgPreReceiveHook fixture = EnterpriseAdminCatalogFixtures.orgPreReceiveHook();

        assertThat(GitHubOrgPreReceiveHookBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationCustomPropertyIsCopied() {
        final GitHubOrganizationCustomProperty fixture = EnterpriseAdminCatalogFixtures.organizationCustomProperty();

        assertThat(GitHubOrganizationCustomPropertyBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationCustomPropertyPayloadIsCopied() {
        final GitHubOrganizationCustomPropertyPayload fixture =
                EnterpriseAdminCatalogFixtures.organizationCustomPropertyPayload();

        assertThat(GitHubOrganizationCustomPropertyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOsvVulnerabilityIsCopied() {
        final GitHubOsvVulnerability fixture = EnterpriseAdminCatalogFixtures.osvVulnerability();

        assertThat(GitHubOsvVulnerabilityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOsvVulnerabilityAffectedIsCopied() {
        final GitHubOsvVulnerabilityAffected fixture = EnterpriseAdminCatalogFixtures.osvVulnerabilityAffected();

        assertThat(GitHubOsvVulnerabilityAffectedBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOsvVulnerabilityAffectedPackageIsCopied() {
        final GitHubOsvVulnerabilityAffectedPackage fixture =
                EnterpriseAdminCatalogFixtures.osvVulnerabilityAffectedPackage();

        assertThat(GitHubOsvVulnerabilityAffectedPackageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOsvVulnerabilityAffectedRangeIsCopied() {
        final GitHubOsvVulnerabilityAffectedRange fixture =
                EnterpriseAdminCatalogFixtures.osvVulnerabilityAffectedRange();

        assertThat(GitHubOsvVulnerabilityAffectedRangeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOsvVulnerabilityAffectedRangeEventIsCopied() {
        final GitHubOsvVulnerabilityAffectedRangeEvent fixture =
                EnterpriseAdminCatalogFixtures.osvVulnerabilityAffectedRangeEvent();

        assertThat(GitHubOsvVulnerabilityAffectedRangeEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOsvVulnerabilityReferenceIsCopied() {
        final GitHubOsvVulnerabilityReference fixture = EnterpriseAdminCatalogFixtures.osvVulnerabilityReference();

        assertThat(GitHubOsvVulnerabilityReferenceBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOsvVulnerabilitySeverityIsCopied() {
        final GitHubOsvVulnerabilitySeverity fixture = EnterpriseAdminCatalogFixtures.osvVulnerabilitySeverity();

        assertThat(GitHubOsvVulnerabilitySeverityBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPatchSchemaIsCopied() {
        final GitHubPatchSchema fixture = EnterpriseAdminCatalogFixtures.patchSchema();

        assertThat(GitHubPatchSchemaBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPatchSchemaOperationIsCopied() {
        final GitHubPatchSchemaOperation fixture = EnterpriseAdminCatalogFixtures.patchSchemaOperation();

        assertThat(GitHubPatchSchemaOperationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPatchSecurityAnalysisSettingsForEnterprisePayloadIsCopied() {
        final GitHubPatchSecurityAnalysisSettingsForEnterprisePayload fixture =
                EnterpriseAdminCatalogFixtures.patchSecurityAnalysisSettingsForEnterprisePayload();

        assertThat(GitHubPatchSecurityAnalysisSettingsForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPreReceiveEnvironmentIsCopied() {
        final GitHubPreReceiveEnvironment fixture = EnterpriseAdminCatalogFixtures.preReceiveEnvironment();

        assertThat(GitHubPreReceiveEnvironmentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPreReceiveEnvironmentDownloadIsCopied() {
        final GitHubPreReceiveEnvironmentDownload fixture =
                EnterpriseAdminCatalogFixtures.preReceiveEnvironmentDownload();

        assertThat(GitHubPreReceiveEnvironmentDownloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPreReceiveEnvironmentDownloadStatusIsCopied() {
        final GitHubPreReceiveEnvironmentDownloadStatus fixture =
                EnterpriseAdminCatalogFixtures.preReceiveEnvironmentDownloadStatus();

        assertThat(GitHubPreReceiveEnvironmentDownloadStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPreReceiveHookIsCopied() {
        final GitHubPreReceiveHook fixture = EnterpriseAdminCatalogFixtures.preReceiveHook();

        assertThat(GitHubPreReceiveHookBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPreReceiveHookEnvironmentIsCopied() {
        final GitHubPreReceiveHookEnvironment fixture = EnterpriseAdminCatalogFixtures.preReceiveHookEnvironment();

        assertThat(GitHubPreReceiveHookEnvironmentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPreReceiveHookEnvironmentDownloadIsCopied() {
        final GitHubPreReceiveHookEnvironmentDownload fixture =
                EnterpriseAdminCatalogFixtures.preReceiveHookEnvironmentDownload();

        assertThat(GitHubPreReceiveHookEnvironmentDownloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPreReceiveHookScriptRepositoryIsCopied() {
        final GitHubPreReceiveHookScriptRepository fixture =
                EnterpriseAdminCatalogFixtures.preReceiveHookScriptRepository();

        assertThat(GitHubPreReceiveHookScriptRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPublicKeyFullIsCopied() {
        final GitHubPublicKeyFull fixture = EnterpriseAdminCatalogFixtures.publicKeyFull();

        assertThat(GitHubPublicKeyFullBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRemoveRepositoryAccessPayloadIsCopied() {
        final GitHubRemoveRepositoryAccessPayload fixture =
                EnterpriseAdminCatalogFixtures.removeRepositoryAccessPayload();

        assertThat(GitHubRemoveRepositoryAccessPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryPreReceiveHookIsCopied() {
        final GitHubRepositoryPreReceiveHook fixture = EnterpriseAdminCatalogFixtures.repositoryPreReceiveHook();

        assertThat(GitHubRepositoryPreReceiveHookBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRevokeAllCredentialAuthorizationsPayloadIsCopied() {
        final GitHubRevokeAllCredentialAuthorizationsPayload fixture =
                EnterpriseAdminCatalogFixtures.revokeAllCredentialAuthorizationsPayload();

        assertThat(GitHubRevokeAllCredentialAuthorizationsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRevokeAllCredentialAuthorizationsResponseIsCopied() {
        final GitHubRevokeAllCredentialAuthorizationsResponse fixture =
                EnterpriseAdminCatalogFixtures.revokeAllCredentialAuthorizationsResponse();

        assertThat(GitHubRevokeAllCredentialAuthorizationsResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRevokeCredentialAuthorizationsForUserPayloadIsCopied() {
        final GitHubRevokeCredentialAuthorizationsForUserPayload fixture =
                EnterpriseAdminCatalogFixtures.revokeCredentialAuthorizationsForUserPayload();

        assertThat(GitHubRevokeCredentialAuthorizationsForUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRevokeCredentialAuthorizationsForUserResponseIsCopied() {
        final GitHubRevokeCredentialAuthorizationsForUserResponse fixture =
                EnterpriseAdminCatalogFixtures.revokeCredentialAuthorizationsForUserResponse();

        assertThat(GitHubRevokeCredentialAuthorizationsForUserResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRevokeCredentialTypeForEnterprisePayloadIsCopied() {
        final GitHubRevokeCredentialTypeForEnterprisePayload fixture =
                EnterpriseAdminCatalogFixtures.revokeCredentialTypeForEnterprisePayload();

        assertThat(GitHubRevokeCredentialTypeForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRevokeCredentialTypeForEnterpriseResponseIsCopied() {
        final GitHubRevokeCredentialTypeForEnterpriseResponse fixture =
                EnterpriseAdminCatalogFixtures.revokeCredentialTypeForEnterpriseResponse();

        assertThat(GitHubRevokeCredentialTypeForEnterpriseResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRevokeCredentialTypeForUserPayloadIsCopied() {
        final GitHubRevokeCredentialTypeForUserPayload fixture =
                EnterpriseAdminCatalogFixtures.revokeCredentialTypeForUserPayload();

        assertThat(GitHubRevokeCredentialTypeForUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRevokeCredentialTypeForUserResponseIsCopied() {
        final GitHubRevokeCredentialTypeForUserResponse fixture =
                EnterpriseAdminCatalogFixtures.revokeCredentialTypeForUserResponse();

        assertThat(GitHubRevokeCredentialTypeForUserResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRevokeDelegatedCredentialAuthorizationsFilterIsCopied() {
        final GitHubRevokeDelegatedCredentialAuthorizationsFilter fixture =
                EnterpriseAdminCatalogFixtures.revokeDelegatedCredentialAuthorizationsFilter();

        assertThat(GitHubRevokeDelegatedCredentialAuthorizationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRevokeDelegatedCredentialAuthorizationsResponseIsCopied() {
        final GitHubRevokeDelegatedCredentialAuthorizationsResponse fixture =
                EnterpriseAdminCatalogFixtures.revokeDelegatedCredentialAuthorizationsResponse();

        assertThat(GitHubRevokeDelegatedCredentialAuthorizationsResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenScimEnterpriseGroupIsCopied() {
        final GitHubScimEnterpriseGroup fixture = EnterpriseAdminCatalogFixtures.scimEnterpriseGroup();

        assertThat(GitHubScimEnterpriseGroupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenScimEnterpriseGroupListIsCopied() {
        final GitHubScimEnterpriseGroupList fixture = EnterpriseAdminCatalogFixtures.scimEnterpriseGroupList();

        assertThat(GitHubScimEnterpriseGroupListBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenScimEnterpriseGroupMemberIsCopied() {
        final GitHubScimEnterpriseGroupMember fixture = EnterpriseAdminCatalogFixtures.scimEnterpriseGroupMember();

        assertThat(GitHubScimEnterpriseGroupMemberBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenScimEnterpriseGroupResponseIsCopied() {
        final GitHubScimEnterpriseGroupResponse fixture = EnterpriseAdminCatalogFixtures.scimEnterpriseGroupResponse();

        assertThat(GitHubScimEnterpriseGroupResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenScimEnterpriseUserIsCopied() {
        final GitHubScimEnterpriseUser fixture = EnterpriseAdminCatalogFixtures.scimEnterpriseUser();

        assertThat(GitHubScimEnterpriseUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenScimEnterpriseUserGroupIsCopied() {
        final GitHubScimEnterpriseUserGroup fixture = EnterpriseAdminCatalogFixtures.scimEnterpriseUserGroup();

        assertThat(GitHubScimEnterpriseUserGroupBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenScimEnterpriseUserListIsCopied() {
        final GitHubScimEnterpriseUserList fixture = EnterpriseAdminCatalogFixtures.scimEnterpriseUserList();

        assertThat(GitHubScimEnterpriseUserListBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenScimEnterpriseUserResponseIsCopied() {
        final GitHubScimEnterpriseUserResponse fixture = EnterpriseAdminCatalogFixtures.scimEnterpriseUserResponse();

        assertThat(GitHubScimEnterpriseUserResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenServerStatisticsIsCopied() {
        final GitHubServerStatistics fixture = EnterpriseAdminCatalogFixtures.serverStatistics();

        assertThat(GitHubServerStatisticsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenServerStatisticsActionsIsCopied() {
        final GitHubServerStatisticsActions fixture = EnterpriseAdminCatalogFixtures.serverStatisticsActions();

        assertThat(GitHubServerStatisticsActionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenServerStatisticsDormantUsersIsCopied() {
        final GitHubServerStatisticsDormantUsers fixture =
                EnterpriseAdminCatalogFixtures.serverStatisticsDormantUsers();

        assertThat(GitHubServerStatisticsDormantUsersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenServerStatisticsGheStatsIsCopied() {
        final GitHubServerStatisticsGheStats fixture = EnterpriseAdminCatalogFixtures.serverStatisticsGheStats();

        assertThat(GitHubServerStatisticsGheStatsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenServerStatisticsGheStatsCommentsIsCopied() {
        final GitHubServerStatisticsGheStatsComments fixture =
                EnterpriseAdminCatalogFixtures.serverStatisticsGheStatsComments();

        assertThat(GitHubServerStatisticsGheStatsCommentsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenServerStatisticsGheStatsGistsIsCopied() {
        final GitHubServerStatisticsGheStatsGists fixture =
                EnterpriseAdminCatalogFixtures.serverStatisticsGheStatsGists();

        assertThat(GitHubServerStatisticsGheStatsGistsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenServerStatisticsGheStatsHooksIsCopied() {
        final GitHubServerStatisticsGheStatsHooks fixture =
                EnterpriseAdminCatalogFixtures.serverStatisticsGheStatsHooks();

        assertThat(GitHubServerStatisticsGheStatsHooksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenServerStatisticsGheStatsIssuesIsCopied() {
        final GitHubServerStatisticsGheStatsIssues fixture =
                EnterpriseAdminCatalogFixtures.serverStatisticsGheStatsIssues();

        assertThat(GitHubServerStatisticsGheStatsIssuesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenServerStatisticsGheStatsMilestonesIsCopied() {
        final GitHubServerStatisticsGheStatsMilestones fixture =
                EnterpriseAdminCatalogFixtures.serverStatisticsGheStatsMilestones();

        assertThat(GitHubServerStatisticsGheStatsMilestonesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenServerStatisticsGheStatsOrgsIsCopied() {
        final GitHubServerStatisticsGheStatsOrgs fixture =
                EnterpriseAdminCatalogFixtures.serverStatisticsGheStatsOrgs();

        assertThat(GitHubServerStatisticsGheStatsOrgsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenServerStatisticsGheStatsPagesIsCopied() {
        final GitHubServerStatisticsGheStatsPages fixture =
                EnterpriseAdminCatalogFixtures.serverStatisticsGheStatsPages();

        assertThat(GitHubServerStatisticsGheStatsPagesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenServerStatisticsGheStatsPullsIsCopied() {
        final GitHubServerStatisticsGheStatsPulls fixture =
                EnterpriseAdminCatalogFixtures.serverStatisticsGheStatsPulls();

        assertThat(GitHubServerStatisticsGheStatsPullsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenServerStatisticsGheStatsReposIsCopied() {
        final GitHubServerStatisticsGheStatsRepos fixture =
                EnterpriseAdminCatalogFixtures.serverStatisticsGheStatsRepos();

        assertThat(GitHubServerStatisticsGheStatsReposBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenServerStatisticsGheStatsUsersIsCopied() {
        final GitHubServerStatisticsGheStatsUsers fixture =
                EnterpriseAdminCatalogFixtures.serverStatisticsGheStatsUsers();

        assertThat(GitHubServerStatisticsGheStatsUsersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenServerStatisticsGithubConnectIsCopied() {
        final GitHubServerStatisticsGithubConnect fixture =
                EnterpriseAdminCatalogFixtures.serverStatisticsGithubConnect();

        assertThat(GitHubServerStatisticsGithubConnectBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenServerStatisticsPackagesIsCopied() {
        final GitHubServerStatisticsPackages fixture = EnterpriseAdminCatalogFixtures.serverStatisticsPackages();

        assertThat(GitHubServerStatisticsPackagesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenServerStatisticsPackagesEcosystemIsCopied() {
        final GitHubServerStatisticsPackagesEcosystem fixture =
                EnterpriseAdminCatalogFixtures.serverStatisticsPackagesEcosystem();

        assertThat(GitHubServerStatisticsPackagesEcosystemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSplunkConfigIsCopied() {
        final GitHubSplunkConfig fixture = EnterpriseAdminCatalogFixtures.splunkConfig();

        assertThat(GitHubSplunkConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSuspendUserPayloadIsCopied() {
        final GitHubSuspendUserPayload fixture = EnterpriseAdminCatalogFixtures.suspendUserPayload();

        assertThat(GitHubSuspendUserPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSyncEnterpriseInnersourceVulnerabilitiesPayloadIsCopied() {
        final GitHubSyncEnterpriseInnersourceVulnerabilitiesPayload fixture =
                EnterpriseAdminCatalogFixtures.syncEnterpriseInnersourceVulnerabilitiesPayload();

        assertThat(GitHubSyncEnterpriseInnersourceVulnerabilitiesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSyncLdapMappingForTeamIsCopied() {
        final GitHubSyncLdapMappingForTeam fixture = EnterpriseAdminCatalogFixtures.syncLdapMappingForTeam();

        assertThat(GitHubSyncLdapMappingForTeamBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSyncLdapMappingForUserIsCopied() {
        final GitHubSyncLdapMappingForUser fixture = EnterpriseAdminCatalogFixtures.syncLdapMappingForUser();

        assertThat(GitHubSyncLdapMappingForUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnsuspendUserPayloadIsCopied() {
        final GitHubUnsuspendUserPayload fixture = EnterpriseAdminCatalogFixtures.unsuspendUserPayload();

        assertThat(GitHubUnsuspendUserPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateAuditLogStreamEmptyVendorSpecificIsCopied() {
        final GitHubUpdateAuditLogStreamEmptyVendorSpecific fixture =
                EnterpriseAdminCatalogFixtures.updateAuditLogStreamEmptyVendorSpecific();

        assertThat(GitHubUpdateAuditLogStreamEmptyVendorSpecificBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateAuditLogStreamPayloadIsCopied() {
        final GitHubUpdateAuditLogStreamPayload fixture = EnterpriseAdminCatalogFixtures.updateAuditLogStreamPayload();

        assertThat(GitHubUpdateAuditLogStreamPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseAppsModelPoliciesModelIsCopied() {
        final GitHubUpdateEnterpriseAppsModelPoliciesModel fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseAppsModelPoliciesModel();

        assertThat(GitHubUpdateEnterpriseAppsModelPoliciesModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseAppsModelPoliciesPayloadIsCopied() {
        final GitHubUpdateEnterpriseAppsModelPoliciesPayload fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseAppsModelPoliciesPayload();

        assertThat(GitHubUpdateEnterpriseAppsModelPoliciesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseAppsModelPoliciesResponseIsCopied() {
        final GitHubUpdateEnterpriseAppsModelPoliciesResponse fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseAppsModelPoliciesResponse();

        assertThat(GitHubUpdateEnterpriseAppsModelPoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseAppsModelPoliciesResponseModelIsCopied() {
        final GitHubUpdateEnterpriseAppsModelPoliciesResponseModel fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseAppsModelPoliciesResponseModel();

        assertThat(GitHubUpdateEnterpriseAppsModelPoliciesResponseModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseFeaturePoliciesDefaultAvailabilityIsCopied() {
        final GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailability fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseFeaturePoliciesDefaultAvailability();

        assertThat(GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseFeaturePoliciesPayloadIsCopied() {
        final GitHubUpdateEnterpriseFeaturePoliciesPayload fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseFeaturePoliciesPayload();

        assertThat(GitHubUpdateEnterpriseFeaturePoliciesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseFeaturePoliciesResponseIsCopied() {
        final GitHubUpdateEnterpriseFeaturePoliciesResponse fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseFeaturePoliciesResponse();

        assertThat(GitHubUpdateEnterpriseFeaturePoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseFeaturePoliciesResponseDefaultAvailabilityIsCopied() {
        final GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailability fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseFeaturePoliciesResponseDefaultAvailability();

        assertThat(GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseFusionModelPoliciesModelIsCopied() {
        final GitHubUpdateEnterpriseFusionModelPoliciesModel fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseFusionModelPoliciesModel();

        assertThat(GitHubUpdateEnterpriseFusionModelPoliciesModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseFusionModelPoliciesPayloadIsCopied() {
        final GitHubUpdateEnterpriseFusionModelPoliciesPayload fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseFusionModelPoliciesPayload();

        assertThat(GitHubUpdateEnterpriseFusionModelPoliciesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseFusionModelPoliciesResponseIsCopied() {
        final GitHubUpdateEnterpriseFusionModelPoliciesResponse fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseFusionModelPoliciesResponse();

        assertThat(GitHubUpdateEnterpriseFusionModelPoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseFusionModelPoliciesResponseModelIsCopied() {
        final GitHubUpdateEnterpriseFusionModelPoliciesResponseModel fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseFusionModelPoliciesResponseModel();

        assertThat(GitHubUpdateEnterpriseFusionModelPoliciesResponseModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseModelPoliciesPayloadIsCopied() {
        final GitHubUpdateEnterpriseModelPoliciesPayload fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesPayload();

        assertThat(GitHubUpdateEnterpriseModelPoliciesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseModelPoliciesPayloadDefaultAvailabilityIsCopied() {
        final GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailability fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesPayloadDefaultAvailability();

        assertThat(GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseModelPoliciesPayloadModelIsCopied() {
        final GitHubUpdateEnterpriseModelPoliciesPayloadModel fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesPayloadModel();

        assertThat(GitHubUpdateEnterpriseModelPoliciesPayloadModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseModelPoliciesResponseIsCopied() {
        final GitHubUpdateEnterpriseModelPoliciesResponse fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesResponse();

        assertThat(GitHubUpdateEnterpriseModelPoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseModelPoliciesResponseDefaultAvailabilityIsCopied() {
        final GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailability fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesResponseDefaultAvailability();

        assertThat(GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseModelPoliciesResponseModelIsCopied() {
        final GitHubUpdateEnterpriseModelPoliciesResponseModel fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesResponseModel();

        assertThat(GitHubUpdateEnterpriseModelPoliciesResponseModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseRulesetPayloadIsCopied() {
        final GitHubUpdateEnterpriseRulesetPayload fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseRulesetPayload();

        assertThat(GitHubUpdateEnterpriseRulesetPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseTeamModelPoliciesModelIsCopied() {
        final GitHubUpdateEnterpriseTeamModelPoliciesModel fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseTeamModelPoliciesModel();

        assertThat(GitHubUpdateEnterpriseTeamModelPoliciesModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseTeamModelPoliciesPayloadIsCopied() {
        final GitHubUpdateEnterpriseTeamModelPoliciesPayload fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseTeamModelPoliciesPayload();

        assertThat(GitHubUpdateEnterpriseTeamModelPoliciesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseTeamModelPoliciesResponseIsCopied() {
        final GitHubUpdateEnterpriseTeamModelPoliciesResponse fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseTeamModelPoliciesResponse();

        assertThat(GitHubUpdateEnterpriseTeamModelPoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseTeamModelPoliciesResponseModelIsCopied() {
        final GitHubUpdateEnterpriseTeamModelPoliciesResponseModel fixture =
                EnterpriseAdminCatalogFixtures.updateEnterpriseTeamModelPoliciesResponseModel();

        assertThat(GitHubUpdateEnterpriseTeamModelPoliciesResponseModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateGlobalWebhookPayloadIsCopied() {
        final GitHubUpdateGlobalWebhookPayload fixture = EnterpriseAdminCatalogFixtures.updateGlobalWebhookPayload();

        assertThat(GitHubUpdateGlobalWebhookPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateGlobalWebhookPayloadConfigIsCopied() {
        final GitHubUpdateGlobalWebhookPayloadConfig fixture =
                EnterpriseAdminCatalogFixtures.updateGlobalWebhookPayloadConfig();

        assertThat(GitHubUpdateGlobalWebhookPayloadConfigBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateLdapMappingForTeamPayloadIsCopied() {
        final GitHubUpdateLdapMappingForTeamPayload fixture =
                EnterpriseAdminCatalogFixtures.updateLdapMappingForTeamPayload();

        assertThat(GitHubUpdateLdapMappingForTeamPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateLdapMappingForUserPayloadIsCopied() {
        final GitHubUpdateLdapMappingForUserPayload fixture =
                EnterpriseAdminCatalogFixtures.updateLdapMappingForUserPayload();

        assertThat(GitHubUpdateLdapMappingForUserPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateNetworkConfigurationForEnterprisePayloadIsCopied() {
        final GitHubUpdateNetworkConfigurationForEnterprisePayload fixture =
                EnterpriseAdminCatalogFixtures.updateNetworkConfigurationForEnterprisePayload();

        assertThat(GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOrgNameIsCopied() {
        final GitHubUpdateOrgName fixture = EnterpriseAdminCatalogFixtures.updateOrgName();

        assertThat(GitHubUpdateOrgNameBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOrgNamePayloadIsCopied() {
        final GitHubUpdateOrgNamePayload fixture = EnterpriseAdminCatalogFixtures.updateOrgNamePayload();

        assertThat(GitHubUpdateOrgNamePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePreReceiveEnvironmentPayloadIsCopied() {
        final GitHubUpdatePreReceiveEnvironmentPayload fixture =
                EnterpriseAdminCatalogFixtures.updatePreReceiveEnvironmentPayload();

        assertThat(GitHubUpdatePreReceiveEnvironmentPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePreReceiveHookEnforcementForOrgPayloadIsCopied() {
        final GitHubUpdatePreReceiveHookEnforcementForOrgPayload fixture =
                EnterpriseAdminCatalogFixtures.updatePreReceiveHookEnforcementForOrgPayload();

        assertThat(GitHubUpdatePreReceiveHookEnforcementForOrgPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePreReceiveHookEnforcementForRepoPayloadIsCopied() {
        final GitHubUpdatePreReceiveHookEnforcementForRepoPayload fixture =
                EnterpriseAdminCatalogFixtures.updatePreReceiveHookEnforcementForRepoPayload();

        assertThat(GitHubUpdatePreReceiveHookEnforcementForRepoPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePreReceiveHookPayloadIsCopied() {
        final GitHubUpdatePreReceiveHookPayload fixture = EnterpriseAdminCatalogFixtures.updatePreReceiveHookPayload();

        assertThat(GitHubUpdatePreReceiveHookPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateUsernameForUserPayloadIsCopied() {
        final GitHubUpdateUsernameForUserPayload fixture =
                EnterpriseAdminCatalogFixtures.updateUsernameForUserPayload();

        assertThat(GitHubUpdateUsernameForUserPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateUsernameForUserResponseIsCopied() {
        final GitHubUpdateUsernameForUserResponse fixture =
                EnterpriseAdminCatalogFixtures.updateUsernameForUserResponse();

        assertThat(GitHubUpdateUsernameForUserResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateVssManualMatchPayloadIsCopied() {
        final GitHubUpdateVssManualMatchPayload fixture = EnterpriseAdminCatalogFixtures.updateVssManualMatchPayload();

        assertThat(GitHubUpdateVssManualMatchPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserEmailIsCopied() {
        final GitHubUserEmail fixture = EnterpriseAdminCatalogFixtures.userEmail();

        assertThat(GitHubUserEmailBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserEmailResponseIsCopied() {
        final GitHubUserEmailResponse fixture = EnterpriseAdminCatalogFixtures.userEmailResponse();

        assertThat(GitHubUserEmailResponseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserNameIsCopied() {
        final GitHubUserName fixture = EnterpriseAdminCatalogFixtures.userName();

        assertThat(GitHubUserNameBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserNameResponseIsCopied() {
        final GitHubUserNameResponse fixture = EnterpriseAdminCatalogFixtures.userNameResponse();

        assertThat(GitHubUserNameResponseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserResponseIsCopied() {
        final GitHubUserResponse fixture = EnterpriseAdminCatalogFixtures.userResponse();

        assertThat(GitHubUserResponseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserRoleIsCopied() {
        final GitHubUserRole fixture = EnterpriseAdminCatalogFixtures.userRole();

        assertThat(GitHubUserRoleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVisualStudioSubscriptionAssignmentIsCopied() {
        final GitHubVisualStudioSubscriptionAssignment fixture =
                EnterpriseAdminCatalogFixtures.visualStudioSubscriptionAssignment();

        assertThat(GitHubVisualStudioSubscriptionAssignmentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenVisualStudioSubscriptionsPageIsCopied() {
        final GitHubVisualStudioSubscriptionsPage fixture =
                EnterpriseAdminCatalogFixtures.visualStudioSubscriptionsPage();

        assertThat(GitHubVisualStudioSubscriptionsPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
