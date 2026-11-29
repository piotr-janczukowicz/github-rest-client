package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrganizationCustomRepositoryRoleBaseRoleTest
        extends AbstractOpenStringEnumTest<GitHubOrganizationCustomRepositoryRoleBaseRole> {

    GitHubOrganizationCustomRepositoryRoleBaseRoleTest() {
        super(
                GitHubOrganizationCustomRepositoryRoleBaseRole.class,
                GitHubOrganizationCustomRepositoryRoleBaseRole::of,
                GitHubOrganizationCustomRepositoryRoleBaseRole::value,
                "unknown-value",
                GitHubOrganizationCustomRepositoryRoleBaseRole.UNRECOGNIZED);
    }
}
