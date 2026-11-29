package io.github.piotr_janczukowicz.github.api.collaborators;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryInvitationPermissionTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryInvitationPermission> {

    GitHubRepositoryInvitationPermissionTest() {
        super(
                GitHubRepositoryInvitationPermission.class,
                GitHubRepositoryInvitationPermission::of,
                GitHubRepositoryInvitationPermission::value,
                "unknown-value",
                GitHubRepositoryInvitationPermission.UNRECOGNIZED);
    }
}
