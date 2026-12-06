package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListTasksForRepoTaskCustomAgentBuilder {

    private String id;

    private GitHubListTasksForRepoTaskCustomAgentBuilder() {}

    public static GitHubListTasksForRepoTaskCustomAgentBuilder builder() {
        return new GitHubListTasksForRepoTaskCustomAgentBuilder();
    }

    public static GitHubListTasksForRepoTaskCustomAgentBuilder builder(final GitHubListTasksForRepoTaskCustomAgent from) {
        return new GitHubListTasksForRepoTaskCustomAgentBuilder()
                .id(from.id());
    }

    public GitHubListTasksForRepoTaskCustomAgentBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubListTasksForRepoTaskCustomAgent build() {
        return new GitHubListTasksForRepoTaskCustomAgent(id);
    }
}
