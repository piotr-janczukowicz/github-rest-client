package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateTaskInRepoResponseCustomAgentBuilder {

    private String id;

    private GitHubCreateTaskInRepoResponseCustomAgentBuilder() {}

    public static GitHubCreateTaskInRepoResponseCustomAgentBuilder builder() {
        return new GitHubCreateTaskInRepoResponseCustomAgentBuilder();
    }

    public static GitHubCreateTaskInRepoResponseCustomAgentBuilder builder(final GitHubCreateTaskInRepoResponseCustomAgent from) {
        return new GitHubCreateTaskInRepoResponseCustomAgentBuilder()
                .id(from.id());
    }

    public GitHubCreateTaskInRepoResponseCustomAgentBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubCreateTaskInRepoResponseCustomAgent build() {
        return new GitHubCreateTaskInRepoResponseCustomAgent(id);
    }
}
