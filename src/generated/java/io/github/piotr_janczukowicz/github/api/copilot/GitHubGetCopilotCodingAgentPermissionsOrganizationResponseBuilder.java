package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetCopilotCodingAgentPermissionsOrganizationResponseBuilder {

    private GitHubCopilotCodingAgentEnabledRepositories enabledRepositories;
    private String selectedRepositoriesUrl;

    private GitHubGetCopilotCodingAgentPermissionsOrganizationResponseBuilder() {}

    public static GitHubGetCopilotCodingAgentPermissionsOrganizationResponseBuilder builder() {
        return new GitHubGetCopilotCodingAgentPermissionsOrganizationResponseBuilder();
    }

    public static GitHubGetCopilotCodingAgentPermissionsOrganizationResponseBuilder builder(final GitHubGetCopilotCodingAgentPermissionsOrganizationResponse from) {
        return new GitHubGetCopilotCodingAgentPermissionsOrganizationResponseBuilder()
                .enabledRepositories(from.enabledRepositories())
                .selectedRepositoriesUrl(from.selectedRepositoriesUrl());
    }

    public GitHubGetCopilotCodingAgentPermissionsOrganizationResponseBuilder enabledRepositories(final GitHubCopilotCodingAgentEnabledRepositories enabledRepositories) {
        this.enabledRepositories = enabledRepositories;
        return this;
    }

    public GitHubGetCopilotCodingAgentPermissionsOrganizationResponseBuilder selectedRepositoriesUrl(final String selectedRepositoriesUrl) {
        this.selectedRepositoriesUrl = selectedRepositoriesUrl;
        return this;
    }

    public GitHubGetCopilotCodingAgentPermissionsOrganizationResponse build() {
        return new GitHubGetCopilotCodingAgentPermissionsOrganizationResponse(enabledRepositories, selectedRepositoriesUrl);
    }
}
