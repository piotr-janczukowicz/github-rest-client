package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCustomRepositoryRoleCreateBaseRoleTest
        extends AbstractClosedStringEnumTest<GitHubCustomRepositoryRoleCreateBaseRole> {

    GitHubCustomRepositoryRoleCreateBaseRoleTest() {
        super(
                GitHubCustomRepositoryRoleCreateBaseRole.class,
                GitHubCustomRepositoryRoleCreateBaseRole::of,
                GitHubCustomRepositoryRoleCreateBaseRole::value,
                "unknown-value");
    }
}
