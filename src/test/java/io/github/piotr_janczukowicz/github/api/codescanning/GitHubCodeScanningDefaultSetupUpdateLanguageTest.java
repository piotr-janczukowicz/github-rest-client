package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCodeScanningDefaultSetupUpdateLanguageTest
        extends AbstractClosedStringEnumTest<GitHubCodeScanningDefaultSetupUpdateLanguage> {

    GitHubCodeScanningDefaultSetupUpdateLanguageTest() {
        super(
                GitHubCodeScanningDefaultSetupUpdateLanguage.class,
                GitHubCodeScanningDefaultSetupUpdateLanguage::of,
                GitHubCodeScanningDefaultSetupUpdateLanguage::value,
                "unknown-value");
    }
}
