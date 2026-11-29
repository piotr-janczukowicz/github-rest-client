package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubGetCopilotCloudAgentConfigurationResponse(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Map<String, Object> mcpConfiguration,
        GitHubCopilotCloudAgentEnabledTools enabledTools,
        boolean requireActionsWorkflowApproval,
        boolean isFirewallEnabled,
        boolean isFirewallRecommendedAllowlistEnabled,
        List<String> customAllowlist,
        boolean isAutomationsEnabled,
        boolean requireWriteAccessForAutomationTriggers) {
    public GitHubGetCopilotCloudAgentConfigurationResponse {
        requireNonNull(enabledTools, "enabledTools");
        requireNonNull(customAllowlist, "customAllowlist");
    }
}
