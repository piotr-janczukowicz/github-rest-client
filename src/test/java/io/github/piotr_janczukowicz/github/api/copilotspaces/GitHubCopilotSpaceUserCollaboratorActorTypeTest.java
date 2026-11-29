package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCopilotSpaceUserCollaboratorActorTypeTest
        extends AbstractOpenStringEnumTest<GitHubCopilotSpaceUserCollaboratorActorType> {

    GitHubCopilotSpaceUserCollaboratorActorTypeTest() {
        super(
                GitHubCopilotSpaceUserCollaboratorActorType.class,
                GitHubCopilotSpaceUserCollaboratorActorType::of,
                GitHubCopilotSpaceUserCollaboratorActorType::value,
                "unknown-value",
                GitHubCopilotSpaceUserCollaboratorActorType.UNRECOGNIZED);
    }
}
