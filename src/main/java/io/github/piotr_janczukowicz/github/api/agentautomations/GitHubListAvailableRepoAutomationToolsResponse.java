package io.github.piotr_janczukowicz.github.api.agentautomations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubListAvailableRepoAutomationToolsResponse(
        List<GitHubListAvailableRepoAutomationToolsResponseToolGroup> toolGroups,
        List<GitHubListAvailableRepoAutomationToolsResponseMcpServer> mcpServers) {
    public GitHubListAvailableRepoAutomationToolsResponse {
        requireNonNull(toolGroups, "toolGroups");
        requireNonNull(mcpServers, "mcpServers");
    }
}
