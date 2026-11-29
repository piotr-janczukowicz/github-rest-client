package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubCopilotApi {

    private final LazyValue<GitHubCopilotCloudAgentManagementApi> cloudAgentManagement;
    private final LazyValue<GitHubCopilotCodeReviewApi> codeReview;
    private final LazyValue<GitHubCopilotCodingAgentManagementApi> codingAgentManagement;
    private final LazyValue<GitHubCopilotContentExclusionManagementApi> contentExclusionManagement;
    private final LazyValue<GitHubCopilotCustomAgentsApi> customAgents;
    private final LazyValue<GitHubCopilotFeaturePolicyManagementApi> featurePolicyManagement;
    private final LazyValue<GitHubCopilotModelPolicyManagementApi> modelPolicyManagement;
    private final LazyValue<GitHubCopilotTeamCustomizationsApi> teamCustomizations;
    private final LazyValue<GitHubCopilotUsageMetricsApi> usageMetrics;
    private final LazyValue<GitHubCopilotUserManagementApi> userManagement;

    public GitHubCopilotApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.cloudAgentManagement = new LazyValue<>(() -> new GitHubCopilotCloudAgentManagementApi(caller));
        this.codeReview = new LazyValue<>(() -> new GitHubCopilotCodeReviewApi(caller));
        this.codingAgentManagement = new LazyValue<>(() -> new GitHubCopilotCodingAgentManagementApi(caller));
        this.contentExclusionManagement = new LazyValue<>(() -> new GitHubCopilotContentExclusionManagementApi(caller));
        this.customAgents = new LazyValue<>(() -> new GitHubCopilotCustomAgentsApi(caller));
        this.featurePolicyManagement = new LazyValue<>(() -> new GitHubCopilotFeaturePolicyManagementApi(caller));
        this.modelPolicyManagement = new LazyValue<>(() -> new GitHubCopilotModelPolicyManagementApi(caller));
        this.teamCustomizations = new LazyValue<>(() -> new GitHubCopilotTeamCustomizationsApi(caller));
        this.usageMetrics = new LazyValue<>(() -> new GitHubCopilotUsageMetricsApi(caller));
        this.userManagement = new LazyValue<>(() -> new GitHubCopilotUserManagementApi(caller));
    }

    public GitHubCopilotCloudAgentManagementApi cloudAgentManagement() {
        return cloudAgentManagement.get();
    }

    public GitHubCopilotCodeReviewApi codeReview() {
        return codeReview.get();
    }

    public GitHubCopilotCodingAgentManagementApi codingAgentManagement() {
        return codingAgentManagement.get();
    }

    public GitHubCopilotContentExclusionManagementApi contentExclusionManagement() {
        return contentExclusionManagement.get();
    }

    public GitHubCopilotCustomAgentsApi customAgents() {
        return customAgents.get();
    }

    public GitHubCopilotFeaturePolicyManagementApi featurePolicyManagement() {
        return featurePolicyManagement.get();
    }

    public GitHubCopilotModelPolicyManagementApi modelPolicyManagement() {
        return modelPolicyManagement.get();
    }

    public GitHubCopilotTeamCustomizationsApi teamCustomizations() {
        return teamCustomizations.get();
    }

    public GitHubCopilotUsageMetricsApi usageMetrics() {
        return usageMetrics.get();
    }

    public GitHubCopilotUserManagementApi userManagement() {
        return userManagement.get();
    }
}
