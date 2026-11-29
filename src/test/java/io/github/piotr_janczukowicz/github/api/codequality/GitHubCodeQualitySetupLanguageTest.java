package io.github.piotr_janczukowicz.github.api.codequality;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeQualitySetupLanguageTest extends AbstractOpenStringEnumTest<GitHubCodeQualitySetupLanguage> {

    GitHubCodeQualitySetupLanguageTest() {
        super(
                GitHubCodeQualitySetupLanguage.class,
                GitHubCodeQualitySetupLanguage::of,
                GitHubCodeQualitySetupLanguage::value,
                "unknown-value",
                GitHubCodeQualitySetupLanguage.UNRECOGNIZED);
    }
}
