package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubManageClusterRoleTest extends AbstractOpenStringEnumTest<GitHubManageClusterRole> {

    GitHubManageClusterRoleTest() {
        super(
                GitHubManageClusterRole.class,
                GitHubManageClusterRole::of,
                GitHubManageClusterRole::value,
                "unknown-value",
                GitHubManageClusterRole.UNRECOGNIZED);
    }
}
