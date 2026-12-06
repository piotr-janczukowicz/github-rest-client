package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseBuilder {

    private GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseOrganization organization;
    private GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseRepository repository;

    private GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseBuilder() {}

    public static GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseBuilder builder() {
        return new GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseBuilder();
    }

    public static GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseBuilder builder(final GitHubGetCopilotCustomAgentsSourceForEnterpriseResponse from) {
        return new GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseBuilder()
                .organization(from.organization())
                .repository(from.repository());
    }

    public GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseBuilder organization(final GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseOrganization organization) {
        this.organization = organization;
        return this;
    }

    public GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseBuilder repository(final GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubGetCopilotCustomAgentsSourceForEnterpriseResponse build() {
        return new GitHubGetCopilotCustomAgentsSourceForEnterpriseResponse(organization, repository);
    }
}
