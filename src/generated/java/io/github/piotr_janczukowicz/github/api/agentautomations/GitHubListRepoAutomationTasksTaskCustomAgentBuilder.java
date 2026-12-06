package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListRepoAutomationTasksTaskCustomAgentBuilder {

    private String id;

    private GitHubListRepoAutomationTasksTaskCustomAgentBuilder() {}

    public static GitHubListRepoAutomationTasksTaskCustomAgentBuilder builder() {
        return new GitHubListRepoAutomationTasksTaskCustomAgentBuilder();
    }

    public static GitHubListRepoAutomationTasksTaskCustomAgentBuilder builder(final GitHubListRepoAutomationTasksTaskCustomAgent from) {
        return new GitHubListRepoAutomationTasksTaskCustomAgentBuilder()
                .id(from.id());
    }

    public GitHubListRepoAutomationTasksTaskCustomAgentBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubListRepoAutomationTasksTaskCustomAgent build() {
        return new GitHubListRepoAutomationTasksTaskCustomAgent(id);
    }
}
