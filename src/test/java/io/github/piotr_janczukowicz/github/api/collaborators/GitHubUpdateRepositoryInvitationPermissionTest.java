package io.github.piotr_janczukowicz.github.api.collaborators;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateRepositoryInvitationPermissionTest
        extends AbstractClosedStringEnumTest<GitHubUpdateRepositoryInvitationPermission> {

    GitHubUpdateRepositoryInvitationPermissionTest() {
        super(
                GitHubUpdateRepositoryInvitationPermission.class,
                GitHubUpdateRepositoryInvitationPermission::of,
                GitHubUpdateRepositoryInvitationPermission::value,
                "unknown-value");
    }
}
