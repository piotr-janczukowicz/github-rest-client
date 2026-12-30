package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeScanningAiScanEnablementScheduledRepositoryScanTest
        extends AbstractOpenStringEnumTest<GitHubCodeScanningAiScanEnablementScheduledRepositoryScan> {

    GitHubCodeScanningAiScanEnablementScheduledRepositoryScanTest() {
        super(
                GitHubCodeScanningAiScanEnablementScheduledRepositoryScan.class,
                GitHubCodeScanningAiScanEnablementScheduledRepositoryScan::of,
                GitHubCodeScanningAiScanEnablementScheduledRepositoryScan::value,
                "unknown-value",
                GitHubCodeScanningAiScanEnablementScheduledRepositoryScan.UNRECOGNIZED);
    }
}
