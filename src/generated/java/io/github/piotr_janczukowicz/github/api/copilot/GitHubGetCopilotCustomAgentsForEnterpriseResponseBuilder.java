package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGetCopilotCustomAgentsForEnterpriseResponseBuilder {

    private List<GitHubCopilotCustomAgent> customAgents;

    private GitHubGetCopilotCustomAgentsForEnterpriseResponseBuilder() {}

    public static GitHubGetCopilotCustomAgentsForEnterpriseResponseBuilder builder() {
        return new GitHubGetCopilotCustomAgentsForEnterpriseResponseBuilder();
    }

    public static GitHubGetCopilotCustomAgentsForEnterpriseResponseBuilder builder(final GitHubGetCopilotCustomAgentsForEnterpriseResponse from) {
        return new GitHubGetCopilotCustomAgentsForEnterpriseResponseBuilder()
                .customAgents(from.customAgents());
    }

    public GitHubGetCopilotCustomAgentsForEnterpriseResponseBuilder customAgents(final List<GitHubCopilotCustomAgent> customAgents) {
        this.customAgents = customAgents;
        return this;
    }

    public GitHubGetCopilotCustomAgentsForEnterpriseResponse build() {
        return new GitHubGetCopilotCustomAgentsForEnterpriseResponse(customAgents);
    }
}
