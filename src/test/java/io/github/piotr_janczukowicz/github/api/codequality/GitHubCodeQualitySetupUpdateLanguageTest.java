package io.github.piotr_janczukowicz.github.api.codequality;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCodeQualitySetupUpdateLanguageTest
        extends AbstractClosedStringEnumTest<GitHubCodeQualitySetupUpdateLanguage> {

    GitHubCodeQualitySetupUpdateLanguageTest() {
        super(
                GitHubCodeQualitySetupUpdateLanguage.class,
                GitHubCodeQualitySetupUpdateLanguage::of,
                GitHubCodeQualitySetupUpdateLanguage::value,
                "unknown-value");
    }
}
