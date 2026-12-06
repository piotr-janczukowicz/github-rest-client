package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationBuilder {

    private Long id;
    private String login;
    private String avatarUrl;

    private GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationBuilder() {}

    public static GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationBuilder builder() {
        return new GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationBuilder();
    }

    public static GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationBuilder builder(final GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseOrganization from) {
        return new GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationBuilder()
                .id(from.id())
                .login(from.login())
                .avatarUrl(from.avatarUrl());
    }

    public GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseOrganization build() {
        return new GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseOrganization(id, login, avatarUrl);
    }
}
