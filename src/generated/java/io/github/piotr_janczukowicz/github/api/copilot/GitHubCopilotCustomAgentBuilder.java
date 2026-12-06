package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCopilotCustomAgentBuilder {

    private String name;
    private String filePath;
    private String url;

    private GitHubCopilotCustomAgentBuilder() {}

    public static GitHubCopilotCustomAgentBuilder builder() {
        return new GitHubCopilotCustomAgentBuilder();
    }

    public static GitHubCopilotCustomAgentBuilder builder(final GitHubCopilotCustomAgent from) {
        return new GitHubCopilotCustomAgentBuilder()
                .name(from.name())
                .filePath(from.filePath())
                .url(from.url());
    }

    public GitHubCopilotCustomAgentBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCopilotCustomAgentBuilder filePath(final String filePath) {
        this.filePath = filePath;
        return this;
    }

    public GitHubCopilotCustomAgentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCopilotCustomAgent build() {
        return new GitHubCopilotCustomAgent(name, filePath, url);
    }
}
