package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTaskByRepoAndIdResponseCustomAgentBuilder {

    private String id;

    private GitHubGetTaskByRepoAndIdResponseCustomAgentBuilder() {}

    public static GitHubGetTaskByRepoAndIdResponseCustomAgentBuilder builder() {
        return new GitHubGetTaskByRepoAndIdResponseCustomAgentBuilder();
    }

    public static GitHubGetTaskByRepoAndIdResponseCustomAgentBuilder builder(final GitHubGetTaskByRepoAndIdResponseCustomAgent from) {
        return new GitHubGetTaskByRepoAndIdResponseCustomAgentBuilder()
                .id(from.id());
    }

    public GitHubGetTaskByRepoAndIdResponseCustomAgentBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubGetTaskByRepoAndIdResponseCustomAgent build() {
        return new GitHubGetTaskByRepoAndIdResponseCustomAgent(id);
    }
}
