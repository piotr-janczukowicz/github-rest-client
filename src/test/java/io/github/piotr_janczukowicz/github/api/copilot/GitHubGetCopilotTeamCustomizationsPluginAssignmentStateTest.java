package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetCopilotTeamCustomizationsPluginAssignmentStateTest
        extends AbstractOpenStringEnumTest<GitHubGetCopilotTeamCustomizationsPluginAssignmentState> {

    GitHubGetCopilotTeamCustomizationsPluginAssignmentStateTest() {
        super(
                GitHubGetCopilotTeamCustomizationsPluginAssignmentState.class,
                GitHubGetCopilotTeamCustomizationsPluginAssignmentState::of,
                GitHubGetCopilotTeamCustomizationsPluginAssignmentState::value,
                "unknown-value",
                GitHubGetCopilotTeamCustomizationsPluginAssignmentState.UNRECOGNIZED);
    }
}
