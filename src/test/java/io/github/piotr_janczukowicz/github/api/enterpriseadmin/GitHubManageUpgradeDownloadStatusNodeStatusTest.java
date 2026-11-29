package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubManageUpgradeDownloadStatusNodeStatusTest
        extends AbstractOpenStringEnumTest<GitHubManageUpgradeDownloadStatusNodeStatus> {

    GitHubManageUpgradeDownloadStatusNodeStatusTest() {
        super(
                GitHubManageUpgradeDownloadStatusNodeStatus.class,
                GitHubManageUpgradeDownloadStatusNodeStatus::of,
                GitHubManageUpgradeDownloadStatusNodeStatus::value,
                "unknown-value",
                GitHubManageUpgradeDownloadStatusNodeStatus.UNRECOGNIZED);
    }
}
