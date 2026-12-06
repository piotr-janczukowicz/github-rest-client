package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListAvailableRepoAutomationToolsResponseMcpServerToolBuilder {

    private String id;

    private GitHubListAvailableRepoAutomationToolsResponseMcpServerToolBuilder() {}

    public static GitHubListAvailableRepoAutomationToolsResponseMcpServerToolBuilder builder() {
        return new GitHubListAvailableRepoAutomationToolsResponseMcpServerToolBuilder();
    }

    public static GitHubListAvailableRepoAutomationToolsResponseMcpServerToolBuilder builder(final GitHubListAvailableRepoAutomationToolsResponseMcpServerTool from) {
        return new GitHubListAvailableRepoAutomationToolsResponseMcpServerToolBuilder()
                .id(from.id());
    }

    public GitHubListAvailableRepoAutomationToolsResponseMcpServerToolBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubListAvailableRepoAutomationToolsResponseMcpServerTool build() {
        return new GitHubListAvailableRepoAutomationToolsResponseMcpServerTool(id);
    }
}
