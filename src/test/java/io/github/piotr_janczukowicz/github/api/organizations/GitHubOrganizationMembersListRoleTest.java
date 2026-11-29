package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubOrganizationMembersListRoleTest extends AbstractClosedStringEnumTest<GitHubOrganizationMembersListRole> {

    GitHubOrganizationMembersListRoleTest() {
        super(
                GitHubOrganizationMembersListRole.class,
                GitHubOrganizationMembersListRole::of,
                GitHubOrganizationMembersListRole::value,
                "unknown-value");
    }
}
