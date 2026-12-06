package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubListAvailableRepoAutomationToolsResponseMcpServerBuilder {

    private String name;
    private List<GitHubListAvailableRepoAutomationToolsResponseMcpServerTool> tools;
    private boolean supportsWildcard;

    private GitHubListAvailableRepoAutomationToolsResponseMcpServerBuilder() {}

    public static GitHubListAvailableRepoAutomationToolsResponseMcpServerBuilder builder() {
        return new GitHubListAvailableRepoAutomationToolsResponseMcpServerBuilder();
    }

    public static GitHubListAvailableRepoAutomationToolsResponseMcpServerBuilder builder(final GitHubListAvailableRepoAutomationToolsResponseMcpServer from) {
        return new GitHubListAvailableRepoAutomationToolsResponseMcpServerBuilder()
                .name(from.name())
                .tools(from.tools())
                .supportsWildcard(from.supportsWildcard());
    }

    public GitHubListAvailableRepoAutomationToolsResponseMcpServerBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubListAvailableRepoAutomationToolsResponseMcpServerBuilder tools(final List<GitHubListAvailableRepoAutomationToolsResponseMcpServerTool> tools) {
        this.tools = tools;
        return this;
    }

    public GitHubListAvailableRepoAutomationToolsResponseMcpServerBuilder supportsWildcard(final boolean supportsWildcard) {
        this.supportsWildcard = supportsWildcard;
        return this;
    }

    public GitHubListAvailableRepoAutomationToolsResponseMcpServer build() {
        return new GitHubListAvailableRepoAutomationToolsResponseMcpServer(name, tools, supportsWildcard);
    }
}
