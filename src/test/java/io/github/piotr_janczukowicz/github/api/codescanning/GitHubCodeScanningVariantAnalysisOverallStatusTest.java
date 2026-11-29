package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeScanningVariantAnalysisOverallStatusTest
        extends AbstractOpenStringEnumTest<GitHubCodeScanningVariantAnalysisOverallStatus> {

    GitHubCodeScanningVariantAnalysisOverallStatusTest() {
        super(
                GitHubCodeScanningVariantAnalysisOverallStatus.class,
                GitHubCodeScanningVariantAnalysisOverallStatus::of,
                GitHubCodeScanningVariantAnalysisOverallStatus::value,
                "unknown-value",
                GitHubCodeScanningVariantAnalysisOverallStatus.UNRECOGNIZED);
    }
}
