package io.github.piotr_janczukowicz.github.api.codequality;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeQualitySetupStateTest extends AbstractOpenStringEnumTest<GitHubCodeQualitySetupState> {

    GitHubCodeQualitySetupStateTest() {
        super(
                GitHubCodeQualitySetupState.class,
                GitHubCodeQualitySetupState::of,
                GitHubCodeQualitySetupState::value,
                "unknown-value",
                GitHubCodeQualitySetupState.UNRECOGNIZED);
    }
}
