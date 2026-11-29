package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubOrganizationInvitationRoleTest extends AbstractClosedStringEnumTest<GitHubOrganizationInvitationRole> {

    GitHubOrganizationInvitationRoleTest() {
        super(
                GitHubOrganizationInvitationRole.class,
                GitHubOrganizationInvitationRole::of,
                GitHubOrganizationInvitationRole::value,
                "unknown-value");
    }
}
