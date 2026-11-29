package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubManageUpgradeDownloadStatusOrchestrationPhaseTest
        extends AbstractOpenStringEnumTest<GitHubManageUpgradeDownloadStatusOrchestrationPhase> {

    GitHubManageUpgradeDownloadStatusOrchestrationPhaseTest() {
        super(
                GitHubManageUpgradeDownloadStatusOrchestrationPhase.class,
                GitHubManageUpgradeDownloadStatusOrchestrationPhase::of,
                GitHubManageUpgradeDownloadStatusOrchestrationPhase::value,
                "unknown-value",
                GitHubManageUpgradeDownloadStatusOrchestrationPhase.UNRECOGNIZED);
    }
}
