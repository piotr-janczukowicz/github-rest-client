package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateCollaboratorRoleTest extends AbstractClosedStringEnumTest<GitHubUpdateCollaboratorRole> {

    GitHubUpdateCollaboratorRoleTest() {
        super(
                GitHubUpdateCollaboratorRole.class,
                GitHubUpdateCollaboratorRole::of,
                GitHubUpdateCollaboratorRole::value,
                "unknown-value");
    }
}
