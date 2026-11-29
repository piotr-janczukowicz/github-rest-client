package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeScanningVariantAnalysisLanguageTest
        extends AbstractOpenStringEnumTest<GitHubCodeScanningVariantAnalysisLanguage> {

    GitHubCodeScanningVariantAnalysisLanguageTest() {
        super(
                GitHubCodeScanningVariantAnalysisLanguage.class,
                GitHubCodeScanningVariantAnalysisLanguage::of,
                GitHubCodeScanningVariantAnalysisLanguage::value,
                "unknown-value",
                GitHubCodeScanningVariantAnalysisLanguage.UNRECOGNIZED);
    }
}
