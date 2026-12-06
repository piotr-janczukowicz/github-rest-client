package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetCopilotCustomAgentsSourceForEnterprisePayloadBuilder {

    private long organizationId;
    private Boolean createRuleset;

    private GitHubSetCopilotCustomAgentsSourceForEnterprisePayloadBuilder() {}

    public static GitHubSetCopilotCustomAgentsSourceForEnterprisePayloadBuilder builder() {
        return new GitHubSetCopilotCustomAgentsSourceForEnterprisePayloadBuilder();
    }

    public static GitHubSetCopilotCustomAgentsSourceForEnterprisePayloadBuilder builder(final GitHubSetCopilotCustomAgentsSourceForEnterprisePayload from) {
        return new GitHubSetCopilotCustomAgentsSourceForEnterprisePayloadBuilder()
                .organizationId(from.organizationId())
                .createRuleset(from.createRuleset());
    }

    public GitHubSetCopilotCustomAgentsSourceForEnterprisePayloadBuilder organizationId(final long organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubSetCopilotCustomAgentsSourceForEnterprisePayloadBuilder createRuleset(final Boolean createRuleset) {
        this.createRuleset = createRuleset;
        return this;
    }

    public GitHubSetCopilotCustomAgentsSourceForEnterprisePayload build() {
        return new GitHubSetCopilotCustomAgentsSourceForEnterprisePayload(organizationId, createRuleset);
    }
}
