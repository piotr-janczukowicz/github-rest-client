package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubManageUpgradeStatusPreUpgradeStatusTest
        extends AbstractOpenStringEnumTest<GitHubManageUpgradeStatusPreUpgradeStatus> {

    GitHubManageUpgradeStatusPreUpgradeStatusTest() {
        super(
                GitHubManageUpgradeStatusPreUpgradeStatus.class,
                GitHubManageUpgradeStatusPreUpgradeStatus::of,
                GitHubManageUpgradeStatusPreUpgradeStatus::value,
                "unknown-value",
                GitHubManageUpgradeStatusPreUpgradeStatus.UNRECOGNIZED);
    }
}
