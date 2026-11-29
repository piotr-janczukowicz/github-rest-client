package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrganizationRoleSourceTest extends AbstractOpenStringEnumTest<GitHubOrganizationRoleSource> {

    GitHubOrganizationRoleSourceTest() {
        super(
                GitHubOrganizationRoleSource.class,
                GitHubOrganizationRoleSource::of,
                GitHubOrganizationRoleSource::value,
                "unknown-value",
                GitHubOrganizationRoleSource.UNRECOGNIZED);
    }
}
