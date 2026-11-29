package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubEnterpriseRoleAssignmentTest extends AbstractOpenStringEnumTest<GitHubEnterpriseRoleAssignment> {

    GitHubEnterpriseRoleAssignmentTest() {
        super(
                GitHubEnterpriseRoleAssignment.class,
                GitHubEnterpriseRoleAssignment::of,
                GitHubEnterpriseRoleAssignment::value,
                "unknown-value",
                GitHubEnterpriseRoleAssignment.UNRECOGNIZED);
    }
}
