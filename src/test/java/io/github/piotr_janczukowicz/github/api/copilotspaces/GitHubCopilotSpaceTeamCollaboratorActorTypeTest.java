package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCopilotSpaceTeamCollaboratorActorTypeTest
        extends AbstractOpenStringEnumTest<GitHubCopilotSpaceTeamCollaboratorActorType> {

    GitHubCopilotSpaceTeamCollaboratorActorTypeTest() {
        super(
                GitHubCopilotSpaceTeamCollaboratorActorType.class,
                GitHubCopilotSpaceTeamCollaboratorActorType::of,
                GitHubCopilotSpaceTeamCollaboratorActorType::value,
                "unknown-value",
                GitHubCopilotSpaceTeamCollaboratorActorType.UNRECOGNIZED);
    }
}
