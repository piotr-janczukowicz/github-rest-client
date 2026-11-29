package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSetCopilotTeamCustomizationsPluginAssignmentStateTest
        extends AbstractClosedStringEnumTest<GitHubSetCopilotTeamCustomizationsPluginAssignmentState> {

    GitHubSetCopilotTeamCustomizationsPluginAssignmentStateTest() {
        super(
                GitHubSetCopilotTeamCustomizationsPluginAssignmentState.class,
                GitHubSetCopilotTeamCustomizationsPluginAssignmentState::of,
                GitHubSetCopilotTeamCustomizationsPluginAssignmentState::value,
                "unknown-value");
    }
}
