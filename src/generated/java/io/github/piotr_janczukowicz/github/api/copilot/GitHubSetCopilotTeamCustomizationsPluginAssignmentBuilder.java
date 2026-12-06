package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetCopilotTeamCustomizationsPluginAssignmentBuilder {

    private GitHubSetCopilotTeamCustomizationsPluginAssignmentState state;

    private GitHubSetCopilotTeamCustomizationsPluginAssignmentBuilder() {}

    public static GitHubSetCopilotTeamCustomizationsPluginAssignmentBuilder builder() {
        return new GitHubSetCopilotTeamCustomizationsPluginAssignmentBuilder();
    }

    public static GitHubSetCopilotTeamCustomizationsPluginAssignmentBuilder builder(final GitHubSetCopilotTeamCustomizationsPluginAssignment from) {
        return new GitHubSetCopilotTeamCustomizationsPluginAssignmentBuilder()
                .state(from.state());
    }

    public GitHubSetCopilotTeamCustomizationsPluginAssignmentBuilder state(final GitHubSetCopilotTeamCustomizationsPluginAssignmentState state) {
        this.state = state;
        return this;
    }

    public GitHubSetCopilotTeamCustomizationsPluginAssignment build() {
        return new GitHubSetCopilotTeamCustomizationsPluginAssignment(state);
    }
}
