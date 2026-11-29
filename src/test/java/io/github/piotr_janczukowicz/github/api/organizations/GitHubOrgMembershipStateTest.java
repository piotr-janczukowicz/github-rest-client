package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrgMembershipStateTest extends AbstractOpenStringEnumTest<GitHubOrgMembershipState> {

    GitHubOrgMembershipStateTest() {
        super(
                GitHubOrgMembershipState.class,
                GitHubOrgMembershipState::of,
                GitHubOrgMembershipState::value,
                "unknown-value",
                GitHubOrgMembershipState.UNRECOGNIZED);
    }
}
