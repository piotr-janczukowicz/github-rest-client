package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubGetCopilotCloudAgentConfigurationResponseBuilder {

    private Map<String, Object> mcpConfiguration;
    private GitHubCopilotCloudAgentEnabledTools enabledTools;
    private boolean requireActionsWorkflowApproval;
    private boolean isFirewallEnabled;
    private boolean isFirewallRecommendedAllowlistEnabled;
    private List<String> customAllowlist;
    private boolean isAutomationsEnabled;
    private boolean requireWriteAccessForAutomationTriggers;

    private GitHubGetCopilotCloudAgentConfigurationResponseBuilder() {}

    public static GitHubGetCopilotCloudAgentConfigurationResponseBuilder builder() {
        return new GitHubGetCopilotCloudAgentConfigurationResponseBuilder();
    }

    public static GitHubGetCopilotCloudAgentConfigurationResponseBuilder builder(final GitHubGetCopilotCloudAgentConfigurationResponse from) {
        return new GitHubGetCopilotCloudAgentConfigurationResponseBuilder()
                .mcpConfiguration(from.mcpConfiguration())
                .enabledTools(from.enabledTools())
                .requireActionsWorkflowApproval(from.requireActionsWorkflowApproval())
                .isFirewallEnabled(from.isFirewallEnabled())
                .isFirewallRecommendedAllowlistEnabled(from.isFirewallRecommendedAllowlistEnabled())
                .customAllowlist(from.customAllowlist())
                .isAutomationsEnabled(from.isAutomationsEnabled())
                .requireWriteAccessForAutomationTriggers(from.requireWriteAccessForAutomationTriggers());
    }

    public GitHubGetCopilotCloudAgentConfigurationResponseBuilder mcpConfiguration(final Map<String, Object> mcpConfiguration) {
        this.mcpConfiguration = mcpConfiguration;
        return this;
    }

    public GitHubGetCopilotCloudAgentConfigurationResponseBuilder enabledTools(final GitHubCopilotCloudAgentEnabledTools enabledTools) {
        this.enabledTools = enabledTools;
        return this;
    }

    public GitHubGetCopilotCloudAgentConfigurationResponseBuilder requireActionsWorkflowApproval(final boolean requireActionsWorkflowApproval) {
        this.requireActionsWorkflowApproval = requireActionsWorkflowApproval;
        return this;
    }

    public GitHubGetCopilotCloudAgentConfigurationResponseBuilder isFirewallEnabled(final boolean isFirewallEnabled) {
        this.isFirewallEnabled = isFirewallEnabled;
        return this;
    }

    public GitHubGetCopilotCloudAgentConfigurationResponseBuilder isFirewallRecommendedAllowlistEnabled(final boolean isFirewallRecommendedAllowlistEnabled) {
        this.isFirewallRecommendedAllowlistEnabled = isFirewallRecommendedAllowlistEnabled;
        return this;
    }

    public GitHubGetCopilotCloudAgentConfigurationResponseBuilder customAllowlist(final List<String> customAllowlist) {
        this.customAllowlist = customAllowlist;
        return this;
    }

    public GitHubGetCopilotCloudAgentConfigurationResponseBuilder isAutomationsEnabled(final boolean isAutomationsEnabled) {
        this.isAutomationsEnabled = isAutomationsEnabled;
        return this;
    }

    public GitHubGetCopilotCloudAgentConfigurationResponseBuilder requireWriteAccessForAutomationTriggers(final boolean requireWriteAccessForAutomationTriggers) {
        this.requireWriteAccessForAutomationTriggers = requireWriteAccessForAutomationTriggers;
        return this;
    }

    public GitHubGetCopilotCloudAgentConfigurationResponse build() {
        return new GitHubGetCopilotCloudAgentConfigurationResponse(mcpConfiguration, enabledTools, requireActionsWorkflowApproval, isFirewallEnabled, isFirewallRecommendedAllowlistEnabled, customAllowlist, isAutomationsEnabled, requireWriteAccessForAutomationTriggers);
    }
}
