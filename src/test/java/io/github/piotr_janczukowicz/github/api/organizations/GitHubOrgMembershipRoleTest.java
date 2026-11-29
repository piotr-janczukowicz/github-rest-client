package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrgMembershipRoleTest extends AbstractOpenStringEnumTest<GitHubOrgMembershipRole> {

    GitHubOrgMembershipRoleTest() {
        super(
                GitHubOrgMembershipRole.class,
                GitHubOrgMembershipRole::of,
                GitHubOrgMembershipRole::value,
                "unknown-value",
                GitHubOrgMembershipRole.UNRECOGNIZED);
    }
}
