package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeScanningVariantAnalysisStatusTest
        extends AbstractOpenStringEnumTest<GitHubCodeScanningVariantAnalysisStatus> {

    GitHubCodeScanningVariantAnalysisStatusTest() {
        super(
                GitHubCodeScanningVariantAnalysisStatus.class,
                GitHubCodeScanningVariantAnalysisStatus::of,
                GitHubCodeScanningVariantAnalysisStatus::value,
                "unknown-value",
                GitHubCodeScanningVariantAnalysisStatus.UNRECOGNIZED);
    }
}
