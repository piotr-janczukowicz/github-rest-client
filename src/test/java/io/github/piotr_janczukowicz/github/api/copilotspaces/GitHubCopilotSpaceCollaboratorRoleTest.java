package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCopilotSpaceCollaboratorRoleTest extends AbstractOpenStringEnumTest<GitHubCopilotSpaceCollaboratorRole> {

    GitHubCopilotSpaceCollaboratorRoleTest() {
        super(
                GitHubCopilotSpaceCollaboratorRole.class,
                GitHubCopilotSpaceCollaboratorRole::of,
                GitHubCopilotSpaceCollaboratorRole::value,
                "unknown-value",
                GitHubCopilotSpaceCollaboratorRole.UNRECOGNIZED);
    }
}
