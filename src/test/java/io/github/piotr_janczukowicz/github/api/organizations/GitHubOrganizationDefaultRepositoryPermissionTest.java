package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubOrganizationDefaultRepositoryPermissionTest
        extends AbstractClosedStringEnumTest<GitHubOrganizationDefaultRepositoryPermission> {

    GitHubOrganizationDefaultRepositoryPermissionTest() {
        super(
                GitHubOrganizationDefaultRepositoryPermission.class,
                GitHubOrganizationDefaultRepositoryPermission::of,
                GitHubOrganizationDefaultRepositoryPermission::value,
                "unknown-value");
    }
}
