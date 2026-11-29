package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubManageUpgradeStatusStatusTest extends AbstractOpenStringEnumTest<GitHubManageUpgradeStatusStatus> {

    GitHubManageUpgradeStatusStatusTest() {
        super(
                GitHubManageUpgradeStatusStatus.class,
                GitHubManageUpgradeStatusStatus::of,
                GitHubManageUpgradeStatusStatus::value,
                "unknown-value",
                GitHubManageUpgradeStatusStatus.UNRECOGNIZED);
    }
}
