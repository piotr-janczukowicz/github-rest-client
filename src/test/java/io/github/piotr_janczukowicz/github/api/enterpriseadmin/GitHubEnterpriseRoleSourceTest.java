package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubEnterpriseRoleSourceTest extends AbstractOpenStringEnumTest<GitHubEnterpriseRoleSource> {

    GitHubEnterpriseRoleSourceTest() {
        super(
                GitHubEnterpriseRoleSource.class,
                GitHubEnterpriseRoleSource::of,
                GitHubEnterpriseRoleSource::value,
                "unknown-value",
                GitHubEnterpriseRoleSource.UNRECOGNIZED);
    }
}
