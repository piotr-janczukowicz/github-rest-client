package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubManageUpgradeDownloadStatusStatusTest
        extends AbstractOpenStringEnumTest<GitHubManageUpgradeDownloadStatusStatus> {

    GitHubManageUpgradeDownloadStatusStatusTest() {
        super(
                GitHubManageUpgradeDownloadStatusStatus.class,
                GitHubManageUpgradeDownloadStatusStatus::of,
                GitHubManageUpgradeDownloadStatusStatus::value,
                "unknown-value",
                GitHubManageUpgradeDownloadStatusStatus.UNRECOGNIZED);
    }
}
