package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubOrganizationPendingInvitationRoleTest
        extends AbstractClosedStringEnumTest<GitHubOrganizationPendingInvitationRole> {

    GitHubOrganizationPendingInvitationRoleTest() {
        super(
                GitHubOrganizationPendingInvitationRole.class,
                GitHubOrganizationPendingInvitationRole::of,
                GitHubOrganizationPendingInvitationRole::value,
                "unknown-value");
    }
}
