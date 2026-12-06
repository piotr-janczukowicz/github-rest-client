package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetCopilotTeamCustomizationsPluginAssignmentBuilder {

    private GitHubGetCopilotTeamCustomizationsPluginAssignmentState state;

    private GitHubGetCopilotTeamCustomizationsPluginAssignmentBuilder() {}

    public static GitHubGetCopilotTeamCustomizationsPluginAssignmentBuilder builder() {
        return new GitHubGetCopilotTeamCustomizationsPluginAssignmentBuilder();
    }

    public static GitHubGetCopilotTeamCustomizationsPluginAssignmentBuilder builder(final GitHubGetCopilotTeamCustomizationsPluginAssignment from) {
        return new GitHubGetCopilotTeamCustomizationsPluginAssignmentBuilder()
                .state(from.state());
    }

    public GitHubGetCopilotTeamCustomizationsPluginAssignmentBuilder state(final GitHubGetCopilotTeamCustomizationsPluginAssignmentState state) {
        this.state = state;
        return this;
    }

    public GitHubGetCopilotTeamCustomizationsPluginAssignment build() {
        return new GitHubGetCopilotTeamCustomizationsPluginAssignment(state);
    }
}
