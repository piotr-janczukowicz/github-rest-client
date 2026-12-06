package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTaskByIdResponseCustomAgentBuilder {

    private String id;

    private GitHubGetTaskByIdResponseCustomAgentBuilder() {}

    public static GitHubGetTaskByIdResponseCustomAgentBuilder builder() {
        return new GitHubGetTaskByIdResponseCustomAgentBuilder();
    }

    public static GitHubGetTaskByIdResponseCustomAgentBuilder builder(final GitHubGetTaskByIdResponseCustomAgent from) {
        return new GitHubGetTaskByIdResponseCustomAgentBuilder()
                .id(from.id());
    }

    public GitHubGetTaskByIdResponseCustomAgentBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubGetTaskByIdResponseCustomAgent build() {
        return new GitHubGetTaskByIdResponseCustomAgent(id);
    }
}
