package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationBuilder {

    private long id;
    private String login;

    private GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationBuilder() {}

    public static GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationBuilder builder() {
        return new GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationBuilder();
    }

    public static GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationBuilder builder(final GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseOrganization from) {
        return new GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationBuilder()
                .id(from.id())
                .login(from.login());
    }

    public GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseOrganization build() {
        return new GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseOrganization(id, login);
    }
}
