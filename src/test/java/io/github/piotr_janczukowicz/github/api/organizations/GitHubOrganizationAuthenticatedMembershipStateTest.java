package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubOrganizationAuthenticatedMembershipStateTest
        extends AbstractClosedStringEnumTest<GitHubOrganizationAuthenticatedMembershipState> {

    GitHubOrganizationAuthenticatedMembershipStateTest() {
        super(
                GitHubOrganizationAuthenticatedMembershipState.class,
                GitHubOrganizationAuthenticatedMembershipState::of,
                GitHubOrganizationAuthenticatedMembershipState::value,
                "unknown-value");
    }
}
