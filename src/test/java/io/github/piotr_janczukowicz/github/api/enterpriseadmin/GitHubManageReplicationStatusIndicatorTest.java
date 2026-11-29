package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubManageReplicationStatusIndicatorTest
        extends AbstractOpenStringEnumTest<GitHubManageReplicationStatusIndicator> {

    GitHubManageReplicationStatusIndicatorTest() {
        super(
                GitHubManageReplicationStatusIndicator.class,
                GitHubManageReplicationStatusIndicator::of,
                GitHubManageReplicationStatusIndicator::value,
                "unknown-value",
                GitHubManageReplicationStatusIndicator.UNRECOGNIZED);
    }
}
