package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubListAvailableRepoAutomationToolsResponseToolGroupBuilder {

    private String id;
    private String title;
    private List<GitHubListAvailableRepoAutomationToolsResponseToolGroupTool> tools;

    private GitHubListAvailableRepoAutomationToolsResponseToolGroupBuilder() {}

    public static GitHubListAvailableRepoAutomationToolsResponseToolGroupBuilder builder() {
        return new GitHubListAvailableRepoAutomationToolsResponseToolGroupBuilder();
    }

    public static GitHubListAvailableRepoAutomationToolsResponseToolGroupBuilder builder(final GitHubListAvailableRepoAutomationToolsResponseToolGroup from) {
        return new GitHubListAvailableRepoAutomationToolsResponseToolGroupBuilder()
                .id(from.id())
                .title(from.title())
                .tools(from.tools());
    }

    public GitHubListAvailableRepoAutomationToolsResponseToolGroupBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubListAvailableRepoAutomationToolsResponseToolGroupBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubListAvailableRepoAutomationToolsResponseToolGroupBuilder tools(final List<GitHubListAvailableRepoAutomationToolsResponseToolGroupTool> tools) {
        this.tools = tools;
        return this;
    }

    public GitHubListAvailableRepoAutomationToolsResponseToolGroup build() {
        return new GitHubListAvailableRepoAutomationToolsResponseToolGroup(id, title, tools);
    }
}
