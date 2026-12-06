package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListTasksTaskCustomAgentBuilder {

    private String id;

    private GitHubListTasksTaskCustomAgentBuilder() {}

    public static GitHubListTasksTaskCustomAgentBuilder builder() {
        return new GitHubListTasksTaskCustomAgentBuilder();
    }

    public static GitHubListTasksTaskCustomAgentBuilder builder(final GitHubListTasksTaskCustomAgent from) {
        return new GitHubListTasksTaskCustomAgentBuilder()
                .id(from.id());
    }

    public GitHubListTasksTaskCustomAgentBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubListTasksTaskCustomAgent build() {
        return new GitHubListTasksTaskCustomAgent(id);
    }
}
