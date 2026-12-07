package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ActionsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenActionsArtifactAndLogRetentionIsCopied() {
        final GitHubActionsArtifactAndLogRetention fixture = ActionsCatalogFixtures.actionsArtifactAndLogRetention();

        assertThat(GitHubActionsArtifactAndLogRetentionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsArtifactAndLogRetentionResponseIsCopied() {
        final GitHubActionsArtifactAndLogRetentionResponse fixture =
                ActionsCatalogFixtures.actionsArtifactAndLogRetentionResponse();

        assertThat(GitHubActionsArtifactAndLogRetentionResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsCacheIsCopied() {
        final GitHubActionsCache fixture = ActionsCatalogFixtures.actionsCache();

        assertThat(GitHubActionsCacheBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsCacheListIsCopied() {
        final GitHubActionsCacheList fixture = ActionsCatalogFixtures.actionsCacheList();

        assertThat(GitHubActionsCacheListBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsCacheRetentionLimitForEnterpriseIsCopied() {
        final GitHubActionsCacheRetentionLimitForEnterprise fixture =
                ActionsCatalogFixtures.actionsCacheRetentionLimitForEnterprise();

        assertThat(GitHubActionsCacheRetentionLimitForEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsCacheRetentionLimitForOrganizationIsCopied() {
        final GitHubActionsCacheRetentionLimitForOrganization fixture =
                ActionsCatalogFixtures.actionsCacheRetentionLimitForOrganization();

        assertThat(GitHubActionsCacheRetentionLimitForOrganizationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsCacheRetentionLimitForRepositoryIsCopied() {
        final GitHubActionsCacheRetentionLimitForRepository fixture =
                ActionsCatalogFixtures.actionsCacheRetentionLimitForRepository();

        assertThat(GitHubActionsCacheRetentionLimitForRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsCacheStorageLimitForEnterpriseIsCopied() {
        final GitHubActionsCacheStorageLimitForEnterprise fixture =
                ActionsCatalogFixtures.actionsCacheStorageLimitForEnterprise();

        assertThat(GitHubActionsCacheStorageLimitForEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsCacheStorageLimitForOrganizationIsCopied() {
        final GitHubActionsCacheStorageLimitForOrganization fixture =
                ActionsCatalogFixtures.actionsCacheStorageLimitForOrganization();

        assertThat(GitHubActionsCacheStorageLimitForOrganizationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsCacheStorageLimitForRepositoryIsCopied() {
        final GitHubActionsCacheStorageLimitForRepository fixture =
                ActionsCatalogFixtures.actionsCacheStorageLimitForRepository();

        assertThat(GitHubActionsCacheStorageLimitForRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsCacheUsageByRepositoryIsCopied() {
        final GitHubActionsCacheUsageByRepository fixture = ActionsCatalogFixtures.actionsCacheUsageByRepository();

        assertThat(GitHubActionsCacheUsageByRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsCacheUsageOrgEnterpriseIsCopied() {
        final GitHubActionsCacheUsageOrgEnterprise fixture = ActionsCatalogFixtures.actionsCacheUsageOrgEnterprise();

        assertThat(GitHubActionsCacheUsageOrgEnterpriseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsCacheUsagePolicyEnterpriseIsCopied() {
        final GitHubActionsCacheUsagePolicyEnterprise fixture =
                ActionsCatalogFixtures.actionsCacheUsagePolicyEnterprise();

        assertThat(GitHubActionsCacheUsagePolicyEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsCacheUsagePolicyForRepositoryIsCopied() {
        final GitHubActionsCacheUsagePolicyForRepository fixture =
                ActionsCatalogFixtures.actionsCacheUsagePolicyForRepository();

        assertThat(GitHubActionsCacheUsagePolicyForRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsCacheUsagesIsCopied() {
        final GitHubActionsCacheUsages fixture = ActionsCatalogFixtures.actionsCacheUsages();

        assertThat(GitHubActionsCacheUsagesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsCustomImageVersionsIsCopied() {
        final GitHubActionsCustomImageVersions fixture = ActionsCatalogFixtures.actionsCustomImageVersions();

        assertThat(GitHubActionsCustomImageVersionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsCustomImageVersionsForEnterpriseIsCopied() {
        final GitHubActionsCustomImageVersionsForEnterprise fixture =
                ActionsCatalogFixtures.actionsCustomImageVersionsForEnterprise();

        assertThat(GitHubActionsCustomImageVersionsForEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsCustomImagesIsCopied() {
        final GitHubActionsCustomImages fixture = ActionsCatalogFixtures.actionsCustomImages();

        assertThat(GitHubActionsCustomImagesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsCustomImagesForEnterpriseIsCopied() {
        final GitHubActionsCustomImagesForEnterprise fixture =
                ActionsCatalogFixtures.actionsCustomImagesForEnterprise();

        assertThat(GitHubActionsCustomImagesForEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsEnterprisePermissionsIsCopied() {
        final GitHubActionsEnterprisePermissions fixture = ActionsCatalogFixtures.actionsEnterprisePermissions();

        assertThat(GitHubActionsEnterprisePermissionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsForkPrContributorApprovalIsCopied() {
        final GitHubActionsForkPrContributorApproval fixture =
                ActionsCatalogFixtures.actionsForkPrContributorApproval();

        assertThat(GitHubActionsForkPrContributorApprovalBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsForkPrWorkflowsPrivateReposIsCopied() {
        final GitHubActionsForkPrWorkflowsPrivateRepos fixture =
                ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateRepos();

        assertThat(GitHubActionsForkPrWorkflowsPrivateReposBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsForkPrWorkflowsPrivateReposRequestIsCopied() {
        final GitHubActionsForkPrWorkflowsPrivateReposRequest fixture =
                ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateReposRequest();

        assertThat(GitHubActionsForkPrWorkflowsPrivateReposRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsGetDefaultWorkflowPermissionsIsCopied() {
        final GitHubActionsGetDefaultWorkflowPermissions fixture =
                ActionsCatalogFixtures.actionsGetDefaultWorkflowPermissions();

        assertThat(GitHubActionsGetDefaultWorkflowPermissionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsGitHubOwnedImagesForEnterpriseIsCopied() {
        final GitHubActionsGitHubOwnedImagesForEnterprise fixture =
                ActionsCatalogFixtures.actionsGitHubOwnedImagesForEnterprise();

        assertThat(GitHubActionsGitHubOwnedImagesForEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsHostedRunnerIsCopied() {
        final GitHubActionsHostedRunner fixture = ActionsCatalogFixtures.actionsHostedRunner();

        assertThat(GitHubActionsHostedRunnerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsHostedRunnerCuratedImageIsCopied() {
        final GitHubActionsHostedRunnerCuratedImage fixture = ActionsCatalogFixtures.actionsHostedRunnerCuratedImage();

        assertThat(GitHubActionsHostedRunnerCuratedImageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsHostedRunnerCustomImageIsCopied() {
        final GitHubActionsHostedRunnerCustomImage fixture = ActionsCatalogFixtures.actionsHostedRunnerCustomImage();

        assertThat(GitHubActionsHostedRunnerCustomImageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsHostedRunnerCustomImageVersionIsCopied() {
        final GitHubActionsHostedRunnerCustomImageVersion fixture =
                ActionsCatalogFixtures.actionsHostedRunnerCustomImageVersion();

        assertThat(GitHubActionsHostedRunnerCustomImageVersionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsHostedRunnerImagesIsCopied() {
        final GitHubActionsHostedRunnerImages fixture = ActionsCatalogFixtures.actionsHostedRunnerImages();

        assertThat(GitHubActionsHostedRunnerImagesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsHostedRunnerLimitsIsCopied() {
        final GitHubActionsHostedRunnerLimits fixture = ActionsCatalogFixtures.actionsHostedRunnerLimits();

        assertThat(GitHubActionsHostedRunnerLimitsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsHostedRunnerLimitsPublicIpsIsCopied() {
        final GitHubActionsHostedRunnerLimitsPublicIps fixture =
                ActionsCatalogFixtures.actionsHostedRunnerLimitsPublicIps();

        assertThat(GitHubActionsHostedRunnerLimitsPublicIpsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsHostedRunnerMachineSpecIsCopied() {
        final GitHubActionsHostedRunnerMachineSpec fixture = ActionsCatalogFixtures.actionsHostedRunnerMachineSpec();

        assertThat(GitHubActionsHostedRunnerMachineSpecBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsHostedRunnerMachineSpecsIsCopied() {
        final GitHubActionsHostedRunnerMachineSpecs fixture = ActionsCatalogFixtures.actionsHostedRunnerMachineSpecs();

        assertThat(GitHubActionsHostedRunnerMachineSpecsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsHostedRunnerMachineSpecsForEnterpriseIsCopied() {
        final GitHubActionsHostedRunnerMachineSpecsForEnterprise fixture =
                ActionsCatalogFixtures.actionsHostedRunnerMachineSpecsForEnterprise();

        assertThat(GitHubActionsHostedRunnerMachineSpecsForEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsHostedRunnerPlatformsIsCopied() {
        final GitHubActionsHostedRunnerPlatforms fixture = ActionsCatalogFixtures.actionsHostedRunnerPlatforms();

        assertThat(GitHubActionsHostedRunnerPlatformsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsHostedRunnerPlatformsForEnterpriseIsCopied() {
        final GitHubActionsHostedRunnerPlatformsForEnterprise fixture =
                ActionsCatalogFixtures.actionsHostedRunnerPlatformsForEnterprise();

        assertThat(GitHubActionsHostedRunnerPlatformsForEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsHostedRunnerPoolImageIsCopied() {
        final GitHubActionsHostedRunnerPoolImage fixture = ActionsCatalogFixtures.actionsHostedRunnerPoolImage();

        assertThat(GitHubActionsHostedRunnerPoolImageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsHostedRunnersIsCopied() {
        final GitHubActionsHostedRunners fixture = ActionsCatalogFixtures.actionsHostedRunners();

        assertThat(GitHubActionsHostedRunnersBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsHostedRunnersForEnterpriseIsCopied() {
        final GitHubActionsHostedRunnersForEnterprise fixture =
                ActionsCatalogFixtures.actionsHostedRunnersForEnterprise();

        assertThat(GitHubActionsHostedRunnersForEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsOidcCustomIssuerPolicyForEnterpriseIsCopied() {
        final GitHubActionsOidcCustomIssuerPolicyForEnterprise fixture =
                ActionsCatalogFixtures.actionsOidcCustomIssuerPolicyForEnterprise();

        assertThat(GitHubActionsOidcCustomIssuerPolicyForEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsOrganizationPermissionsIsCopied() {
        final GitHubActionsOrganizationPermissions fixture = ActionsCatalogFixtures.actionsOrganizationPermissions();

        assertThat(GitHubActionsOrganizationPermissionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsPartnerImagesForEnterpriseIsCopied() {
        final GitHubActionsPartnerImagesForEnterprise fixture =
                ActionsCatalogFixtures.actionsPartnerImagesForEnterprise();

        assertThat(GitHubActionsPartnerImagesForEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsPoliciesIsCopied() {
        final GitHubActionsPolicies fixture = ActionsCatalogFixtures.actionsPolicies();

        assertThat(GitHubActionsPoliciesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsPoliciesForEnterpriseIsCopied() {
        final GitHubActionsPoliciesForEnterprise fixture = ActionsCatalogFixtures.actionsPoliciesForEnterprise();

        assertThat(GitHubActionsPoliciesForEnterpriseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsPolicyIsCopied() {
        final GitHubActionsPolicy fixture = ActionsCatalogFixtures.actionsPolicy();

        assertThat(GitHubActionsPolicyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsPolicyConditionsIsCopied() {
        final GitHubActionsPolicyConditions fixture = ActionsCatalogFixtures.actionsPolicyConditions();

        assertThat(GitHubActionsPolicyConditionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsPolicyEnterpriseConditionsIsCopied() {
        final GitHubActionsPolicyEnterpriseConditions fixture =
                ActionsCatalogFixtures.actionsPolicyEnterpriseConditions();

        assertThat(GitHubActionsPolicyEnterpriseConditionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsPolicyLinkIsCopied() {
        final GitHubActionsPolicyLink fixture = ActionsCatalogFixtures.actionsPolicyLink();

        assertThat(GitHubActionsPolicyLinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsPolicyLinksIsCopied() {
        final GitHubActionsPolicyLinks fixture = ActionsCatalogFixtures.actionsPolicyLinks();

        assertThat(GitHubActionsPolicyLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsPolicyOrgConditionsIsCopied() {
        final GitHubActionsPolicyOrgConditions fixture = ActionsCatalogFixtures.actionsPolicyOrgConditions();

        assertThat(GitHubActionsPolicyOrgConditionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsPolicyRepoConditionsIsCopied() {
        final GitHubActionsPolicyRepoConditions fixture = ActionsCatalogFixtures.actionsPolicyRepoConditions();

        assertThat(GitHubActionsPolicyRepoConditionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsPolicyWorkflowPathConditionIsCopied() {
        final GitHubActionsPolicyWorkflowPathCondition fixture =
                ActionsCatalogFixtures.actionsPolicyWorkflowPathCondition();

        assertThat(GitHubActionsPolicyWorkflowPathConditionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsPolicyWorkflowPathConditionWorkflowPathIsCopied() {
        final GitHubActionsPolicyWorkflowPathConditionWorkflowPath fixture =
                ActionsCatalogFixtures.actionsPolicyWorkflowPathConditionWorkflowPath();

        assertThat(GitHubActionsPolicyWorkflowPathConditionWorkflowPathBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsRepositoryPermissionsIsCopied() {
        final GitHubActionsRepositoryPermissions fixture = ActionsCatalogFixtures.actionsRepositoryPermissions();

        assertThat(GitHubActionsRepositoryPermissionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsRuleParamsActorIsCopied() {
        final GitHubActionsRuleParamsActor fixture = ActionsCatalogFixtures.actionsRuleParamsActor();

        assertThat(GitHubActionsRuleParamsActorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsRuleRequireLockfileIsCopied() {
        final GitHubActionsRuleRequireLockfile fixture = ActionsCatalogFixtures.actionsRuleRequireLockfile();

        assertThat(GitHubActionsRuleRequireLockfileBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsRuleRestrictActionEventsIsCopied() {
        final GitHubActionsRuleRestrictActionEvents fixture = ActionsCatalogFixtures.actionsRuleRestrictActionEvents();

        assertThat(GitHubActionsRuleRestrictActionEventsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsRuleRestrictActionEventsParametersIsCopied() {
        final GitHubActionsRuleRestrictActionEventsParameters fixture =
                ActionsCatalogFixtures.actionsRuleRestrictActionEventsParameters();

        assertThat(GitHubActionsRuleRestrictActionEventsParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsRuleRestrictActionsActorsIsCopied() {
        final GitHubActionsRuleRestrictActionsActors fixture =
                ActionsCatalogFixtures.actionsRuleRestrictActionsActors();

        assertThat(GitHubActionsRuleRestrictActionsActorsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsRuleRestrictActionsActorsParametersIsCopied() {
        final GitHubActionsRuleRestrictActionsActorsParameters fixture =
                ActionsCatalogFixtures.actionsRuleRestrictActionsActorsParameters();

        assertThat(GitHubActionsRuleRestrictActionsActorsParametersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsSecretsIsCopied() {
        final GitHubActionsSecrets fixture = ActionsCatalogFixtures.actionsSecrets();

        assertThat(GitHubActionsSecretsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsSetDefaultWorkflowPermissionsIsCopied() {
        final GitHubActionsSetDefaultWorkflowPermissions fixture =
                ActionsCatalogFixtures.actionsSetDefaultWorkflowPermissions();

        assertThat(GitHubActionsSetDefaultWorkflowPermissionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsVariablesIsCopied() {
        final GitHubActionsVariables fixture = ActionsCatalogFixtures.actionsVariables();

        assertThat(GitHubActionsVariablesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActionsWorkflowAccessToRepositoryIsCopied() {
        final GitHubActionsWorkflowAccessToRepository fixture =
                ActionsCatalogFixtures.actionsWorkflowAccessToRepository();

        assertThat(GitHubActionsWorkflowAccessToRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddCustomLabelsToSelfHostedRunnerForEnterprisePayloadIsCopied() {
        final GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayload fixture =
                ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForEnterprisePayload();

        assertThat(GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddCustomLabelsToSelfHostedRunnerForOrgPayloadIsCopied() {
        final GitHubAddCustomLabelsToSelfHostedRunnerForOrgPayload fixture =
                ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForOrgPayload();

        assertThat(GitHubAddCustomLabelsToSelfHostedRunnerForOrgPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddCustomLabelsToSelfHostedRunnerForRepoPayloadIsCopied() {
        final GitHubAddCustomLabelsToSelfHostedRunnerForRepoPayload fixture =
                ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForRepoPayload();

        assertThat(GitHubAddCustomLabelsToSelfHostedRunnerForRepoPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactIsCopied() {
        final GitHubArtifact fixture = ActionsCatalogFixtures.artifact();

        assertThat(GitHubArtifactBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactWorkflowRunIsCopied() {
        final GitHubArtifactWorkflowRun fixture = ActionsCatalogFixtures.artifactWorkflowRun();

        assertThat(GitHubArtifactWorkflowRunBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenArtifactsIsCopied() {
        final GitHubArtifacts fixture = ActionsCatalogFixtures.artifacts();

        assertThat(GitHubArtifactsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuthenticationTokenIsCopied() {
        final GitHubAuthenticationToken fixture = ActionsCatalogFixtures.authenticationToken();

        assertThat(GitHubAuthenticationTokenBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenConcurrencyGroupIsCopied() {
        final GitHubConcurrencyGroup fixture = ActionsCatalogFixtures.concurrencyGroup();

        assertThat(GitHubConcurrencyGroupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenConcurrencyGroupListIsCopied() {
        final GitHubConcurrencyGroupList fixture = ActionsCatalogFixtures.concurrencyGroupList();

        assertThat(GitHubConcurrencyGroupListBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenConcurrencyGroupListEntryIsCopied() {
        final GitHubConcurrencyGroupListEntry fixture = ActionsCatalogFixtures.concurrencyGroupListEntry();

        assertThat(GitHubConcurrencyGroupListEntryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenConcurrencyGroupMemberIsCopied() {
        final GitHubConcurrencyGroupMember fixture = ActionsCatalogFixtures.concurrencyGroupMember();

        assertThat(GitHubConcurrencyGroupMemberBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenConcurrencyGroupRunListIsCopied() {
        final GitHubConcurrencyGroupRunList fixture = ActionsCatalogFixtures.concurrencyGroupRunList();

        assertThat(GitHubConcurrencyGroupRunListBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenConcurrencyGroupRunListEntryIsCopied() {
        final GitHubConcurrencyGroupRunListEntry fixture = ActionsCatalogFixtures.concurrencyGroupRunListEntry();

        assertThat(GitHubConcurrencyGroupRunListEntryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenConcurrencyGroupRunMemberIsCopied() {
        final GitHubConcurrencyGroupRunMember fixture = ActionsCatalogFixtures.concurrencyGroupRunMember();

        assertThat(GitHubConcurrencyGroupRunMemberBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateEnterpriseActionsPolicyPayloadIsCopied() {
        final GitHubCreateEnterpriseActionsPolicyPayload fixture =
                ActionsCatalogFixtures.createEnterpriseActionsPolicyPayload();

        assertThat(GitHubCreateEnterpriseActionsPolicyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateEnvironmentVariablePayloadIsCopied() {
        final GitHubCreateEnvironmentVariablePayload fixture =
                ActionsCatalogFixtures.createEnvironmentVariablePayload();

        assertThat(GitHubCreateEnvironmentVariablePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateHostedRunnerEnterpriseImageIsCopied() {
        final GitHubCreateHostedRunnerEnterpriseImage fixture =
                ActionsCatalogFixtures.createHostedRunnerEnterpriseImage();

        assertThat(GitHubCreateHostedRunnerEnterpriseImageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateHostedRunnerForEnterprisePayloadIsCopied() {
        final GitHubCreateHostedRunnerForEnterprisePayload fixture =
                ActionsCatalogFixtures.createHostedRunnerForEnterprisePayload();

        assertThat(GitHubCreateHostedRunnerForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateHostedRunnerForOrgPayloadIsCopied() {
        final GitHubCreateHostedRunnerForOrgPayload fixture = ActionsCatalogFixtures.createHostedRunnerForOrgPayload();

        assertThat(GitHubCreateHostedRunnerForOrgPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateHostedRunnerImageIsCopied() {
        final GitHubCreateHostedRunnerImage fixture = ActionsCatalogFixtures.createHostedRunnerImage();

        assertThat(GitHubCreateHostedRunnerImageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrUpdateEnvironmentSecretPayloadIsCopied() {
        final GitHubCreateOrUpdateEnvironmentSecretPayload fixture =
                ActionsCatalogFixtures.createOrUpdateEnvironmentSecretPayload();

        assertThat(GitHubCreateOrUpdateEnvironmentSecretPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrUpdateOrgSecretPayloadIsCopied() {
        final GitHubCreateOrUpdateOrgSecretPayload fixture = ActionsCatalogFixtures.createOrUpdateOrgSecretPayload();

        assertThat(GitHubCreateOrUpdateOrgSecretPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrUpdateRepoSecretPayloadIsCopied() {
        final GitHubCreateOrUpdateRepoSecretPayload fixture = ActionsCatalogFixtures.createOrUpdateRepoSecretPayload();

        assertThat(GitHubCreateOrUpdateRepoSecretPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrgActionsPolicyPayloadIsCopied() {
        final GitHubCreateOrgActionsPolicyPayload fixture = ActionsCatalogFixtures.createOrgActionsPolicyPayload();

        assertThat(GitHubCreateOrgActionsPolicyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrgVariablePayloadIsCopied() {
        final GitHubCreateOrgVariablePayload fixture = ActionsCatalogFixtures.createOrgVariablePayload();

        assertThat(GitHubCreateOrgVariablePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepoActionsPolicyPayloadIsCopied() {
        final GitHubCreateRepoActionsPolicyPayload fixture = ActionsCatalogFixtures.createRepoActionsPolicyPayload();

        assertThat(GitHubCreateRepoActionsPolicyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepoVariablePayloadIsCopied() {
        final GitHubCreateRepoVariablePayload fixture = ActionsCatalogFixtures.createRepoVariablePayload();

        assertThat(GitHubCreateRepoVariablePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateSelfHostedRunnerGroupForEnterprisePayloadIsCopied() {
        final GitHubCreateSelfHostedRunnerGroupForEnterprisePayload fixture =
                ActionsCatalogFixtures.createSelfHostedRunnerGroupForEnterprisePayload();

        assertThat(GitHubCreateSelfHostedRunnerGroupForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateSelfHostedRunnerGroupForOrgPayloadIsCopied() {
        final GitHubCreateSelfHostedRunnerGroupForOrgPayload fixture =
                ActionsCatalogFixtures.createSelfHostedRunnerGroupForOrgPayload();

        assertThat(GitHubCreateSelfHostedRunnerGroupForOrgPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateWorkflowDispatchPayloadIsCopied() {
        final GitHubCreateWorkflowDispatchPayload fixture = ActionsCatalogFixtures.createWorkflowDispatchPayload();

        assertThat(GitHubCreateWorkflowDispatchPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteActionsCacheByKeyFilterIsCopied() {
        final GitHubDeleteActionsCacheByKeyFilter fixture = ActionsCatalogFixtures.deleteActionsCacheByKeyFilter();

        assertThat(GitHubDeleteActionsCacheByKeyFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnvironmentApprovalsIsCopied() {
        final GitHubEnvironmentApprovals fixture = ActionsCatalogFixtures.environmentApprovals();

        assertThat(GitHubEnvironmentApprovalsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnvironmentApprovalsEnvironmentIsCopied() {
        final GitHubEnvironmentApprovalsEnvironment fixture = ActionsCatalogFixtures.environmentApprovalsEnvironment();

        assertThat(GitHubEnvironmentApprovalsEnvironmentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGenerateRunnerJitconfigForEnterprisePayloadIsCopied() {
        final GitHubGenerateRunnerJitconfigForEnterprisePayload fixture =
                ActionsCatalogFixtures.generateRunnerJitconfigForEnterprisePayload();

        assertThat(GitHubGenerateRunnerJitconfigForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGenerateRunnerJitconfigForOrgPayloadIsCopied() {
        final GitHubGenerateRunnerJitconfigForOrgPayload fixture =
                ActionsCatalogFixtures.generateRunnerJitconfigForOrgPayload();

        assertThat(GitHubGenerateRunnerJitconfigForOrgPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGenerateRunnerJitconfigForRepoPayloadIsCopied() {
        final GitHubGenerateRunnerJitconfigForRepoPayload fixture =
                ActionsCatalogFixtures.generateRunnerJitconfigForRepoPayload();

        assertThat(GitHubGenerateRunnerJitconfigForRepoPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetConcurrencyGroupForRepositoryFilterIsCopied() {
        final GitHubGetConcurrencyGroupForRepositoryFilter fixture =
                ActionsCatalogFixtures.getConcurrencyGroupForRepositoryFilter();

        assertThat(GitHubGetConcurrencyGroupForRepositoryFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetOrgActionsPoliciesFilterIsCopied() {
        final GitHubGetOrgActionsPoliciesFilter fixture = ActionsCatalogFixtures.getOrgActionsPoliciesFilter();

        assertThat(GitHubGetOrgActionsPoliciesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetRepoActionsPoliciesFilterIsCopied() {
        final GitHubGetRepoActionsPoliciesFilter fixture = ActionsCatalogFixtures.getRepoActionsPoliciesFilter();

        assertThat(GitHubGetRepoActionsPoliciesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetWorkflowRunAttemptFilterIsCopied() {
        final GitHubGetWorkflowRunAttemptFilter fixture = ActionsCatalogFixtures.getWorkflowRunAttemptFilter();

        assertThat(GitHubGetWorkflowRunAttemptFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetWorkflowRunFilterIsCopied() {
        final GitHubGetWorkflowRunFilter fixture = ActionsCatalogFixtures.getWorkflowRunFilter();

        assertThat(GitHubGetWorkflowRunFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenJobIsCopied() {
        final GitHubJob fixture = ActionsCatalogFixtures.job();

        assertThat(GitHubJobBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenJobStepIsCopied() {
        final GitHubJobStep fixture = ActionsCatalogFixtures.jobStep();

        assertThat(GitHubJobStepBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenJobsIsCopied() {
        final GitHubJobs fixture = ActionsCatalogFixtures.jobs();

        assertThat(GitHubJobsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListActionsCachesFilterIsCopied() {
        final GitHubListActionsCachesFilter fixture = ActionsCatalogFixtures.listActionsCachesFilter();

        assertThat(GitHubListActionsCachesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListArtifactsForRepoFilterIsCopied() {
        final GitHubListArtifactsForRepoFilter fixture = ActionsCatalogFixtures.listArtifactsForRepoFilter();

        assertThat(GitHubListArtifactsForRepoFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListJobsForWorkflowRunFilterIsCopied() {
        final GitHubListJobsForWorkflowRunFilter fixture = ActionsCatalogFixtures.listJobsForWorkflowRunFilter();

        assertThat(GitHubListJobsForWorkflowRunFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListSelfHostedRunnerGroupsForEnterpriseFilterIsCopied() {
        final GitHubListSelfHostedRunnerGroupsForEnterpriseFilter fixture =
                ActionsCatalogFixtures.listSelfHostedRunnerGroupsForEnterpriseFilter();

        assertThat(GitHubListSelfHostedRunnerGroupsForEnterpriseFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListSelfHostedRunnerGroupsForOrgFilterIsCopied() {
        final GitHubListSelfHostedRunnerGroupsForOrgFilter fixture =
                ActionsCatalogFixtures.listSelfHostedRunnerGroupsForOrgFilter();

        assertThat(GitHubListSelfHostedRunnerGroupsForOrgFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListSelfHostedRunnersForEnterpriseFilterIsCopied() {
        final GitHubListSelfHostedRunnersForEnterpriseFilter fixture =
                ActionsCatalogFixtures.listSelfHostedRunnersForEnterpriseFilter();

        assertThat(GitHubListSelfHostedRunnersForEnterpriseFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListSelfHostedRunnersForOrgFilterIsCopied() {
        final GitHubListSelfHostedRunnersForOrgFilter fixture =
                ActionsCatalogFixtures.listSelfHostedRunnersForOrgFilter();

        assertThat(GitHubListSelfHostedRunnersForOrgFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListSelfHostedRunnersForRepoFilterIsCopied() {
        final GitHubListSelfHostedRunnersForRepoFilter fixture =
                ActionsCatalogFixtures.listSelfHostedRunnersForRepoFilter();

        assertThat(GitHubListSelfHostedRunnersForRepoFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListWorkflowRunArtifactsFilterIsCopied() {
        final GitHubListWorkflowRunArtifactsFilter fixture = ActionsCatalogFixtures.listWorkflowRunArtifactsFilter();

        assertThat(GitHubListWorkflowRunArtifactsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListWorkflowRunsFilterIsCopied() {
        final GitHubListWorkflowRunsFilter fixture = ActionsCatalogFixtures.listWorkflowRunsFilter();

        assertThat(GitHubListWorkflowRunsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListWorkflowRunsForRepoFilterIsCopied() {
        final GitHubListWorkflowRunsForRepoFilter fixture = ActionsCatalogFixtures.listWorkflowRunsForRepoFilter();

        assertThat(GitHubListWorkflowRunsForRepoFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOidcCustomPropertyInclusionIsCopied() {
        final GitHubOidcCustomPropertyInclusion fixture = ActionsCatalogFixtures.oidcCustomPropertyInclusion();

        assertThat(GitHubOidcCustomPropertyInclusionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOidcCustomPropertyInclusionInputIsCopied() {
        final GitHubOidcCustomPropertyInclusionInput fixture =
                ActionsCatalogFixtures.oidcCustomPropertyInclusionInput();

        assertThat(GitHubOidcCustomPropertyInclusionInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOidcCustomSubIsCopied() {
        final GitHubOidcCustomSub fixture = ActionsCatalogFixtures.oidcCustomSub();

        assertThat(GitHubOidcCustomSubBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOidcCustomSubRepoIsCopied() {
        final GitHubOidcCustomSubRepo fixture = ActionsCatalogFixtures.oidcCustomSubRepo();

        assertThat(GitHubOidcCustomSubRepoBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationActionsSecretsIsCopied() {
        final GitHubOrganizationActionsSecrets fixture = ActionsCatalogFixtures.organizationActionsSecrets();

        assertThat(GitHubOrganizationActionsSecretsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationActionsVariablesIsCopied() {
        final GitHubOrganizationActionsVariables fixture = ActionsCatalogFixtures.organizationActionsVariables();

        assertThat(GitHubOrganizationActionsVariablesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPendingDeploymentIsCopied() {
        final GitHubPendingDeployment fixture = ActionsCatalogFixtures.pendingDeployment();

        assertThat(GitHubPendingDeploymentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPendingDeploymentEnvironmentIsCopied() {
        final GitHubPendingDeploymentEnvironment fixture = ActionsCatalogFixtures.pendingDeploymentEnvironment();

        assertThat(GitHubPendingDeploymentEnvironmentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPendingDeploymentReviewerEntryIsCopied() {
        final GitHubPendingDeploymentReviewerEntry fixture = ActionsCatalogFixtures.pendingDeploymentReviewerEntry();

        assertThat(GitHubPendingDeploymentReviewerEntryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPublicIpIsCopied() {
        final GitHubPublicIp fixture = ActionsCatalogFixtures.publicIp();

        assertThat(GitHubPublicIpBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReRunJobForWorkflowRunPayloadIsCopied() {
        final GitHubReRunJobForWorkflowRunPayload fixture = ActionsCatalogFixtures.reRunJobForWorkflowRunPayload();

        assertThat(GitHubReRunJobForWorkflowRunPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReRunWorkflowFailedJobsPayloadIsCopied() {
        final GitHubReRunWorkflowFailedJobsPayload fixture = ActionsCatalogFixtures.reRunWorkflowFailedJobsPayload();

        assertThat(GitHubReRunWorkflowFailedJobsPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReRunWorkflowPayloadIsCopied() {
        final GitHubReRunWorkflowPayload fixture = ActionsCatalogFixtures.reRunWorkflowPayload();

        assertThat(GitHubReRunWorkflowPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReferencedWorkflowIsCopied() {
        final GitHubReferencedWorkflow fixture = ActionsCatalogFixtures.referencedWorkflow();

        assertThat(GitHubReferencedWorkflowBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReviewCustomGatesCommentRequiredIsCopied() {
        final GitHubReviewCustomGatesCommentRequired fixture =
                ActionsCatalogFixtures.reviewCustomGatesCommentRequired();

        assertThat(GitHubReviewCustomGatesCommentRequiredBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReviewCustomGatesForRunPayloadIsCopied() {
        final GitHubReviewCustomGatesForRunPayload fixture = ActionsCatalogFixtures.reviewCustomGatesForRunPayload();

        assertThat(GitHubReviewCustomGatesForRunPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReviewCustomGatesStateRequiredIsCopied() {
        final GitHubReviewCustomGatesStateRequired fixture = ActionsCatalogFixtures.reviewCustomGatesStateRequired();

        assertThat(GitHubReviewCustomGatesStateRequiredBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReviewPendingDeploymentsForRunPayloadIsCopied() {
        final GitHubReviewPendingDeploymentsForRunPayload fixture =
                ActionsCatalogFixtures.reviewPendingDeploymentsForRunPayload();

        assertThat(GitHubReviewPendingDeploymentsForRunPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerIsCopied() {
        final GitHubRunner fixture = ActionsCatalogFixtures.runner();

        assertThat(GitHubRunnerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerApplicationIsCopied() {
        final GitHubRunnerApplication fixture = ActionsCatalogFixtures.runnerApplication();

        assertThat(GitHubRunnerApplicationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerGroupHostedRunnersIsCopied() {
        final GitHubRunnerGroupHostedRunners fixture = ActionsCatalogFixtures.runnerGroupHostedRunners();

        assertThat(GitHubRunnerGroupHostedRunnersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerGroupOrganizationsForEnterpriseIsCopied() {
        final GitHubRunnerGroupOrganizationsForEnterprise fixture =
                ActionsCatalogFixtures.runnerGroupOrganizationsForEnterprise();

        assertThat(GitHubRunnerGroupOrganizationsForEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerGroupRepositoriesIsCopied() {
        final GitHubRunnerGroupRepositories fixture = ActionsCatalogFixtures.runnerGroupRepositories();

        assertThat(GitHubRunnerGroupRepositoriesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerGroupRunnersIsCopied() {
        final GitHubRunnerGroupRunners fixture = ActionsCatalogFixtures.runnerGroupRunners();

        assertThat(GitHubRunnerGroupRunnersBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerGroupRunnersForEnterpriseIsCopied() {
        final GitHubRunnerGroupRunnersForEnterprise fixture = ActionsCatalogFixtures.runnerGroupRunnersForEnterprise();

        assertThat(GitHubRunnerGroupRunnersForEnterpriseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerGroupsIsCopied() {
        final GitHubRunnerGroups fixture = ActionsCatalogFixtures.runnerGroups();

        assertThat(GitHubRunnerGroupsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerGroupsEnterpriseIsCopied() {
        final GitHubRunnerGroupsEnterprise fixture = ActionsCatalogFixtures.runnerGroupsEnterprise();

        assertThat(GitHubRunnerGroupsEnterpriseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerGroupsForEnterpriseIsCopied() {
        final GitHubRunnerGroupsForEnterprise fixture = ActionsCatalogFixtures.runnerGroupsForEnterprise();

        assertThat(GitHubRunnerGroupsForEnterpriseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerGroupsOrgIsCopied() {
        final GitHubRunnerGroupsOrg fixture = ActionsCatalogFixtures.runnerGroupsOrg();

        assertThat(GitHubRunnerGroupsOrgBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerJitConfigIsCopied() {
        final GitHubRunnerJitConfig fixture = ActionsCatalogFixtures.runnerJitConfig();

        assertThat(GitHubRunnerJitConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerJitConfigForEnterpriseIsCopied() {
        final GitHubRunnerJitConfigForEnterprise fixture = ActionsCatalogFixtures.runnerJitConfigForEnterprise();

        assertThat(GitHubRunnerJitConfigForEnterpriseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerLabelIsCopied() {
        final GitHubRunnerLabel fixture = ActionsCatalogFixtures.runnerLabel();

        assertThat(GitHubRunnerLabelBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerLabelsIsCopied() {
        final GitHubRunnerLabels fixture = ActionsCatalogFixtures.runnerLabels();

        assertThat(GitHubRunnerLabelsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerLabelsForEnterpriseIsCopied() {
        final GitHubRunnerLabelsForEnterprise fixture = ActionsCatalogFixtures.runnerLabelsForEnterprise();

        assertThat(GitHubRunnerLabelsForEnterpriseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerVersionDeprecationIsCopied() {
        final GitHubRunnerVersionDeprecation fixture = ActionsCatalogFixtures.runnerVersionDeprecation();

        assertThat(GitHubRunnerVersionDeprecationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerVersionDeprecationForEnterpriseIsCopied() {
        final GitHubRunnerVersionDeprecationForEnterprise fixture =
                ActionsCatalogFixtures.runnerVersionDeprecationForEnterprise();

        assertThat(GitHubRunnerVersionDeprecationForEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnersIsCopied() {
        final GitHubRunners fixture = ActionsCatalogFixtures.runners();

        assertThat(GitHubRunnersBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnersForEnterpriseIsCopied() {
        final GitHubRunnersForEnterprise fixture = ActionsCatalogFixtures.runnersForEnterprise();

        assertThat(GitHubRunnersForEnterpriseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSelectedActionsIsCopied() {
        final GitHubSelectedActions fixture = ActionsCatalogFixtures.selectedActions();

        assertThat(GitHubSelectedActionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSelectedOrganizationsEnabledActionsIsCopied() {
        final GitHubSelectedOrganizationsEnabledActions fixture =
                ActionsCatalogFixtures.selectedOrganizationsEnabledActions();

        assertThat(GitHubSelectedOrganizationsEnabledActionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSelectedRepositoriesIsCopied() {
        final GitHubSelectedRepositories fixture = ActionsCatalogFixtures.selectedRepositories();

        assertThat(GitHubSelectedRepositoriesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSelectedRepositoriesEnabledActionsIsCopied() {
        final GitHubSelectedRepositoriesEnabledActions fixture =
                ActionsCatalogFixtures.selectedRepositoriesEnabledActions();

        assertThat(GitHubSelectedRepositoriesEnabledActionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSelectedRepositoriesSelfHostedRunnersIsCopied() {
        final GitHubSelectedRepositoriesSelfHostedRunners fixture =
                ActionsCatalogFixtures.selectedRepositoriesSelfHostedRunners();

        assertThat(GitHubSelectedRepositoriesSelfHostedRunnersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSelfHostedRunnersPermissionsForEnterpriseIsCopied() {
        final GitHubSelfHostedRunnersPermissionsForEnterprise fixture =
                ActionsCatalogFixtures.selfHostedRunnersPermissionsForEnterprise();

        assertThat(GitHubSelfHostedRunnersPermissionsForEnterpriseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSelfHostedRunnersSettingsIsCopied() {
        final GitHubSelfHostedRunnersSettings fixture = ActionsCatalogFixtures.selfHostedRunnersSettings();

        assertThat(GitHubSelfHostedRunnersSettingsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetCustomLabelsForSelfHostedRunnerForEnterprisePayloadIsCopied() {
        final GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayload fixture =
                ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForEnterprisePayload();

        assertThat(GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetCustomLabelsForSelfHostedRunnerForOrgPayloadIsCopied() {
        final GitHubSetCustomLabelsForSelfHostedRunnerForOrgPayload fixture =
                ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForOrgPayload();

        assertThat(GitHubSetCustomLabelsForSelfHostedRunnerForOrgPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetCustomLabelsForSelfHostedRunnerForRepoPayloadIsCopied() {
        final GitHubSetCustomLabelsForSelfHostedRunnerForRepoPayload fixture =
                ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForRepoPayload();

        assertThat(GitHubSetCustomLabelsForSelfHostedRunnerForRepoPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetCustomOidcSubClaimForRepoPayloadIsCopied() {
        final GitHubSetCustomOidcSubClaimForRepoPayload fixture =
                ActionsCatalogFixtures.setCustomOidcSubClaimForRepoPayload();

        assertThat(GitHubSetCustomOidcSubClaimForRepoPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetGithubActionsPermissionsEnterprisePayloadIsCopied() {
        final GitHubSetGithubActionsPermissionsEnterprisePayload fixture =
                ActionsCatalogFixtures.setGithubActionsPermissionsEnterprisePayload();

        assertThat(GitHubSetGithubActionsPermissionsEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetGithubActionsPermissionsOrganizationPayloadIsCopied() {
        final GitHubSetGithubActionsPermissionsOrganizationPayload fixture =
                ActionsCatalogFixtures.setGithubActionsPermissionsOrganizationPayload();

        assertThat(GitHubSetGithubActionsPermissionsOrganizationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetGithubActionsPermissionsRepositoryPayloadIsCopied() {
        final GitHubSetGithubActionsPermissionsRepositoryPayload fixture =
                ActionsCatalogFixtures.setGithubActionsPermissionsRepositoryPayload();

        assertThat(GitHubSetGithubActionsPermissionsRepositoryPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetOrgAccessToSelfHostedRunnerGroupInEnterprisePayloadIsCopied() {
        final GitHubSetOrgAccessToSelfHostedRunnerGroupInEnterprisePayload fixture =
                ActionsCatalogFixtures.setOrgAccessToSelfHostedRunnerGroupInEnterprisePayload();

        assertThat(GitHubSetOrgAccessToSelfHostedRunnerGroupInEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetRepoAccessToSelfHostedRunnerGroupInOrgPayloadIsCopied() {
        final GitHubSetRepoAccessToSelfHostedRunnerGroupInOrgPayload fixture =
                ActionsCatalogFixtures.setRepoAccessToSelfHostedRunnerGroupInOrgPayload();

        assertThat(GitHubSetRepoAccessToSelfHostedRunnerGroupInOrgPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetSelectedOrganizationsEnabledGithubActionsEnterprisePayloadIsCopied() {
        final GitHubSetSelectedOrganizationsEnabledGithubActionsEnterprisePayload fixture =
                ActionsCatalogFixtures.setSelectedOrganizationsEnabledGithubActionsEnterprisePayload();

        assertThat(GitHubSetSelectedOrganizationsEnabledGithubActionsEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetSelectedReposForOrgSecretPayloadIsCopied() {
        final GitHubSetSelectedReposForOrgSecretPayload fixture =
                ActionsCatalogFixtures.setSelectedReposForOrgSecretPayload();

        assertThat(GitHubSetSelectedReposForOrgSecretPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetSelectedReposForOrgVariablePayloadIsCopied() {
        final GitHubSetSelectedReposForOrgVariablePayload fixture =
                ActionsCatalogFixtures.setSelectedReposForOrgVariablePayload();

        assertThat(GitHubSetSelectedReposForOrgVariablePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetSelectedRepositoriesEnabledGithubActionsOrganizationPayloadIsCopied() {
        final GitHubSetSelectedRepositoriesEnabledGithubActionsOrganizationPayload fixture =
                ActionsCatalogFixtures.setSelectedRepositoriesEnabledGithubActionsOrganizationPayload();

        assertThat(GitHubSetSelectedRepositoriesEnabledGithubActionsOrganizationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetSelectedRepositoriesSelfHostedRunnersOrganizationPayloadIsCopied() {
        final GitHubSetSelectedRepositoriesSelfHostedRunnersOrganizationPayload fixture =
                ActionsCatalogFixtures.setSelectedRepositoriesSelfHostedRunnersOrganizationPayload();

        assertThat(GitHubSetSelectedRepositoriesSelfHostedRunnersOrganizationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetSelfHostedRunnersInGroupForEnterprisePayloadIsCopied() {
        final GitHubSetSelfHostedRunnersInGroupForEnterprisePayload fixture =
                ActionsCatalogFixtures.setSelfHostedRunnersInGroupForEnterprisePayload();

        assertThat(GitHubSetSelfHostedRunnersInGroupForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetSelfHostedRunnersInGroupForOrgPayloadIsCopied() {
        final GitHubSetSelfHostedRunnersInGroupForOrgPayload fixture =
                ActionsCatalogFixtures.setSelfHostedRunnersInGroupForOrgPayload();

        assertThat(GitHubSetSelfHostedRunnersInGroupForOrgPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetSelfHostedRunnersPermissionsEnterprisePayloadIsCopied() {
        final GitHubSetSelfHostedRunnersPermissionsEnterprisePayload fixture =
                ActionsCatalogFixtures.setSelfHostedRunnersPermissionsEnterprisePayload();

        assertThat(GitHubSetSelfHostedRunnersPermissionsEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetSelfHostedRunnersPermissionsOrganizationPayloadIsCopied() {
        final GitHubSetSelfHostedRunnersPermissionsOrganizationPayload fixture =
                ActionsCatalogFixtures.setSelfHostedRunnersPermissionsOrganizationPayload();

        assertThat(GitHubSetSelfHostedRunnersPermissionsOrganizationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseActionsPolicyPayloadIsCopied() {
        final GitHubUpdateEnterpriseActionsPolicyPayload fixture =
                ActionsCatalogFixtures.updateEnterpriseActionsPolicyPayload();

        assertThat(GitHubUpdateEnterpriseActionsPolicyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnvironmentVariablePayloadIsCopied() {
        final GitHubUpdateEnvironmentVariablePayload fixture =
                ActionsCatalogFixtures.updateEnvironmentVariablePayload();

        assertThat(GitHubUpdateEnvironmentVariablePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateHostedRunnerForEnterprisePayloadIsCopied() {
        final GitHubUpdateHostedRunnerForEnterprisePayload fixture =
                ActionsCatalogFixtures.updateHostedRunnerForEnterprisePayload();

        assertThat(GitHubUpdateHostedRunnerForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateHostedRunnerForOrgPayloadIsCopied() {
        final GitHubUpdateHostedRunnerForOrgPayload fixture = ActionsCatalogFixtures.updateHostedRunnerForOrgPayload();

        assertThat(GitHubUpdateHostedRunnerForOrgPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOidcCustomSubTemplateForOrgPayloadIsCopied() {
        final GitHubUpdateOidcCustomSubTemplateForOrgPayload fixture =
                ActionsCatalogFixtures.updateOidcCustomSubTemplateForOrgPayload();

        assertThat(GitHubUpdateOidcCustomSubTemplateForOrgPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOrgActionsPolicyPayloadIsCopied() {
        final GitHubUpdateOrgActionsPolicyPayload fixture = ActionsCatalogFixtures.updateOrgActionsPolicyPayload();

        assertThat(GitHubUpdateOrgActionsPolicyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOrgVariablePayloadIsCopied() {
        final GitHubUpdateOrgVariablePayload fixture = ActionsCatalogFixtures.updateOrgVariablePayload();

        assertThat(GitHubUpdateOrgVariablePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepoActionsPolicyPayloadIsCopied() {
        final GitHubUpdateRepoActionsPolicyPayload fixture = ActionsCatalogFixtures.updateRepoActionsPolicyPayload();

        assertThat(GitHubUpdateRepoActionsPolicyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepoVariablePayloadIsCopied() {
        final GitHubUpdateRepoVariablePayload fixture = ActionsCatalogFixtures.updateRepoVariablePayload();

        assertThat(GitHubUpdateRepoVariablePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateSelfHostedRunnerGroupForEnterprisePayloadIsCopied() {
        final GitHubUpdateSelfHostedRunnerGroupForEnterprisePayload fixture =
                ActionsCatalogFixtures.updateSelfHostedRunnerGroupForEnterprisePayload();

        assertThat(GitHubUpdateSelfHostedRunnerGroupForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateSelfHostedRunnerGroupForOrgPayloadIsCopied() {
        final GitHubUpdateSelfHostedRunnerGroupForOrgPayload fixture =
                ActionsCatalogFixtures.updateSelfHostedRunnerGroupForOrgPayload();

        assertThat(GitHubUpdateSelfHostedRunnerGroupForOrgPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkflowIsCopied() {
        final GitHubWorkflow fixture = ActionsCatalogFixtures.workflow();

        assertThat(GitHubWorkflowBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkflowDispatchResponseIsCopied() {
        final GitHubWorkflowDispatchResponse fixture = ActionsCatalogFixtures.workflowDispatchResponse();

        assertThat(GitHubWorkflowDispatchResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkflowRunIsCopied() {
        final GitHubWorkflowRun fixture = ActionsCatalogFixtures.workflowRun();

        assertThat(GitHubWorkflowRunBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkflowRunUsageIsCopied() {
        final GitHubWorkflowRunUsage fixture = ActionsCatalogFixtures.workflowRunUsage();

        assertThat(GitHubWorkflowRunUsageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkflowRunUsageBillableIsCopied() {
        final GitHubWorkflowRunUsageBillable fixture = ActionsCatalogFixtures.workflowRunUsageBillable();

        assertThat(GitHubWorkflowRunUsageBillableBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkflowRunUsageBillableOsIsCopied() {
        final GitHubWorkflowRunUsageBillableOs fixture = ActionsCatalogFixtures.workflowRunUsageBillableOs();

        assertThat(GitHubWorkflowRunUsageBillableOsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkflowRunUsageJobRunIsCopied() {
        final GitHubWorkflowRunUsageJobRun fixture = ActionsCatalogFixtures.workflowRunUsageJobRun();

        assertThat(GitHubWorkflowRunUsageJobRunBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkflowRunsIsCopied() {
        final GitHubWorkflowRuns fixture = ActionsCatalogFixtures.workflowRuns();

        assertThat(GitHubWorkflowRunsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkflowUsageIsCopied() {
        final GitHubWorkflowUsage fixture = ActionsCatalogFixtures.workflowUsage();

        assertThat(GitHubWorkflowUsageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkflowUsageBillableIsCopied() {
        final GitHubWorkflowUsageBillable fixture = ActionsCatalogFixtures.workflowUsageBillable();

        assertThat(GitHubWorkflowUsageBillableBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkflowUsageBillableOsIsCopied() {
        final GitHubWorkflowUsageBillableOs fixture = ActionsCatalogFixtures.workflowUsageBillableOs();

        assertThat(GitHubWorkflowUsageBillableOsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkflowsIsCopied() {
        final GitHubWorkflows fixture = ActionsCatalogFixtures.workflows();

        assertThat(GitHubWorkflowsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
