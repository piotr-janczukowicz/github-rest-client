package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitHubSetCopilotTeamCustomizationsResponseBuilder {

    private Map<String, GitHubSetCopilotTeamCustomizationsResponsePluginAssignment> pluginAssignments;
    private Map<String, Map<String, Object>> extraKnownMarketplaces;
    private Map<String, Object> additionalProperties;

    private GitHubSetCopilotTeamCustomizationsResponseBuilder() {}

    public static GitHubSetCopilotTeamCustomizationsResponseBuilder builder() {
        return new GitHubSetCopilotTeamCustomizationsResponseBuilder();
    }

    public static GitHubSetCopilotTeamCustomizationsResponseBuilder builder(final GitHubSetCopilotTeamCustomizationsResponse from) {
        return new GitHubSetCopilotTeamCustomizationsResponseBuilder()
                .pluginAssignments(from.pluginAssignments())
                .extraKnownMarketplaces(from.extraKnownMarketplaces())
                .additionalProperties(from.additionalProperties());
    }

    public GitHubSetCopilotTeamCustomizationsResponseBuilder pluginAssignments(final Map<String, GitHubSetCopilotTeamCustomizationsResponsePluginAssignment> pluginAssignments) {
        this.pluginAssignments = pluginAssignments;
        return this;
    }

    public GitHubSetCopilotTeamCustomizationsResponseBuilder extraKnownMarketplaces(final Map<String, Map<String, Object>> extraKnownMarketplaces) {
        this.extraKnownMarketplaces = extraKnownMarketplaces;
        return this;
    }

    public GitHubSetCopilotTeamCustomizationsResponseBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public GitHubSetCopilotTeamCustomizationsResponse build() {
        return new GitHubSetCopilotTeamCustomizationsResponse(pluginAssignments, extraKnownMarketplaces, additionalProperties);
    }
}
