package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentBuilder {

    private GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentState state;

    private GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentBuilder() {}

    public static GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentBuilder builder() {
        return new GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentBuilder();
    }

    public static GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentBuilder builder(final GitHubSetCopilotTeamCustomizationsResponsePluginAssignment from) {
        return new GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentBuilder()
                .state(from.state());
    }

    public GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentBuilder state(final GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentState state) {
        this.state = state;
        return this;
    }

    public GitHubSetCopilotTeamCustomizationsResponsePluginAssignment build() {
        return new GitHubSetCopilotTeamCustomizationsResponsePluginAssignment(state);
    }
}
