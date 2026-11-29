package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeScanningAiScanPrScanTest extends AbstractOpenStringEnumTest<GitHubCodeScanningAiScanPrScan> {

    GitHubCodeScanningAiScanPrScanTest() {
        super(
                GitHubCodeScanningAiScanPrScan.class,
                GitHubCodeScanningAiScanPrScan::of,
                GitHubCodeScanningAiScanPrScan::value,
                "unknown-value",
                GitHubCodeScanningAiScanPrScan.UNRECOGNIZED);
    }
}
