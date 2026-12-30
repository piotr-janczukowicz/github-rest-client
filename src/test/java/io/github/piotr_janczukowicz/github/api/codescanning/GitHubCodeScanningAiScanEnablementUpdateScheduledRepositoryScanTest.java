package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCodeScanningAiScanEnablementUpdateScheduledRepositoryScanTest
        extends AbstractClosedStringEnumTest<GitHubCodeScanningAiScanEnablementUpdateScheduledRepositoryScan> {

    GitHubCodeScanningAiScanEnablementUpdateScheduledRepositoryScanTest() {
        super(
                GitHubCodeScanningAiScanEnablementUpdateScheduledRepositoryScan.class,
                GitHubCodeScanningAiScanEnablementUpdateScheduledRepositoryScan::of,
                GitHubCodeScanningAiScanEnablementUpdateScheduledRepositoryScan::value,
                "unknown-value");
    }
}
