package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCustomRepositoryRoleUpdateBaseRoleTest
        extends AbstractClosedStringEnumTest<GitHubCustomRepositoryRoleUpdateBaseRole> {

    GitHubCustomRepositoryRoleUpdateBaseRoleTest() {
        super(
                GitHubCustomRepositoryRoleUpdateBaseRole.class,
                GitHubCustomRepositoryRoleUpdateBaseRole::of,
                GitHubCustomRepositoryRoleUpdateBaseRole::value,
                "unknown-value");
    }
}
