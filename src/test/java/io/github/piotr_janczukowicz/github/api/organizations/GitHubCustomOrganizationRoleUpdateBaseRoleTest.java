package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCustomOrganizationRoleUpdateBaseRoleTest
        extends AbstractClosedStringEnumTest<GitHubCustomOrganizationRoleUpdateBaseRole> {

    GitHubCustomOrganizationRoleUpdateBaseRoleTest() {
        super(
                GitHubCustomOrganizationRoleUpdateBaseRole.class,
                GitHubCustomOrganizationRoleUpdateBaseRole::of,
                GitHubCustomOrganizationRoleUpdateBaseRole::value,
                "unknown-value");
    }
}
