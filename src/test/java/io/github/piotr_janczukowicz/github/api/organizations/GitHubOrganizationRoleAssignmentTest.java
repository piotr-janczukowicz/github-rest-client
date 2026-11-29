package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrganizationRoleAssignmentTest extends AbstractOpenStringEnumTest<GitHubOrganizationRoleAssignment> {

    GitHubOrganizationRoleAssignmentTest() {
        super(
                GitHubOrganizationRoleAssignment.class,
                GitHubOrganizationRoleAssignment::of,
                GitHubOrganizationRoleAssignment::value,
                "unknown-value",
                GitHubOrganizationRoleAssignment.UNRECOGNIZED);
    }
}
