package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitHubSetCopilotTeamCustomizationsPayloadBuilder {

    private Map<String, GitHubSetCopilotTeamCustomizationsPluginAssignment> pluginAssignments;
    private Map<String, Map<String, Object>> extraKnownMarketplaces;
    private Map<String, Object> additionalProperties;

    private GitHubSetCopilotTeamCustomizationsPayloadBuilder() {}

    public static GitHubSetCopilotTeamCustomizationsPayloadBuilder builder() {
        return new GitHubSetCopilotTeamCustomizationsPayloadBuilder();
    }

    public static GitHubSetCopilotTeamCustomizationsPayloadBuilder builder(final GitHubSetCopilotTeamCustomizationsPayload from) {
        return new GitHubSetCopilotTeamCustomizationsPayloadBuilder()
                .pluginAssignments(from.pluginAssignments())
                .extraKnownMarketplaces(from.extraKnownMarketplaces())
                .additionalProperties(from.additionalProperties());
    }

    public GitHubSetCopilotTeamCustomizationsPayloadBuilder pluginAssignments(final Map<String, GitHubSetCopilotTeamCustomizationsPluginAssignment> pluginAssignments) {
        this.pluginAssignments = pluginAssignments;
        return this;
    }

    public GitHubSetCopilotTeamCustomizationsPayloadBuilder extraKnownMarketplaces(final Map<String, Map<String, Object>> extraKnownMarketplaces) {
        this.extraKnownMarketplaces = extraKnownMarketplaces;
        return this;
    }

    public GitHubSetCopilotTeamCustomizationsPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public GitHubSetCopilotTeamCustomizationsPayload build() {
        return new GitHubSetCopilotTeamCustomizationsPayload(pluginAssignments, extraKnownMarketplaces, additionalProperties);
    }
}
