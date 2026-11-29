package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCustomOrganizationRoleCreateBaseRoleTest
        extends AbstractClosedStringEnumTest<GitHubCustomOrganizationRoleCreateBaseRole> {

    GitHubCustomOrganizationRoleCreateBaseRoleTest() {
        super(
                GitHubCustomOrganizationRoleCreateBaseRole.class,
                GitHubCustomOrganizationRoleCreateBaseRole::of,
                GitHubCustomOrganizationRoleCreateBaseRole::value,
                "unknown-value");
    }
}
