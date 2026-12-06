package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListAvailableRepoAutomationToolsResponseToolGroupToolBuilder {

    private String id;
    private String title;
    private String description;
    private GitHubListAvailableRepoAutomationToolsResponseToolGroupToolScope scope;

    private GitHubListAvailableRepoAutomationToolsResponseToolGroupToolBuilder() {}

    public static GitHubListAvailableRepoAutomationToolsResponseToolGroupToolBuilder builder() {
        return new GitHubListAvailableRepoAutomationToolsResponseToolGroupToolBuilder();
    }

    public static GitHubListAvailableRepoAutomationToolsResponseToolGroupToolBuilder builder(final GitHubListAvailableRepoAutomationToolsResponseToolGroupTool from) {
        return new GitHubListAvailableRepoAutomationToolsResponseToolGroupToolBuilder()
                .id(from.id())
                .title(from.title())
                .description(from.description())
                .scope(from.scope());
    }

    public GitHubListAvailableRepoAutomationToolsResponseToolGroupToolBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubListAvailableRepoAutomationToolsResponseToolGroupToolBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubListAvailableRepoAutomationToolsResponseToolGroupToolBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubListAvailableRepoAutomationToolsResponseToolGroupToolBuilder scope(final GitHubListAvailableRepoAutomationToolsResponseToolGroupToolScope scope) {
        this.scope = scope;
        return this;
    }

    public GitHubListAvailableRepoAutomationToolsResponseToolGroupTool build() {
        return new GitHubListAvailableRepoAutomationToolsResponseToolGroupTool(id, title, description, scope);
    }
}
