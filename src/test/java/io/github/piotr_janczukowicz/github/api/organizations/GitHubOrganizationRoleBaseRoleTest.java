package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrganizationRoleBaseRoleTest extends AbstractOpenStringEnumTest<GitHubOrganizationRoleBaseRole> {

    GitHubOrganizationRoleBaseRoleTest() {
        super(
                GitHubOrganizationRoleBaseRole.class,
                GitHubOrganizationRoleBaseRole::of,
                GitHubOrganizationRoleBaseRole::value,
                "unknown-value",
                GitHubOrganizationRoleBaseRole.UNRECOGNIZED);
    }
}
