package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseBuilder {

    private GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseOrganization organization;
    private GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRepository repository;
    private GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRuleset ruleset;

    private GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseBuilder() {}

    public static GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseBuilder builder() {
        return new GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseBuilder();
    }

    public static GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseBuilder builder(final GitHubSetCopilotCustomAgentsSourceForEnterpriseResponse from) {
        return new GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseBuilder()
                .organization(from.organization())
                .repository(from.repository())
                .ruleset(from.ruleset());
    }

    public GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseBuilder organization(final GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseOrganization organization) {
        this.organization = organization;
        return this;
    }

    public GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseBuilder repository(final GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseBuilder ruleset(final GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRuleset ruleset) {
        this.ruleset = ruleset;
        return this;
    }

    public GitHubSetCopilotCustomAgentsSourceForEnterpriseResponse build() {
        return new GitHubSetCopilotCustomAgentsSourceForEnterpriseResponse(organization, repository, ruleset);
    }
}
