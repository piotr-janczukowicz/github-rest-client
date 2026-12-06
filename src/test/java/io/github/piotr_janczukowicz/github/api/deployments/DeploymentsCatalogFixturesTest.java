package io.github.piotr_janczukowicz.github.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DeploymentsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCreateDeploymentBranchPolicyPayloadIsCopied() {
        final GitHubCreateDeploymentBranchPolicyPayload fixture =
                DeploymentsCatalogFixtures.createDeploymentBranchPolicyPayload();

        assertThat(GitHubCreateDeploymentBranchPolicyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateDeploymentPayloadIsCopied() {
        final GitHubCreateDeploymentPayload fixture = DeploymentsCatalogFixtures.createDeploymentPayload();

        assertThat(GitHubCreateDeploymentPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateDeploymentProtectionRulePayloadIsCopied() {
        final GitHubCreateDeploymentProtectionRulePayload fixture =
                DeploymentsCatalogFixtures.createDeploymentProtectionRulePayload();

        assertThat(GitHubCreateDeploymentProtectionRulePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateDeploymentStatusPayloadIsCopied() {
        final GitHubCreateDeploymentStatusPayload fixture = DeploymentsCatalogFixtures.createDeploymentStatusPayload();

        assertThat(GitHubCreateDeploymentStatusPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrUpdateEnvironmentPayloadIsCopied() {
        final GitHubCreateOrUpdateEnvironmentPayload fixture =
                DeploymentsCatalogFixtures.createOrUpdateEnvironmentPayload();

        assertThat(GitHubCreateOrUpdateEnvironmentPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrUpdateEnvironmentReviewerPayloadIsCopied() {
        final GitHubCreateOrUpdateEnvironmentReviewerPayload fixture =
                DeploymentsCatalogFixtures.createOrUpdateEnvironmentReviewerPayload();

        assertThat(GitHubCreateOrUpdateEnvironmentReviewerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCustomDeploymentRuleAppIsCopied() {
        final GitHubCustomDeploymentRuleApp fixture = DeploymentsCatalogFixtures.customDeploymentRuleApp();

        assertThat(GitHubCustomDeploymentRuleAppBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCustomDeploymentRuleIntegrationsPageIsCopied() {
        final GitHubCustomDeploymentRuleIntegrationsPage fixture =
                DeploymentsCatalogFixtures.customDeploymentRuleIntegrationsPage();

        assertThat(GitHubCustomDeploymentRuleIntegrationsPageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentBranchPoliciesPageIsCopied() {
        final GitHubDeploymentBranchPoliciesPage fixture = DeploymentsCatalogFixtures.deploymentBranchPoliciesPage();

        assertThat(GitHubDeploymentBranchPoliciesPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentBranchPolicyIsCopied() {
        final GitHubDeploymentBranchPolicy fixture = DeploymentsCatalogFixtures.deploymentBranchPolicy();

        assertThat(GitHubDeploymentBranchPolicyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentBranchPolicySettingsIsCopied() {
        final GitHubDeploymentBranchPolicySettings fixture =
                DeploymentsCatalogFixtures.deploymentBranchPolicySettings();

        assertThat(GitHubDeploymentBranchPolicySettingsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentMergedBranchIsCopied() {
        final GitHubDeploymentMergedBranch fixture = DeploymentsCatalogFixtures.deploymentMergedBranch();

        assertThat(GitHubDeploymentMergedBranchBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentProtectionRuleIsCopied() {
        final GitHubDeploymentProtectionRule fixture = DeploymentsCatalogFixtures.deploymentProtectionRule();

        assertThat(GitHubDeploymentProtectionRuleBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentProtectionRulesPageIsCopied() {
        final GitHubDeploymentProtectionRulesPage fixture = DeploymentsCatalogFixtures.deploymentProtectionRulesPage();

        assertThat(GitHubDeploymentProtectionRulesPageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentStatusIsCopied() {
        final GitHubDeploymentStatus fixture = DeploymentsCatalogFixtures.deploymentStatus();

        assertThat(GitHubDeploymentStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnvironmentIsCopied() {
        final GitHubEnvironment fixture = DeploymentsCatalogFixtures.environment();

        assertThat(GitHubEnvironmentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnvironmentProtectionRuleIsCopied() {
        final GitHubEnvironmentProtectionRule fixture = DeploymentsCatalogFixtures.environmentProtectionRule();

        assertThat(GitHubEnvironmentProtectionRuleBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnvironmentReviewerEntryIsCopied() {
        final GitHubEnvironmentReviewerEntry fixture = DeploymentsCatalogFixtures.environmentReviewerEntry();

        assertThat(GitHubEnvironmentReviewerEntryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnvironmentsPageIsCopied() {
        final GitHubEnvironmentsPage fixture = DeploymentsCatalogFixtures.environmentsPage();

        assertThat(GitHubEnvironmentsPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListDeploymentsFilterIsCopied() {
        final GitHubListDeploymentsFilter fixture = DeploymentsCatalogFixtures.listDeploymentsFilter();

        assertThat(GitHubListDeploymentsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateDeploymentBranchPolicyPayloadIsCopied() {
        final GitHubUpdateDeploymentBranchPolicyPayload fixture =
                DeploymentsCatalogFixtures.updateDeploymentBranchPolicyPayload();

        assertThat(GitHubUpdateDeploymentBranchPolicyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
