package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetCopilotCodingAgentPermissionsOrganizationPayloadBuilder {

    private GitHubCopilotCodingAgentEnabledRepositories enabledRepositories;

    private GitHubSetCopilotCodingAgentPermissionsOrganizationPayloadBuilder() {}

    public static GitHubSetCopilotCodingAgentPermissionsOrganizationPayloadBuilder builder() {
        return new GitHubSetCopilotCodingAgentPermissionsOrganizationPayloadBuilder();
    }

    public static GitHubSetCopilotCodingAgentPermissionsOrganizationPayloadBuilder builder(final GitHubSetCopilotCodingAgentPermissionsOrganizationPayload from) {
        return new GitHubSetCopilotCodingAgentPermissionsOrganizationPayloadBuilder()
                .enabledRepositories(from.enabledRepositories());
    }

    public GitHubSetCopilotCodingAgentPermissionsOrganizationPayloadBuilder enabledRepositories(final GitHubCopilotCodingAgentEnabledRepositories enabledRepositories) {
        this.enabledRepositories = enabledRepositories;
        return this;
    }

    public GitHubSetCopilotCodingAgentPermissionsOrganizationPayload build() {
        return new GitHubSetCopilotCodingAgentPermissionsOrganizationPayload(enabledRepositories);
    }
}
