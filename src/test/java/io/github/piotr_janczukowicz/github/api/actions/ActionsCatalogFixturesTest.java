package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ActionsCatalogFixturesTest {

    @Test
    void actionsArtifactAndLogRetention_shouldEqualItsBuilderCopy() {
        final GitHubActionsArtifactAndLogRetention fixture = ActionsCatalogFixtures.actionsArtifactAndLogRetention();

        assertThat(GitHubActionsArtifactAndLogRetentionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsArtifactAndLogRetentionResponse_shouldEqualItsBuilderCopy() {
        final GitHubActionsArtifactAndLogRetentionResponse fixture =
                ActionsCatalogFixtures.actionsArtifactAndLogRetentionResponse();

        assertThat(GitHubActionsArtifactAndLogRetentionResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsCache_shouldEqualItsBuilderCopy() {
        final GitHubActionsCache fixture = ActionsCatalogFixtures.actionsCache();

        assertThat(GitHubActionsCacheBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void actionsCacheList_shouldEqualItsBuilderCopy() {
        final GitHubActionsCacheList fixture = ActionsCatalogFixtures.actionsCacheList();

        assertThat(GitHubActionsCacheListBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void actionsCacheRetentionLimitForEnterprise_shouldEqualItsBuilderCopy() {
        final GitHubActionsCacheRetentionLimitForEnterprise fixture =
                ActionsCatalogFixtures.actionsCacheRetentionLimitForEnterprise();

        assertThat(GitHubActionsCacheRetentionLimitForEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsCacheRetentionLimitForOrganization_shouldEqualItsBuilderCopy() {
        final GitHubActionsCacheRetentionLimitForOrganization fixture =
                ActionsCatalogFixtures.actionsCacheRetentionLimitForOrganization();

        assertThat(GitHubActionsCacheRetentionLimitForOrganizationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsCacheRetentionLimitForRepository_shouldEqualItsBuilderCopy() {
        final GitHubActionsCacheRetentionLimitForRepository fixture =
                ActionsCatalogFixtures.actionsCacheRetentionLimitForRepository();

        assertThat(GitHubActionsCacheRetentionLimitForRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsCacheStorageLimitForEnterprise_shouldEqualItsBuilderCopy() {
        final GitHubActionsCacheStorageLimitForEnterprise fixture =
                ActionsCatalogFixtures.actionsCacheStorageLimitForEnterprise();

        assertThat(GitHubActionsCacheStorageLimitForEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsCacheStorageLimitForOrganization_shouldEqualItsBuilderCopy() {
        final GitHubActionsCacheStorageLimitForOrganization fixture =
                ActionsCatalogFixtures.actionsCacheStorageLimitForOrganization();

        assertThat(GitHubActionsCacheStorageLimitForOrganizationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsCacheStorageLimitForRepository_shouldEqualItsBuilderCopy() {
        final GitHubActionsCacheStorageLimitForRepository fixture =
                ActionsCatalogFixtures.actionsCacheStorageLimitForRepository();

        assertThat(GitHubActionsCacheStorageLimitForRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsCacheUsageByRepository_shouldEqualItsBuilderCopy() {
        final GitHubActionsCacheUsageByRepository fixture = ActionsCatalogFixtures.actionsCacheUsageByRepository();

        assertThat(GitHubActionsCacheUsageByRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsCacheUsageOrgEnterprise_shouldEqualItsBuilderCopy() {
        final GitHubActionsCacheUsageOrgEnterprise fixture = ActionsCatalogFixtures.actionsCacheUsageOrgEnterprise();

        assertThat(GitHubActionsCacheUsageOrgEnterpriseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsCacheUsagePolicyEnterprise_shouldEqualItsBuilderCopy() {
        final GitHubActionsCacheUsagePolicyEnterprise fixture =
                ActionsCatalogFixtures.actionsCacheUsagePolicyEnterprise();

        assertThat(GitHubActionsCacheUsagePolicyEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsCacheUsagePolicyForRepository_shouldEqualItsBuilderCopy() {
        final GitHubActionsCacheUsagePolicyForRepository fixture =
                ActionsCatalogFixtures.actionsCacheUsagePolicyForRepository();

        assertThat(GitHubActionsCacheUsagePolicyForRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsCacheUsages_shouldEqualItsBuilderCopy() {
        final GitHubActionsCacheUsages fixture = ActionsCatalogFixtures.actionsCacheUsages();

        assertThat(GitHubActionsCacheUsagesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void actionsCustomImageVersions_shouldEqualItsBuilderCopy() {
        final GitHubActionsCustomImageVersions fixture = ActionsCatalogFixtures.actionsCustomImageVersions();

        assertThat(GitHubActionsCustomImageVersionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsCustomImageVersionsForEnterprise_shouldEqualItsBuilderCopy() {
        final GitHubActionsCustomImageVersionsForEnterprise fixture =
                ActionsCatalogFixtures.actionsCustomImageVersionsForEnterprise();

        assertThat(GitHubActionsCustomImageVersionsForEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsCustomImages_shouldEqualItsBuilderCopy() {
        final GitHubActionsCustomImages fixture = ActionsCatalogFixtures.actionsCustomImages();

        assertThat(GitHubActionsCustomImagesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void actionsCustomImagesForEnterprise_shouldEqualItsBuilderCopy() {
        final GitHubActionsCustomImagesForEnterprise fixture =
                ActionsCatalogFixtures.actionsCustomImagesForEnterprise();

        assertThat(GitHubActionsCustomImagesForEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsEnterprisePermissions_shouldEqualItsBuilderCopy() {
        final GitHubActionsEnterprisePermissions fixture = ActionsCatalogFixtures.actionsEnterprisePermissions();

        assertThat(GitHubActionsEnterprisePermissionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsForkPrContributorApproval_shouldEqualItsBuilderCopy() {
        final GitHubActionsForkPrContributorApproval fixture =
                ActionsCatalogFixtures.actionsForkPrContributorApproval();

        assertThat(GitHubActionsForkPrContributorApprovalBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsForkPrWorkflowsPrivateRepos_shouldEqualItsBuilderCopy() {
        final GitHubActionsForkPrWorkflowsPrivateRepos fixture =
                ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateRepos();

        assertThat(GitHubActionsForkPrWorkflowsPrivateReposBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsForkPrWorkflowsPrivateReposRequest_shouldEqualItsBuilderCopy() {
        final GitHubActionsForkPrWorkflowsPrivateReposRequest fixture =
                ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateReposRequest();

        assertThat(GitHubActionsForkPrWorkflowsPrivateReposRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsGetDefaultWorkflowPermissions_shouldEqualItsBuilderCopy() {
        final GitHubActionsGetDefaultWorkflowPermissions fixture =
                ActionsCatalogFixtures.actionsGetDefaultWorkflowPermissions();

        assertThat(GitHubActionsGetDefaultWorkflowPermissionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsGitHubOwnedImagesForEnterprise_shouldEqualItsBuilderCopy() {
        final GitHubActionsGitHubOwnedImagesForEnterprise fixture =
                ActionsCatalogFixtures.actionsGitHubOwnedImagesForEnterprise();

        assertThat(GitHubActionsGitHubOwnedImagesForEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsHostedRunner_shouldEqualItsBuilderCopy() {
        final GitHubActionsHostedRunner fixture = ActionsCatalogFixtures.actionsHostedRunner();

        assertThat(GitHubActionsHostedRunnerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void actionsHostedRunnerCuratedImage_shouldEqualItsBuilderCopy() {
        final GitHubActionsHostedRunnerCuratedImage fixture = ActionsCatalogFixtures.actionsHostedRunnerCuratedImage();

        assertThat(GitHubActionsHostedRunnerCuratedImageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsHostedRunnerCustomImage_shouldEqualItsBuilderCopy() {
        final GitHubActionsHostedRunnerCustomImage fixture = ActionsCatalogFixtures.actionsHostedRunnerCustomImage();

        assertThat(GitHubActionsHostedRunnerCustomImageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsHostedRunnerCustomImageVersion_shouldEqualItsBuilderCopy() {
        final GitHubActionsHostedRunnerCustomImageVersion fixture =
                ActionsCatalogFixtures.actionsHostedRunnerCustomImageVersion();

        assertThat(GitHubActionsHostedRunnerCustomImageVersionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsHostedRunnerImages_shouldEqualItsBuilderCopy() {
        final GitHubActionsHostedRunnerImages fixture = ActionsCatalogFixtures.actionsHostedRunnerImages();

        assertThat(GitHubActionsHostedRunnerImagesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsHostedRunnerLimits_shouldEqualItsBuilderCopy() {
        final GitHubActionsHostedRunnerLimits fixture = ActionsCatalogFixtures.actionsHostedRunnerLimits();

        assertThat(GitHubActionsHostedRunnerLimitsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsHostedRunnerLimitsPublicIps_shouldEqualItsBuilderCopy() {
        final GitHubActionsHostedRunnerLimitsPublicIps fixture =
                ActionsCatalogFixtures.actionsHostedRunnerLimitsPublicIps();

        assertThat(GitHubActionsHostedRunnerLimitsPublicIpsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsHostedRunnerMachineSpec_shouldEqualItsBuilderCopy() {
        final GitHubActionsHostedRunnerMachineSpec fixture = ActionsCatalogFixtures.actionsHostedRunnerMachineSpec();

        assertThat(GitHubActionsHostedRunnerMachineSpecBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsHostedRunnerMachineSpecs_shouldEqualItsBuilderCopy() {
        final GitHubActionsHostedRunnerMachineSpecs fixture = ActionsCatalogFixtures.actionsHostedRunnerMachineSpecs();

        assertThat(GitHubActionsHostedRunnerMachineSpecsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsHostedRunnerMachineSpecsForEnterprise_shouldEqualItsBuilderCopy() {
        final GitHubActionsHostedRunnerMachineSpecsForEnterprise fixture =
                ActionsCatalogFixtures.actionsHostedRunnerMachineSpecsForEnterprise();

        assertThat(GitHubActionsHostedRunnerMachineSpecsForEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsHostedRunnerPlatforms_shouldEqualItsBuilderCopy() {
        final GitHubActionsHostedRunnerPlatforms fixture = ActionsCatalogFixtures.actionsHostedRunnerPlatforms();

        assertThat(GitHubActionsHostedRunnerPlatformsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsHostedRunnerPlatformsForEnterprise_shouldEqualItsBuilderCopy() {
        final GitHubActionsHostedRunnerPlatformsForEnterprise fixture =
                ActionsCatalogFixtures.actionsHostedRunnerPlatformsForEnterprise();

        assertThat(GitHubActionsHostedRunnerPlatformsForEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsHostedRunnerPoolImage_shouldEqualItsBuilderCopy() {
        final GitHubActionsHostedRunnerPoolImage fixture = ActionsCatalogFixtures.actionsHostedRunnerPoolImage();

        assertThat(GitHubActionsHostedRunnerPoolImageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsHostedRunners_shouldEqualItsBuilderCopy() {
        final GitHubActionsHostedRunners fixture = ActionsCatalogFixtures.actionsHostedRunners();

        assertThat(GitHubActionsHostedRunnersBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void actionsHostedRunnersForEnterprise_shouldEqualItsBuilderCopy() {
        final GitHubActionsHostedRunnersForEnterprise fixture =
                ActionsCatalogFixtures.actionsHostedRunnersForEnterprise();

        assertThat(GitHubActionsHostedRunnersForEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsOidcCustomIssuerPolicyForEnterprise_shouldEqualItsBuilderCopy() {
        final GitHubActionsOidcCustomIssuerPolicyForEnterprise fixture =
                ActionsCatalogFixtures.actionsOidcCustomIssuerPolicyForEnterprise();

        assertThat(GitHubActionsOidcCustomIssuerPolicyForEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsOrganizationPermissions_shouldEqualItsBuilderCopy() {
        final GitHubActionsOrganizationPermissions fixture = ActionsCatalogFixtures.actionsOrganizationPermissions();

        assertThat(GitHubActionsOrganizationPermissionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsPartnerImagesForEnterprise_shouldEqualItsBuilderCopy() {
        final GitHubActionsPartnerImagesForEnterprise fixture =
                ActionsCatalogFixtures.actionsPartnerImagesForEnterprise();

        assertThat(GitHubActionsPartnerImagesForEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsPolicies_shouldEqualItsBuilderCopy() {
        final GitHubActionsPolicies fixture = ActionsCatalogFixtures.actionsPolicies();

        assertThat(GitHubActionsPoliciesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void actionsPoliciesForEnterprise_shouldEqualItsBuilderCopy() {
        final GitHubActionsPoliciesForEnterprise fixture = ActionsCatalogFixtures.actionsPoliciesForEnterprise();

        assertThat(GitHubActionsPoliciesForEnterpriseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsPolicy_shouldEqualItsBuilderCopy() {
        final GitHubActionsPolicy fixture = ActionsCatalogFixtures.actionsPolicy();

        assertThat(GitHubActionsPolicyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void actionsPolicyConditions_shouldEqualItsBuilderCopy() {
        final GitHubActionsPolicyConditions fixture = ActionsCatalogFixtures.actionsPolicyConditions();

        assertThat(GitHubActionsPolicyConditionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsPolicyEnterpriseConditions_shouldEqualItsBuilderCopy() {
        final GitHubActionsPolicyEnterpriseConditions fixture =
                ActionsCatalogFixtures.actionsPolicyEnterpriseConditions();

        assertThat(GitHubActionsPolicyEnterpriseConditionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsPolicyLink_shouldEqualItsBuilderCopy() {
        final GitHubActionsPolicyLink fixture = ActionsCatalogFixtures.actionsPolicyLink();

        assertThat(GitHubActionsPolicyLinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void actionsPolicyLinks_shouldEqualItsBuilderCopy() {
        final GitHubActionsPolicyLinks fixture = ActionsCatalogFixtures.actionsPolicyLinks();

        assertThat(GitHubActionsPolicyLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void actionsPolicyOrgConditions_shouldEqualItsBuilderCopy() {
        final GitHubActionsPolicyOrgConditions fixture = ActionsCatalogFixtures.actionsPolicyOrgConditions();

        assertThat(GitHubActionsPolicyOrgConditionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsPolicyRepoConditions_shouldEqualItsBuilderCopy() {
        final GitHubActionsPolicyRepoConditions fixture = ActionsCatalogFixtures.actionsPolicyRepoConditions();

        assertThat(GitHubActionsPolicyRepoConditionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsPolicyWorkflowPathCondition_shouldEqualItsBuilderCopy() {
        final GitHubActionsPolicyWorkflowPathCondition fixture =
                ActionsCatalogFixtures.actionsPolicyWorkflowPathCondition();

        assertThat(GitHubActionsPolicyWorkflowPathConditionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsPolicyWorkflowPathConditionWorkflowPath_shouldEqualItsBuilderCopy() {
        final GitHubActionsPolicyWorkflowPathConditionWorkflowPath fixture =
                ActionsCatalogFixtures.actionsPolicyWorkflowPathConditionWorkflowPath();

        assertThat(GitHubActionsPolicyWorkflowPathConditionWorkflowPathBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsRepositoryPermissions_shouldEqualItsBuilderCopy() {
        final GitHubActionsRepositoryPermissions fixture = ActionsCatalogFixtures.actionsRepositoryPermissions();

        assertThat(GitHubActionsRepositoryPermissionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsRuleParamsActor_shouldEqualItsBuilderCopy() {
        final GitHubActionsRuleParamsActor fixture = ActionsCatalogFixtures.actionsRuleParamsActor();

        assertThat(GitHubActionsRuleParamsActorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void actionsRuleRestrictActionEvents_shouldEqualItsBuilderCopy() {
        final GitHubActionsRuleRestrictActionEvents fixture = ActionsCatalogFixtures.actionsRuleRestrictActionEvents();

        assertThat(GitHubActionsRuleRestrictActionEventsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsRuleRestrictActionEventsParameters_shouldEqualItsBuilderCopy() {
        final GitHubActionsRuleRestrictActionEventsParameters fixture =
                ActionsCatalogFixtures.actionsRuleRestrictActionEventsParameters();

        assertThat(GitHubActionsRuleRestrictActionEventsParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsRuleRestrictActionsActors_shouldEqualItsBuilderCopy() {
        final GitHubActionsRuleRestrictActionsActors fixture =
                ActionsCatalogFixtures.actionsRuleRestrictActionsActors();

        assertThat(GitHubActionsRuleRestrictActionsActorsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsRuleRestrictActionsActorsParameters_shouldEqualItsBuilderCopy() {
        final GitHubActionsRuleRestrictActionsActorsParameters fixture =
                ActionsCatalogFixtures.actionsRuleRestrictActionsActorsParameters();

        assertThat(GitHubActionsRuleRestrictActionsActorsParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsSecrets_shouldEqualItsBuilderCopy() {
        final GitHubActionsSecrets fixture = ActionsCatalogFixtures.actionsSecrets();

        assertThat(GitHubActionsSecretsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void actionsSetDefaultWorkflowPermissions_shouldEqualItsBuilderCopy() {
        final GitHubActionsSetDefaultWorkflowPermissions fixture =
                ActionsCatalogFixtures.actionsSetDefaultWorkflowPermissions();

        assertThat(GitHubActionsSetDefaultWorkflowPermissionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void actionsVariables_shouldEqualItsBuilderCopy() {
        final GitHubActionsVariables fixture = ActionsCatalogFixtures.actionsVariables();

        assertThat(GitHubActionsVariablesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void actionsWorkflowAccessToRepository_shouldEqualItsBuilderCopy() {
        final GitHubActionsWorkflowAccessToRepository fixture =
                ActionsCatalogFixtures.actionsWorkflowAccessToRepository();

        assertThat(GitHubActionsWorkflowAccessToRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void addCustomLabelsToSelfHostedRunnerForEnterprisePayload_shouldEqualItsBuilderCopy() {
        final GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayload fixture =
                ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForEnterprisePayload();

        assertThat(GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void addCustomLabelsToSelfHostedRunnerForOrgPayload_shouldEqualItsBuilderCopy() {
        final GitHubAddCustomLabelsToSelfHostedRunnerForOrgPayload fixture =
                ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForOrgPayload();

        assertThat(GitHubAddCustomLabelsToSelfHostedRunnerForOrgPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void addCustomLabelsToSelfHostedRunnerForRepoPayload_shouldEqualItsBuilderCopy() {
        final GitHubAddCustomLabelsToSelfHostedRunnerForRepoPayload fixture =
                ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForRepoPayload();

        assertThat(GitHubAddCustomLabelsToSelfHostedRunnerForRepoPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void artifact_shouldEqualItsBuilderCopy() {
        final GitHubArtifact fixture = ActionsCatalogFixtures.artifact();

        assertThat(GitHubArtifactBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void artifactWorkflowRun_shouldEqualItsBuilderCopy() {
        final GitHubArtifactWorkflowRun fixture = ActionsCatalogFixtures.artifactWorkflowRun();

        assertThat(GitHubArtifactWorkflowRunBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void artifacts_shouldEqualItsBuilderCopy() {
        final GitHubArtifacts fixture = ActionsCatalogFixtures.artifacts();

        assertThat(GitHubArtifactsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void authenticationToken_shouldEqualItsBuilderCopy() {
        final GitHubAuthenticationToken fixture = ActionsCatalogFixtures.authenticationToken();

        assertThat(GitHubAuthenticationTokenBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void concurrencyGroup_shouldEqualItsBuilderCopy() {
        final GitHubConcurrencyGroup fixture = ActionsCatalogFixtures.concurrencyGroup();

        assertThat(GitHubConcurrencyGroupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void concurrencyGroupList_shouldEqualItsBuilderCopy() {
        final GitHubConcurrencyGroupList fixture = ActionsCatalogFixtures.concurrencyGroupList();

        assertThat(GitHubConcurrencyGroupListBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void concurrencyGroupListEntry_shouldEqualItsBuilderCopy() {
        final GitHubConcurrencyGroupListEntry fixture = ActionsCatalogFixtures.concurrencyGroupListEntry();

        assertThat(GitHubConcurrencyGroupListEntryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void concurrencyGroupMember_shouldEqualItsBuilderCopy() {
        final GitHubConcurrencyGroupMember fixture = ActionsCatalogFixtures.concurrencyGroupMember();

        assertThat(GitHubConcurrencyGroupMemberBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void concurrencyGroupRunList_shouldEqualItsBuilderCopy() {
        final GitHubConcurrencyGroupRunList fixture = ActionsCatalogFixtures.concurrencyGroupRunList();

        assertThat(GitHubConcurrencyGroupRunListBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void concurrencyGroupRunListEntry_shouldEqualItsBuilderCopy() {
        final GitHubConcurrencyGroupRunListEntry fixture = ActionsCatalogFixtures.concurrencyGroupRunListEntry();

        assertThat(GitHubConcurrencyGroupRunListEntryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void concurrencyGroupRunMember_shouldEqualItsBuilderCopy() {
        final GitHubConcurrencyGroupRunMember fixture = ActionsCatalogFixtures.concurrencyGroupRunMember();

        assertThat(GitHubConcurrencyGroupRunMemberBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createEnterpriseActionsPolicyPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateEnterpriseActionsPolicyPayload fixture =
                ActionsCatalogFixtures.createEnterpriseActionsPolicyPayload();

        assertThat(GitHubCreateEnterpriseActionsPolicyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createEnvironmentVariablePayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateEnvironmentVariablePayload fixture =
                ActionsCatalogFixtures.createEnvironmentVariablePayload();

        assertThat(GitHubCreateEnvironmentVariablePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createHostedRunnerEnterpriseImage_shouldEqualItsBuilderCopy() {
        final GitHubCreateHostedRunnerEnterpriseImage fixture =
                ActionsCatalogFixtures.createHostedRunnerEnterpriseImage();

        assertThat(GitHubCreateHostedRunnerEnterpriseImageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createHostedRunnerForEnterprisePayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateHostedRunnerForEnterprisePayload fixture =
                ActionsCatalogFixtures.createHostedRunnerForEnterprisePayload();

        assertThat(GitHubCreateHostedRunnerForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createHostedRunnerForOrgPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateHostedRunnerForOrgPayload fixture = ActionsCatalogFixtures.createHostedRunnerForOrgPayload();

        assertThat(GitHubCreateHostedRunnerForOrgPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createHostedRunnerImage_shouldEqualItsBuilderCopy() {
        final GitHubCreateHostedRunnerImage fixture = ActionsCatalogFixtures.createHostedRunnerImage();

        assertThat(GitHubCreateHostedRunnerImageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrUpdateEnvironmentSecretPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrUpdateEnvironmentSecretPayload fixture =
                ActionsCatalogFixtures.createOrUpdateEnvironmentSecretPayload();

        assertThat(GitHubCreateOrUpdateEnvironmentSecretPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrUpdateOrgSecretPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrUpdateOrgSecretPayload fixture = ActionsCatalogFixtures.createOrUpdateOrgSecretPayload();

        assertThat(GitHubCreateOrUpdateOrgSecretPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrUpdateRepoSecretPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrUpdateRepoSecretPayload fixture = ActionsCatalogFixtures.createOrUpdateRepoSecretPayload();

        assertThat(GitHubCreateOrUpdateRepoSecretPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrgActionsPolicyPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrgActionsPolicyPayload fixture = ActionsCatalogFixtures.createOrgActionsPolicyPayload();

        assertThat(GitHubCreateOrgActionsPolicyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrgVariablePayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrgVariablePayload fixture = ActionsCatalogFixtures.createOrgVariablePayload();

        assertThat(GitHubCreateOrgVariablePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createRepoActionsPolicyPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateRepoActionsPolicyPayload fixture = ActionsCatalogFixtures.createRepoActionsPolicyPayload();

        assertThat(GitHubCreateRepoActionsPolicyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createRepoVariablePayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateRepoVariablePayload fixture = ActionsCatalogFixtures.createRepoVariablePayload();

        assertThat(GitHubCreateRepoVariablePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createSelfHostedRunnerGroupForEnterprisePayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateSelfHostedRunnerGroupForEnterprisePayload fixture =
                ActionsCatalogFixtures.createSelfHostedRunnerGroupForEnterprisePayload();

        assertThat(GitHubCreateSelfHostedRunnerGroupForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createSelfHostedRunnerGroupForOrgPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateSelfHostedRunnerGroupForOrgPayload fixture =
                ActionsCatalogFixtures.createSelfHostedRunnerGroupForOrgPayload();

        assertThat(GitHubCreateSelfHostedRunnerGroupForOrgPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createWorkflowDispatchPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateWorkflowDispatchPayload fixture = ActionsCatalogFixtures.createWorkflowDispatchPayload();

        assertThat(GitHubCreateWorkflowDispatchPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void deleteActionsCacheByKeyFilter_shouldEqualItsBuilderCopy() {
        final GitHubDeleteActionsCacheByKeyFilter fixture = ActionsCatalogFixtures.deleteActionsCacheByKeyFilter();

        assertThat(GitHubDeleteActionsCacheByKeyFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void environmentApprovals_shouldEqualItsBuilderCopy() {
        final GitHubEnvironmentApprovals fixture = ActionsCatalogFixtures.environmentApprovals();

        assertThat(GitHubEnvironmentApprovalsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void environmentApprovalsEnvironment_shouldEqualItsBuilderCopy() {
        final GitHubEnvironmentApprovalsEnvironment fixture = ActionsCatalogFixtures.environmentApprovalsEnvironment();

        assertThat(GitHubEnvironmentApprovalsEnvironmentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void generateRunnerJitconfigForEnterprisePayload_shouldEqualItsBuilderCopy() {
        final GitHubGenerateRunnerJitconfigForEnterprisePayload fixture =
                ActionsCatalogFixtures.generateRunnerJitconfigForEnterprisePayload();

        assertThat(GitHubGenerateRunnerJitconfigForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void generateRunnerJitconfigForOrgPayload_shouldEqualItsBuilderCopy() {
        final GitHubGenerateRunnerJitconfigForOrgPayload fixture =
                ActionsCatalogFixtures.generateRunnerJitconfigForOrgPayload();

        assertThat(GitHubGenerateRunnerJitconfigForOrgPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void generateRunnerJitconfigForRepoPayload_shouldEqualItsBuilderCopy() {
        final GitHubGenerateRunnerJitconfigForRepoPayload fixture =
                ActionsCatalogFixtures.generateRunnerJitconfigForRepoPayload();

        assertThat(GitHubGenerateRunnerJitconfigForRepoPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getActionsCacheListFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetActionsCacheListFilter fixture = ActionsCatalogFixtures.getActionsCacheListFilter();

        assertThat(GitHubGetActionsCacheListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getConcurrencyGroupForRepositoryFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetConcurrencyGroupForRepositoryFilter fixture =
                ActionsCatalogFixtures.getConcurrencyGroupForRepositoryFilter();

        assertThat(GitHubGetConcurrencyGroupForRepositoryFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getOrgActionsPoliciesFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetOrgActionsPoliciesFilter fixture = ActionsCatalogFixtures.getOrgActionsPoliciesFilter();

        assertThat(GitHubGetOrgActionsPoliciesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getRepoActionsPoliciesFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetRepoActionsPoliciesFilter fixture = ActionsCatalogFixtures.getRepoActionsPoliciesFilter();

        assertThat(GitHubGetRepoActionsPoliciesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getWorkflowRunAttemptFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetWorkflowRunAttemptFilter fixture = ActionsCatalogFixtures.getWorkflowRunAttemptFilter();

        assertThat(GitHubGetWorkflowRunAttemptFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getWorkflowRunFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetWorkflowRunFilter fixture = ActionsCatalogFixtures.getWorkflowRunFilter();

        assertThat(GitHubGetWorkflowRunFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void job_shouldEqualItsBuilderCopy() {
        final GitHubJob fixture = ActionsCatalogFixtures.job();

        assertThat(GitHubJobBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void jobStep_shouldEqualItsBuilderCopy() {
        final GitHubJobStep fixture = ActionsCatalogFixtures.jobStep();

        assertThat(GitHubJobStepBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void jobs_shouldEqualItsBuilderCopy() {
        final GitHubJobs fixture = ActionsCatalogFixtures.jobs();

        assertThat(GitHubJobsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listArtifactsForRepoFilter_shouldEqualItsBuilderCopy() {
        final GitHubListArtifactsForRepoFilter fixture = ActionsCatalogFixtures.listArtifactsForRepoFilter();

        assertThat(GitHubListArtifactsForRepoFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listJobsForWorkflowRunFilter_shouldEqualItsBuilderCopy() {
        final GitHubListJobsForWorkflowRunFilter fixture = ActionsCatalogFixtures.listJobsForWorkflowRunFilter();

        assertThat(GitHubListJobsForWorkflowRunFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listSelfHostedRunnerGroupsForEnterpriseFilter_shouldEqualItsBuilderCopy() {
        final GitHubListSelfHostedRunnerGroupsForEnterpriseFilter fixture =
                ActionsCatalogFixtures.listSelfHostedRunnerGroupsForEnterpriseFilter();

        assertThat(GitHubListSelfHostedRunnerGroupsForEnterpriseFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listSelfHostedRunnerGroupsForOrgFilter_shouldEqualItsBuilderCopy() {
        final GitHubListSelfHostedRunnerGroupsForOrgFilter fixture =
                ActionsCatalogFixtures.listSelfHostedRunnerGroupsForOrgFilter();

        assertThat(GitHubListSelfHostedRunnerGroupsForOrgFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listSelfHostedRunnersForEnterpriseFilter_shouldEqualItsBuilderCopy() {
        final GitHubListSelfHostedRunnersForEnterpriseFilter fixture =
                ActionsCatalogFixtures.listSelfHostedRunnersForEnterpriseFilter();

        assertThat(GitHubListSelfHostedRunnersForEnterpriseFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listSelfHostedRunnersForOrgFilter_shouldEqualItsBuilderCopy() {
        final GitHubListSelfHostedRunnersForOrgFilter fixture =
                ActionsCatalogFixtures.listSelfHostedRunnersForOrgFilter();

        assertThat(GitHubListSelfHostedRunnersForOrgFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listSelfHostedRunnersForRepoFilter_shouldEqualItsBuilderCopy() {
        final GitHubListSelfHostedRunnersForRepoFilter fixture =
                ActionsCatalogFixtures.listSelfHostedRunnersForRepoFilter();

        assertThat(GitHubListSelfHostedRunnersForRepoFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listWorkflowRunArtifactsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListWorkflowRunArtifactsFilter fixture = ActionsCatalogFixtures.listWorkflowRunArtifactsFilter();

        assertThat(GitHubListWorkflowRunArtifactsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listWorkflowRunsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListWorkflowRunsFilter fixture = ActionsCatalogFixtures.listWorkflowRunsFilter();

        assertThat(GitHubListWorkflowRunsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listWorkflowRunsForRepoFilter_shouldEqualItsBuilderCopy() {
        final GitHubListWorkflowRunsForRepoFilter fixture = ActionsCatalogFixtures.listWorkflowRunsForRepoFilter();

        assertThat(GitHubListWorkflowRunsForRepoFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void oidcCustomPropertyInclusion_shouldEqualItsBuilderCopy() {
        final GitHubOidcCustomPropertyInclusion fixture = ActionsCatalogFixtures.oidcCustomPropertyInclusion();

        assertThat(GitHubOidcCustomPropertyInclusionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void oidcCustomPropertyInclusionInput_shouldEqualItsBuilderCopy() {
        final GitHubOidcCustomPropertyInclusionInput fixture =
                ActionsCatalogFixtures.oidcCustomPropertyInclusionInput();

        assertThat(GitHubOidcCustomPropertyInclusionInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void oidcCustomSub_shouldEqualItsBuilderCopy() {
        final GitHubOidcCustomSub fixture = ActionsCatalogFixtures.oidcCustomSub();

        assertThat(GitHubOidcCustomSubBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void oidcCustomSubRepo_shouldEqualItsBuilderCopy() {
        final GitHubOidcCustomSubRepo fixture = ActionsCatalogFixtures.oidcCustomSubRepo();

        assertThat(GitHubOidcCustomSubRepoBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void organizationActionsSecrets_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationActionsSecrets fixture = ActionsCatalogFixtures.organizationActionsSecrets();

        assertThat(GitHubOrganizationActionsSecretsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationActionsVariables_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationActionsVariables fixture = ActionsCatalogFixtures.organizationActionsVariables();

        assertThat(GitHubOrganizationActionsVariablesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pendingDeployment_shouldEqualItsBuilderCopy() {
        final GitHubPendingDeployment fixture = ActionsCatalogFixtures.pendingDeployment();

        assertThat(GitHubPendingDeploymentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pendingDeploymentEnvironment_shouldEqualItsBuilderCopy() {
        final GitHubPendingDeploymentEnvironment fixture = ActionsCatalogFixtures.pendingDeploymentEnvironment();

        assertThat(GitHubPendingDeploymentEnvironmentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pendingDeploymentReviewerEntry_shouldEqualItsBuilderCopy() {
        final GitHubPendingDeploymentReviewerEntry fixture = ActionsCatalogFixtures.pendingDeploymentReviewerEntry();

        assertThat(GitHubPendingDeploymentReviewerEntryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void publicIp_shouldEqualItsBuilderCopy() {
        final GitHubPublicIp fixture = ActionsCatalogFixtures.publicIp();

        assertThat(GitHubPublicIpBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void reRunJobForWorkflowRunPayload_shouldEqualItsBuilderCopy() {
        final GitHubReRunJobForWorkflowRunPayload fixture = ActionsCatalogFixtures.reRunJobForWorkflowRunPayload();

        assertThat(GitHubReRunJobForWorkflowRunPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void reRunWorkflowFailedJobsPayload_shouldEqualItsBuilderCopy() {
        final GitHubReRunWorkflowFailedJobsPayload fixture = ActionsCatalogFixtures.reRunWorkflowFailedJobsPayload();

        assertThat(GitHubReRunWorkflowFailedJobsPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void reRunWorkflowPayload_shouldEqualItsBuilderCopy() {
        final GitHubReRunWorkflowPayload fixture = ActionsCatalogFixtures.reRunWorkflowPayload();

        assertThat(GitHubReRunWorkflowPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void referencedWorkflow_shouldEqualItsBuilderCopy() {
        final GitHubReferencedWorkflow fixture = ActionsCatalogFixtures.referencedWorkflow();

        assertThat(GitHubReferencedWorkflowBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void reviewCustomGatesCommentRequired_shouldEqualItsBuilderCopy() {
        final GitHubReviewCustomGatesCommentRequired fixture =
                ActionsCatalogFixtures.reviewCustomGatesCommentRequired();

        assertThat(GitHubReviewCustomGatesCommentRequiredBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void reviewCustomGatesForRunPayload_shouldEqualItsBuilderCopy() {
        final GitHubReviewCustomGatesForRunPayload fixture = ActionsCatalogFixtures.reviewCustomGatesForRunPayload();

        assertThat(GitHubReviewCustomGatesForRunPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void reviewCustomGatesStateRequired_shouldEqualItsBuilderCopy() {
        final GitHubReviewCustomGatesStateRequired fixture = ActionsCatalogFixtures.reviewCustomGatesStateRequired();

        assertThat(GitHubReviewCustomGatesStateRequiredBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void reviewPendingDeploymentsForRunPayload_shouldEqualItsBuilderCopy() {
        final GitHubReviewPendingDeploymentsForRunPayload fixture =
                ActionsCatalogFixtures.reviewPendingDeploymentsForRunPayload();

        assertThat(GitHubReviewPendingDeploymentsForRunPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void runner_shouldEqualItsBuilderCopy() {
        final GitHubRunner fixture = ActionsCatalogFixtures.runner();

        assertThat(GitHubRunnerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void runnerApplication_shouldEqualItsBuilderCopy() {
        final GitHubRunnerApplication fixture = ActionsCatalogFixtures.runnerApplication();

        assertThat(GitHubRunnerApplicationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void runnerGroupHostedRunners_shouldEqualItsBuilderCopy() {
        final GitHubRunnerGroupHostedRunners fixture = ActionsCatalogFixtures.runnerGroupHostedRunners();

        assertThat(GitHubRunnerGroupHostedRunnersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void runnerGroupOrganizationsForEnterprise_shouldEqualItsBuilderCopy() {
        final GitHubRunnerGroupOrganizationsForEnterprise fixture =
                ActionsCatalogFixtures.runnerGroupOrganizationsForEnterprise();

        assertThat(GitHubRunnerGroupOrganizationsForEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void runnerGroupRepositories_shouldEqualItsBuilderCopy() {
        final GitHubRunnerGroupRepositories fixture = ActionsCatalogFixtures.runnerGroupRepositories();

        assertThat(GitHubRunnerGroupRepositoriesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void runnerGroupRunners_shouldEqualItsBuilderCopy() {
        final GitHubRunnerGroupRunners fixture = ActionsCatalogFixtures.runnerGroupRunners();

        assertThat(GitHubRunnerGroupRunnersBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void runnerGroupRunnersForEnterprise_shouldEqualItsBuilderCopy() {
        final GitHubRunnerGroupRunnersForEnterprise fixture = ActionsCatalogFixtures.runnerGroupRunnersForEnterprise();

        assertThat(GitHubRunnerGroupRunnersForEnterpriseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void runnerGroups_shouldEqualItsBuilderCopy() {
        final GitHubRunnerGroups fixture = ActionsCatalogFixtures.runnerGroups();

        assertThat(GitHubRunnerGroupsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void runnerGroupsEnterprise_shouldEqualItsBuilderCopy() {
        final GitHubRunnerGroupsEnterprise fixture = ActionsCatalogFixtures.runnerGroupsEnterprise();

        assertThat(GitHubRunnerGroupsEnterpriseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void runnerGroupsForEnterprise_shouldEqualItsBuilderCopy() {
        final GitHubRunnerGroupsForEnterprise fixture = ActionsCatalogFixtures.runnerGroupsForEnterprise();

        assertThat(GitHubRunnerGroupsForEnterpriseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void runnerGroupsOrg_shouldEqualItsBuilderCopy() {
        final GitHubRunnerGroupsOrg fixture = ActionsCatalogFixtures.runnerGroupsOrg();

        assertThat(GitHubRunnerGroupsOrgBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void runnerJitConfig_shouldEqualItsBuilderCopy() {
        final GitHubRunnerJitConfig fixture = ActionsCatalogFixtures.runnerJitConfig();

        assertThat(GitHubRunnerJitConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void runnerJitConfigForEnterprise_shouldEqualItsBuilderCopy() {
        final GitHubRunnerJitConfigForEnterprise fixture = ActionsCatalogFixtures.runnerJitConfigForEnterprise();

        assertThat(GitHubRunnerJitConfigForEnterpriseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void runnerLabel_shouldEqualItsBuilderCopy() {
        final GitHubRunnerLabel fixture = ActionsCatalogFixtures.runnerLabel();

        assertThat(GitHubRunnerLabelBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void runnerLabels_shouldEqualItsBuilderCopy() {
        final GitHubRunnerLabels fixture = ActionsCatalogFixtures.runnerLabels();

        assertThat(GitHubRunnerLabelsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void runnerLabelsForEnterprise_shouldEqualItsBuilderCopy() {
        final GitHubRunnerLabelsForEnterprise fixture = ActionsCatalogFixtures.runnerLabelsForEnterprise();

        assertThat(GitHubRunnerLabelsForEnterpriseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void runnerVersionDeprecation_shouldEqualItsBuilderCopy() {
        final GitHubRunnerVersionDeprecation fixture = ActionsCatalogFixtures.runnerVersionDeprecation();

        assertThat(GitHubRunnerVersionDeprecationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void runnerVersionDeprecationForEnterprise_shouldEqualItsBuilderCopy() {
        final GitHubRunnerVersionDeprecationForEnterprise fixture =
                ActionsCatalogFixtures.runnerVersionDeprecationForEnterprise();

        assertThat(GitHubRunnerVersionDeprecationForEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void runners_shouldEqualItsBuilderCopy() {
        final GitHubRunners fixture = ActionsCatalogFixtures.runners();

        assertThat(GitHubRunnersBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void runnersForEnterprise_shouldEqualItsBuilderCopy() {
        final GitHubRunnersForEnterprise fixture = ActionsCatalogFixtures.runnersForEnterprise();

        assertThat(GitHubRunnersForEnterpriseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void selectedActions_shouldEqualItsBuilderCopy() {
        final GitHubSelectedActions fixture = ActionsCatalogFixtures.selectedActions();

        assertThat(GitHubSelectedActionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void selectedOrganizationsEnabledActions_shouldEqualItsBuilderCopy() {
        final GitHubSelectedOrganizationsEnabledActions fixture =
                ActionsCatalogFixtures.selectedOrganizationsEnabledActions();

        assertThat(GitHubSelectedOrganizationsEnabledActionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void selectedRepositories_shouldEqualItsBuilderCopy() {
        final GitHubSelectedRepositories fixture = ActionsCatalogFixtures.selectedRepositories();

        assertThat(GitHubSelectedRepositoriesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void selectedRepositoriesEnabledActions_shouldEqualItsBuilderCopy() {
        final GitHubSelectedRepositoriesEnabledActions fixture =
                ActionsCatalogFixtures.selectedRepositoriesEnabledActions();

        assertThat(GitHubSelectedRepositoriesEnabledActionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void selectedRepositoriesSelfHostedRunners_shouldEqualItsBuilderCopy() {
        final GitHubSelectedRepositoriesSelfHostedRunners fixture =
                ActionsCatalogFixtures.selectedRepositoriesSelfHostedRunners();

        assertThat(GitHubSelectedRepositoriesSelfHostedRunnersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void selfHostedRunnersPermissionsForEnterprise_shouldEqualItsBuilderCopy() {
        final GitHubSelfHostedRunnersPermissionsForEnterprise fixture =
                ActionsCatalogFixtures.selfHostedRunnersPermissionsForEnterprise();

        assertThat(GitHubSelfHostedRunnersPermissionsForEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void selfHostedRunnersSettings_shouldEqualItsBuilderCopy() {
        final GitHubSelfHostedRunnersSettings fixture = ActionsCatalogFixtures.selfHostedRunnersSettings();

        assertThat(GitHubSelfHostedRunnersSettingsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void setCustomLabelsForSelfHostedRunnerForEnterprisePayload_shouldEqualItsBuilderCopy() {
        final GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayload fixture =
                ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForEnterprisePayload();

        assertThat(GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setCustomLabelsForSelfHostedRunnerForOrgPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetCustomLabelsForSelfHostedRunnerForOrgPayload fixture =
                ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForOrgPayload();

        assertThat(GitHubSetCustomLabelsForSelfHostedRunnerForOrgPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setCustomLabelsForSelfHostedRunnerForRepoPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetCustomLabelsForSelfHostedRunnerForRepoPayload fixture =
                ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForRepoPayload();

        assertThat(GitHubSetCustomLabelsForSelfHostedRunnerForRepoPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setCustomOidcSubClaimForRepoPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetCustomOidcSubClaimForRepoPayload fixture =
                ActionsCatalogFixtures.setCustomOidcSubClaimForRepoPayload();

        assertThat(GitHubSetCustomOidcSubClaimForRepoPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setGithubActionsPermissionsEnterprisePayload_shouldEqualItsBuilderCopy() {
        final GitHubSetGithubActionsPermissionsEnterprisePayload fixture =
                ActionsCatalogFixtures.setGithubActionsPermissionsEnterprisePayload();

        assertThat(GitHubSetGithubActionsPermissionsEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setGithubActionsPermissionsOrganizationPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetGithubActionsPermissionsOrganizationPayload fixture =
                ActionsCatalogFixtures.setGithubActionsPermissionsOrganizationPayload();

        assertThat(GitHubSetGithubActionsPermissionsOrganizationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setGithubActionsPermissionsRepositoryPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetGithubActionsPermissionsRepositoryPayload fixture =
                ActionsCatalogFixtures.setGithubActionsPermissionsRepositoryPayload();

        assertThat(GitHubSetGithubActionsPermissionsRepositoryPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setOrgAccessToSelfHostedRunnerGroupInEnterprisePayload_shouldEqualItsBuilderCopy() {
        final GitHubSetOrgAccessToSelfHostedRunnerGroupInEnterprisePayload fixture =
                ActionsCatalogFixtures.setOrgAccessToSelfHostedRunnerGroupInEnterprisePayload();

        assertThat(GitHubSetOrgAccessToSelfHostedRunnerGroupInEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setRepoAccessToSelfHostedRunnerGroupInOrgPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetRepoAccessToSelfHostedRunnerGroupInOrgPayload fixture =
                ActionsCatalogFixtures.setRepoAccessToSelfHostedRunnerGroupInOrgPayload();

        assertThat(GitHubSetRepoAccessToSelfHostedRunnerGroupInOrgPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setSelectedOrganizationsEnabledGithubActionsEnterprisePayload_shouldEqualItsBuilderCopy() {
        final GitHubSetSelectedOrganizationsEnabledGithubActionsEnterprisePayload fixture =
                ActionsCatalogFixtures.setSelectedOrganizationsEnabledGithubActionsEnterprisePayload();

        assertThat(GitHubSetSelectedOrganizationsEnabledGithubActionsEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setSelectedReposForOrgSecretPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetSelectedReposForOrgSecretPayload fixture =
                ActionsCatalogFixtures.setSelectedReposForOrgSecretPayload();

        assertThat(GitHubSetSelectedReposForOrgSecretPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setSelectedReposForOrgVariablePayload_shouldEqualItsBuilderCopy() {
        final GitHubSetSelectedReposForOrgVariablePayload fixture =
                ActionsCatalogFixtures.setSelectedReposForOrgVariablePayload();

        assertThat(GitHubSetSelectedReposForOrgVariablePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setSelectedRepositoriesEnabledGithubActionsOrganizationPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetSelectedRepositoriesEnabledGithubActionsOrganizationPayload fixture =
                ActionsCatalogFixtures.setSelectedRepositoriesEnabledGithubActionsOrganizationPayload();

        assertThat(GitHubSetSelectedRepositoriesEnabledGithubActionsOrganizationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setSelectedRepositoriesSelfHostedRunnersOrganizationPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetSelectedRepositoriesSelfHostedRunnersOrganizationPayload fixture =
                ActionsCatalogFixtures.setSelectedRepositoriesSelfHostedRunnersOrganizationPayload();

        assertThat(GitHubSetSelectedRepositoriesSelfHostedRunnersOrganizationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setSelfHostedRunnersInGroupForEnterprisePayload_shouldEqualItsBuilderCopy() {
        final GitHubSetSelfHostedRunnersInGroupForEnterprisePayload fixture =
                ActionsCatalogFixtures.setSelfHostedRunnersInGroupForEnterprisePayload();

        assertThat(GitHubSetSelfHostedRunnersInGroupForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setSelfHostedRunnersInGroupForOrgPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetSelfHostedRunnersInGroupForOrgPayload fixture =
                ActionsCatalogFixtures.setSelfHostedRunnersInGroupForOrgPayload();

        assertThat(GitHubSetSelfHostedRunnersInGroupForOrgPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setSelfHostedRunnersPermissionsEnterprisePayload_shouldEqualItsBuilderCopy() {
        final GitHubSetSelfHostedRunnersPermissionsEnterprisePayload fixture =
                ActionsCatalogFixtures.setSelfHostedRunnersPermissionsEnterprisePayload();

        assertThat(GitHubSetSelfHostedRunnersPermissionsEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setSelfHostedRunnersPermissionsOrganizationPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetSelfHostedRunnersPermissionsOrganizationPayload fixture =
                ActionsCatalogFixtures.setSelfHostedRunnersPermissionsOrganizationPayload();

        assertThat(GitHubSetSelfHostedRunnersPermissionsOrganizationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseActionsPolicyPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterpriseActionsPolicyPayload fixture =
                ActionsCatalogFixtures.updateEnterpriseActionsPolicyPayload();

        assertThat(GitHubUpdateEnterpriseActionsPolicyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnvironmentVariablePayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnvironmentVariablePayload fixture =
                ActionsCatalogFixtures.updateEnvironmentVariablePayload();

        assertThat(GitHubUpdateEnvironmentVariablePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateHostedRunnerForEnterprisePayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateHostedRunnerForEnterprisePayload fixture =
                ActionsCatalogFixtures.updateHostedRunnerForEnterprisePayload();

        assertThat(GitHubUpdateHostedRunnerForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateHostedRunnerForOrgPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateHostedRunnerForOrgPayload fixture = ActionsCatalogFixtures.updateHostedRunnerForOrgPayload();

        assertThat(GitHubUpdateHostedRunnerForOrgPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateOidcCustomSubTemplateForOrgPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateOidcCustomSubTemplateForOrgPayload fixture =
                ActionsCatalogFixtures.updateOidcCustomSubTemplateForOrgPayload();

        assertThat(GitHubUpdateOidcCustomSubTemplateForOrgPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateOrgActionsPolicyPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateOrgActionsPolicyPayload fixture = ActionsCatalogFixtures.updateOrgActionsPolicyPayload();

        assertThat(GitHubUpdateOrgActionsPolicyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateOrgVariablePayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateOrgVariablePayload fixture = ActionsCatalogFixtures.updateOrgVariablePayload();

        assertThat(GitHubUpdateOrgVariablePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateRepoActionsPolicyPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateRepoActionsPolicyPayload fixture = ActionsCatalogFixtures.updateRepoActionsPolicyPayload();

        assertThat(GitHubUpdateRepoActionsPolicyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateRepoVariablePayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateRepoVariablePayload fixture = ActionsCatalogFixtures.updateRepoVariablePayload();

        assertThat(GitHubUpdateRepoVariablePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateSelfHostedRunnerGroupForEnterprisePayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateSelfHostedRunnerGroupForEnterprisePayload fixture =
                ActionsCatalogFixtures.updateSelfHostedRunnerGroupForEnterprisePayload();

        assertThat(GitHubUpdateSelfHostedRunnerGroupForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateSelfHostedRunnerGroupForOrgPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateSelfHostedRunnerGroupForOrgPayload fixture =
                ActionsCatalogFixtures.updateSelfHostedRunnerGroupForOrgPayload();

        assertThat(GitHubUpdateSelfHostedRunnerGroupForOrgPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void workflow_shouldEqualItsBuilderCopy() {
        final GitHubWorkflow fixture = ActionsCatalogFixtures.workflow();

        assertThat(GitHubWorkflowBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void workflowDispatchResponse_shouldEqualItsBuilderCopy() {
        final GitHubWorkflowDispatchResponse fixture = ActionsCatalogFixtures.workflowDispatchResponse();

        assertThat(GitHubWorkflowDispatchResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void workflowRun_shouldEqualItsBuilderCopy() {
        final GitHubWorkflowRun fixture = ActionsCatalogFixtures.workflowRun();

        assertThat(GitHubWorkflowRunBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void workflowRunUsage_shouldEqualItsBuilderCopy() {
        final GitHubWorkflowRunUsage fixture = ActionsCatalogFixtures.workflowRunUsage();

        assertThat(GitHubWorkflowRunUsageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void workflowRunUsageBillable_shouldEqualItsBuilderCopy() {
        final GitHubWorkflowRunUsageBillable fixture = ActionsCatalogFixtures.workflowRunUsageBillable();

        assertThat(GitHubWorkflowRunUsageBillableBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void workflowRunUsageBillableOs_shouldEqualItsBuilderCopy() {
        final GitHubWorkflowRunUsageBillableOs fixture = ActionsCatalogFixtures.workflowRunUsageBillableOs();

        assertThat(GitHubWorkflowRunUsageBillableOsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void workflowRunUsageJobRun_shouldEqualItsBuilderCopy() {
        final GitHubWorkflowRunUsageJobRun fixture = ActionsCatalogFixtures.workflowRunUsageJobRun();

        assertThat(GitHubWorkflowRunUsageJobRunBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void workflowRuns_shouldEqualItsBuilderCopy() {
        final GitHubWorkflowRuns fixture = ActionsCatalogFixtures.workflowRuns();

        assertThat(GitHubWorkflowRunsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void workflowUsage_shouldEqualItsBuilderCopy() {
        final GitHubWorkflowUsage fixture = ActionsCatalogFixtures.workflowUsage();

        assertThat(GitHubWorkflowUsageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void workflowUsageBillable_shouldEqualItsBuilderCopy() {
        final GitHubWorkflowUsageBillable fixture = ActionsCatalogFixtures.workflowUsageBillable();

        assertThat(GitHubWorkflowUsageBillableBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void workflowUsageBillableOs_shouldEqualItsBuilderCopy() {
        final GitHubWorkflowUsageBillableOs fixture = ActionsCatalogFixtures.workflowUsageBillableOs();

        assertThat(GitHubWorkflowUsageBillableOsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void workflows_shouldEqualItsBuilderCopy() {
        final GitHubWorkflows fixture = ActionsCatalogFixtures.workflows();

        assertThat(GitHubWorkflowsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
