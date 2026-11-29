package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeScanningVariantAnalysisFailureReasonTest
        extends AbstractOpenStringEnumTest<GitHubCodeScanningVariantAnalysisFailureReason> {

    GitHubCodeScanningVariantAnalysisFailureReasonTest() {
        super(
                GitHubCodeScanningVariantAnalysisFailureReason.class,
                GitHubCodeScanningVariantAnalysisFailureReason::of,
                GitHubCodeScanningVariantAnalysisFailureReason::value,
                "unknown-value",
                GitHubCodeScanningVariantAnalysisFailureReason.UNRECOGNIZED);
    }
}
