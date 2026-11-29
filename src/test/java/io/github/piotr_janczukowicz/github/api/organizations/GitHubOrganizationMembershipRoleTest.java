package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubOrganizationMembershipRoleTest extends AbstractClosedStringEnumTest<GitHubOrganizationMembershipRole> {

    GitHubOrganizationMembershipRoleTest() {
        super(
                GitHubOrganizationMembershipRole.class,
                GitHubOrganizationMembershipRole::of,
                GitHubOrganizationMembershipRole::value,
                "unknown-value");
    }
}
