package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentStateTest
        extends AbstractOpenStringEnumTest<GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentState> {

    GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentStateTest() {
        super(
                GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentState.class,
                GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentState::of,
                GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentState::value,
                "unknown-value",
                GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentState.UNRECOGNIZED);
    }
}
