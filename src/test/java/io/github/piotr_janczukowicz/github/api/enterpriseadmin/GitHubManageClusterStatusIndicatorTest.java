package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubManageClusterStatusIndicatorTest extends AbstractOpenStringEnumTest<GitHubManageClusterStatusIndicator> {

    GitHubManageClusterStatusIndicatorTest() {
        super(
                GitHubManageClusterStatusIndicator.class,
                GitHubManageClusterStatusIndicator::of,
                GitHubManageClusterStatusIndicator::value,
                "unknown-value",
                GitHubManageClusterStatusIndicator.UNRECOGNIZED);
    }
}
