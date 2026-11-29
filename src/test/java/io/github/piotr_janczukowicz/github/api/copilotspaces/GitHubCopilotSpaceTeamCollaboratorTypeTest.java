package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCopilotSpaceTeamCollaboratorTypeTest
        extends AbstractOpenStringEnumTest<GitHubCopilotSpaceTeamCollaboratorType> {

    GitHubCopilotSpaceTeamCollaboratorTypeTest() {
        super(
                GitHubCopilotSpaceTeamCollaboratorType.class,
                GitHubCopilotSpaceTeamCollaboratorType::of,
                GitHubCopilotSpaceTeamCollaboratorType::value,
                "unknown-value",
                GitHubCopilotSpaceTeamCollaboratorType.UNRECOGNIZED);
    }
}
