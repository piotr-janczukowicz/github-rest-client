package io.github.piotr_janczukowicz.github.api.deployments;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubDeploymentPayloadValue;
import io.github.piotr_janczukowicz.github.api.common.GitHubDeploymentReviewerType;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class DeploymentsCatalogFixtures {

    private DeploymentsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubCreateDeploymentBranchPolicyPayload createDeploymentBranchPolicyPayload() {
        return GitHubCreateDeploymentBranchPolicyPayloadBuilder.builder()
                .name("release/*")
                .type(GitHubDeploymentBranchPolicyType.BRANCH)
                .build();
    }

    public static GitHubCreateDeploymentPayload createDeploymentPayload() {
        return GitHubCreateDeploymentPayloadBuilder.builder()
                .ref("ref")
                .task("task")
                .autoMerge(true)
                .requiredContexts(List.of("required_context"))
                .payload(GitHubDeploymentPayloadValue.of(Map.of("key", "value")))
                .environment("environment")
                .description(OptionalNull.of("description"))
                .transientEnvironment(true)
                .productionEnvironment(true)
                .build();
    }

    public static GitHubCreateDeploymentProtectionRulePayload createDeploymentProtectionRulePayload() {
        return GitHubCreateDeploymentProtectionRulePayloadBuilder.builder()
                .integrationId(3_000_000_000L)
                .build();
    }

    public static GitHubCreateDeploymentStatusPayload createDeploymentStatusPayload() {
        return GitHubCreateDeploymentStatusPayloadBuilder.builder()
                .state(GitHubDeploymentStatusState.ERROR)
                .targetUrl("target_url")
                .logUrl("log_url")
                .description("description")
                .environment("environment")
                .environmentUrl("environment_url")
                .autoInactive(true)
                .build();
    }

    public static GitHubCreateOrUpdateEnvironmentPayload createOrUpdateEnvironmentPayload() {
        return GitHubCreateOrUpdateEnvironmentPayloadBuilder.builder()
                .waitTimer(1)
                .preventSelfReview(true)
                .reviewers(OptionalNull.of(List.of(createOrUpdateEnvironmentReviewerPayload())))
                .deploymentBranchPolicy(OptionalNull.of(deploymentBranchPolicySettings()))
                .build();
    }

    public static GitHubCreateOrUpdateEnvironmentReviewerPayload createOrUpdateEnvironmentReviewerPayload() {
        return GitHubCreateOrUpdateEnvironmentReviewerPayloadBuilder.builder()
                .type(GitHubDeploymentReviewerType.USER)
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubCustomDeploymentRuleApp customDeploymentRuleApp() {
        return GitHubCustomDeploymentRuleAppBuilder.builder()
                .id(3_000_000_000L)
                .slug("my-custom-app")
                .integrationUrl("https://api.github.com/apps/custom-app-slug")
                .nodeId("MDQ6R2F0ZTM1MTU=")
                .build();
    }

    public static GitHubCustomDeploymentRuleIntegrationsPage customDeploymentRuleIntegrationsPage() {
        return GitHubCustomDeploymentRuleIntegrationsPageBuilder.builder()
                .totalCount(1)
                .availableCustomDeploymentProtectionRuleIntegrations(List.of(customDeploymentRuleApp()))
                .build();
    }

    public static GitHubDeploymentBranchPoliciesPage deploymentBranchPoliciesPage() {
        return GitHubDeploymentBranchPoliciesPageBuilder.builder()
                .totalCount(1)
                .branchPolicies(List.of(deploymentBranchPolicy()))
                .build();
    }

    public static GitHubDeploymentBranchPolicy deploymentBranchPolicy() {
        return GitHubDeploymentBranchPolicyBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDE2OkdhdGVCcmFuY2hQb2xpY3kzNjE0NzE=")
                .name("release/*")
                .type(GitHubDeploymentBranchPolicyType.BRANCH)
                .build();
    }

    public static GitHubDeploymentBranchPolicySettings deploymentBranchPolicySettings() {
        return GitHubDeploymentBranchPolicySettingsBuilder.builder()
                .protectedBranches(true)
                .customBranchPolicies(true)
                .build();
    }

    public static GitHubDeploymentMergedBranch deploymentMergedBranch() {
        return GitHubDeploymentMergedBranchBuilder.builder().message("message").build();
    }

    public static GitHubDeploymentProtectionRule deploymentProtectionRule() {
        return GitHubDeploymentProtectionRuleBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDQ6R2F0ZTM1MTU=")
                .enabled(true)
                .app(customDeploymentRuleApp())
                .build();
    }

    public static GitHubDeploymentProtectionRulesPage deploymentProtectionRulesPage() {
        return GitHubDeploymentProtectionRulesPageBuilder.builder()
                .totalCount(1)
                .customDeploymentProtectionRules(List.of(deploymentProtectionRule()))
                .build();
    }

    public static GitHubDeploymentStatus deploymentStatus() {
        return GitHubDeploymentStatusBuilder.builder()
                .url("https://api.github.com/repos/octocat/example/deployments/42/statuses/1")
                .id(3_000_000_000L)
                .nodeId("MDE2OkRlcGxveW1lbnRTdGF0dXMx")
                .state(GitHubDeploymentStatusState.ERROR)
                .creator(CommonCatalogFixtures.simpleUser())
                .description("Deployment finished successfully.")
                .environment("production")
                .targetUrl("https://example.com/deployment/42/output")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .deploymentUrl("https://api.github.com/repos/octocat/example/deployments/42")
                .repositoryUrl("https://api.github.com/repos/octocat/example")
                .environmentUrl("https://staging.example.com/")
                .logUrl("https://example.com/deployment/42/output")
                .performedViaGithubApp(CommonCatalogFixtures.integration())
                .build();
    }

    public static GitHubEnvironment environment() {
        return GitHubEnvironmentBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDExOkVudmlyb25tZW50NTY3ODA0Mjg=")
                .name("staging")
                .url("https://api.github.com/repos/github/hello-world/environments/staging")
                .htmlUrl("https://github.com/github/hello-world/deployments/activity_log?environments_filter=staging")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .protectionRules(List.of(environmentProtectionRule()))
                .deploymentBranchPolicy(deploymentBranchPolicySettings())
                .build();
    }

    public static GitHubEnvironmentProtectionRule environmentProtectionRule() {
        return GitHubEnvironmentProtectionRuleBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDQ6R2F0ZTM1MTU=")
                .type("branch_policy")
                .waitTimer(1)
                .build();
    }

    public static GitHubEnvironmentReviewerEntry environmentReviewerEntry() {
        return GitHubEnvironmentReviewerEntryBuilder.builder()
                .type(GitHubDeploymentReviewerType.USER)
                .reviewer(CommonCatalogFixtures.simpleUser())
                .build();
    }

    public static GitHubEnvironmentsPage environmentsPage() {
        return GitHubEnvironmentsPageBuilder.builder()
                .totalCount(1)
                .environments(List.of(environment()))
                .build();
    }

    public static GitHubListDeploymentsFilter listDeploymentsFilter() {
        return GitHubListDeploymentsFilterBuilder.builder()
                .sha("sha")
                .ref("ref")
                .task("task")
                .environment("environment")
                .build();
    }

    public static GitHubUpdateDeploymentBranchPolicyPayload updateDeploymentBranchPolicyPayload() {
        return GitHubUpdateDeploymentBranchPolicyPayloadBuilder.builder()
                .name("release/*")
                .build();
    }
}
