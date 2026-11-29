package io.github.piotr_janczukowicz.github.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DeploymentsCatalogFixturesTest {

    @Test
    void createDeploymentBranchPolicyPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateDeploymentBranchPolicyPayload fixture =
                DeploymentsCatalogFixtures.createDeploymentBranchPolicyPayload();

        assertThat(GitHubCreateDeploymentBranchPolicyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createDeploymentPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateDeploymentPayload fixture = DeploymentsCatalogFixtures.createDeploymentPayload();

        assertThat(GitHubCreateDeploymentPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createDeploymentProtectionRulePayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateDeploymentProtectionRulePayload fixture =
                DeploymentsCatalogFixtures.createDeploymentProtectionRulePayload();

        assertThat(GitHubCreateDeploymentProtectionRulePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createDeploymentStatusPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateDeploymentStatusPayload fixture = DeploymentsCatalogFixtures.createDeploymentStatusPayload();

        assertThat(GitHubCreateDeploymentStatusPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrUpdateEnvironmentPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrUpdateEnvironmentPayload fixture =
                DeploymentsCatalogFixtures.createOrUpdateEnvironmentPayload();

        assertThat(GitHubCreateOrUpdateEnvironmentPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrUpdateEnvironmentReviewerPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrUpdateEnvironmentReviewerPayload fixture =
                DeploymentsCatalogFixtures.createOrUpdateEnvironmentReviewerPayload();

        assertThat(GitHubCreateOrUpdateEnvironmentReviewerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void customDeploymentRuleApp_shouldEqualItsBuilderCopy() {
        final GitHubCustomDeploymentRuleApp fixture = DeploymentsCatalogFixtures.customDeploymentRuleApp();

        assertThat(GitHubCustomDeploymentRuleAppBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void customDeploymentRuleIntegrationsPage_shouldEqualItsBuilderCopy() {
        final GitHubCustomDeploymentRuleIntegrationsPage fixture =
                DeploymentsCatalogFixtures.customDeploymentRuleIntegrationsPage();

        assertThat(GitHubCustomDeploymentRuleIntegrationsPageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void deploymentBranchPoliciesPage_shouldEqualItsBuilderCopy() {
        final GitHubDeploymentBranchPoliciesPage fixture = DeploymentsCatalogFixtures.deploymentBranchPoliciesPage();

        assertThat(GitHubDeploymentBranchPoliciesPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void deploymentBranchPolicy_shouldEqualItsBuilderCopy() {
        final GitHubDeploymentBranchPolicy fixture = DeploymentsCatalogFixtures.deploymentBranchPolicy();

        assertThat(GitHubDeploymentBranchPolicyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deploymentBranchPolicySettings_shouldEqualItsBuilderCopy() {
        final GitHubDeploymentBranchPolicySettings fixture =
                DeploymentsCatalogFixtures.deploymentBranchPolicySettings();

        assertThat(GitHubDeploymentBranchPolicySettingsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void deploymentMergedBranch_shouldEqualItsBuilderCopy() {
        final GitHubDeploymentMergedBranch fixture = DeploymentsCatalogFixtures.deploymentMergedBranch();

        assertThat(GitHubDeploymentMergedBranchBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deploymentProtectionRule_shouldEqualItsBuilderCopy() {
        final GitHubDeploymentProtectionRule fixture = DeploymentsCatalogFixtures.deploymentProtectionRule();

        assertThat(GitHubDeploymentProtectionRuleBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void deploymentProtectionRulesPage_shouldEqualItsBuilderCopy() {
        final GitHubDeploymentProtectionRulesPage fixture = DeploymentsCatalogFixtures.deploymentProtectionRulesPage();

        assertThat(GitHubDeploymentProtectionRulesPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void deploymentStatus_shouldEqualItsBuilderCopy() {
        final GitHubDeploymentStatus fixture = DeploymentsCatalogFixtures.deploymentStatus();

        assertThat(GitHubDeploymentStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void environment_shouldEqualItsBuilderCopy() {
        final GitHubEnvironment fixture = DeploymentsCatalogFixtures.environment();

        assertThat(GitHubEnvironmentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void environmentProtectionRule_shouldEqualItsBuilderCopy() {
        final GitHubEnvironmentProtectionRule fixture = DeploymentsCatalogFixtures.environmentProtectionRule();

        assertThat(GitHubEnvironmentProtectionRuleBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void environmentReviewerEntry_shouldEqualItsBuilderCopy() {
        final GitHubEnvironmentReviewerEntry fixture = DeploymentsCatalogFixtures.environmentReviewerEntry();

        assertThat(GitHubEnvironmentReviewerEntryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void environmentsPage_shouldEqualItsBuilderCopy() {
        final GitHubEnvironmentsPage fixture = DeploymentsCatalogFixtures.environmentsPage();

        assertThat(GitHubEnvironmentsPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listDeploymentsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListDeploymentsFilter fixture = DeploymentsCatalogFixtures.listDeploymentsFilter();

        assertThat(GitHubListDeploymentsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateDeploymentBranchPolicyPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateDeploymentBranchPolicyPayload fixture =
                DeploymentsCatalogFixtures.updateDeploymentBranchPolicyPayload();

        assertThat(GitHubUpdateDeploymentBranchPolicyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
