package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitHubGetCopilotTeamCustomizationsResponseBuilder {

    private Map<String, GitHubGetCopilotTeamCustomizationsPluginAssignment> pluginAssignments;
    private Map<String, Map<String, Object>> extraKnownMarketplaces;
    private Map<String, Object> additionalProperties;

    private GitHubGetCopilotTeamCustomizationsResponseBuilder() {}

    public static GitHubGetCopilotTeamCustomizationsResponseBuilder builder() {
        return new GitHubGetCopilotTeamCustomizationsResponseBuilder();
    }

    public static GitHubGetCopilotTeamCustomizationsResponseBuilder builder(final GitHubGetCopilotTeamCustomizationsResponse from) {
        return new GitHubGetCopilotTeamCustomizationsResponseBuilder()
                .pluginAssignments(from.pluginAssignments())
                .extraKnownMarketplaces(from.extraKnownMarketplaces())
                .additionalProperties(from.additionalProperties());
    }

    public GitHubGetCopilotTeamCustomizationsResponseBuilder pluginAssignments(final Map<String, GitHubGetCopilotTeamCustomizationsPluginAssignment> pluginAssignments) {
        this.pluginAssignments = pluginAssignments;
        return this;
    }

    public GitHubGetCopilotTeamCustomizationsResponseBuilder extraKnownMarketplaces(final Map<String, Map<String, Object>> extraKnownMarketplaces) {
        this.extraKnownMarketplaces = extraKnownMarketplaces;
        return this;
    }

    public GitHubGetCopilotTeamCustomizationsResponseBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public GitHubGetCopilotTeamCustomizationsResponse build() {
        return new GitHubGetCopilotTeamCustomizationsResponse(pluginAssignments, extraKnownMarketplaces, additionalProperties);
    }
}
