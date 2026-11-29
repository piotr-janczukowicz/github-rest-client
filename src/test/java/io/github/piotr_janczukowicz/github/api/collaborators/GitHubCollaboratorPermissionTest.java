package io.github.piotr_janczukowicz.github.api.collaborators;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCollaboratorPermissionTest extends AbstractClosedStringEnumTest<GitHubCollaboratorPermission> {

    GitHubCollaboratorPermissionTest() {
        super(
                GitHubCollaboratorPermission.class,
                GitHubCollaboratorPermission::of,
                GitHubCollaboratorPermission::value,
                "unknown-value");
    }
}
