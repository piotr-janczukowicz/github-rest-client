package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeScanningDefaultSetupLanguageTest
        extends AbstractOpenStringEnumTest<GitHubCodeScanningDefaultSetupLanguage> {

    GitHubCodeScanningDefaultSetupLanguageTest() {
        super(
                GitHubCodeScanningDefaultSetupLanguage.class,
                GitHubCodeScanningDefaultSetupLanguage::of,
                GitHubCodeScanningDefaultSetupLanguage::value,
                "unknown-value",
                GitHubCodeScanningDefaultSetupLanguage.UNRECOGNIZED);
    }
}
