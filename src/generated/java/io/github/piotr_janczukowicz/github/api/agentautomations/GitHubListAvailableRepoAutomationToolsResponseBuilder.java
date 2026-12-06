package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubListAvailableRepoAutomationToolsResponseBuilder {

    private List<GitHubListAvailableRepoAutomationToolsResponseToolGroup> toolGroups;
    private List<GitHubListAvailableRepoAutomationToolsResponseMcpServer> mcpServers;

    private GitHubListAvailableRepoAutomationToolsResponseBuilder() {}

    public static GitHubListAvailableRepoAutomationToolsResponseBuilder builder() {
        return new GitHubListAvailableRepoAutomationToolsResponseBuilder();
    }

    public static GitHubListAvailableRepoAutomationToolsResponseBuilder builder(final GitHubListAvailableRepoAutomationToolsResponse from) {
        return new GitHubListAvailableRepoAutomationToolsResponseBuilder()
                .toolGroups(from.toolGroups())
                .mcpServers(from.mcpServers());
    }

    public GitHubListAvailableRepoAutomationToolsResponseBuilder toolGroups(final List<GitHubListAvailableRepoAutomationToolsResponseToolGroup> toolGroups) {
        this.toolGroups = toolGroups;
        return this;
    }

    public GitHubListAvailableRepoAutomationToolsResponseBuilder mcpServers(final List<GitHubListAvailableRepoAutomationToolsResponseMcpServer> mcpServers) {
        this.mcpServers = mcpServers;
        return this;
    }

    public GitHubListAvailableRepoAutomationToolsResponse build() {
        return new GitHubListAvailableRepoAutomationToolsResponse(toolGroups, mcpServers);
    }
}
