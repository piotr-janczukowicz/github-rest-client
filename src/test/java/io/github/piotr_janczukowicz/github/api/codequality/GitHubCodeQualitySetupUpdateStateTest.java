package io.github.piotr_janczukowicz.github.api.codequality;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCodeQualitySetupUpdateStateTest extends AbstractClosedStringEnumTest<GitHubCodeQualitySetupUpdateState> {

    GitHubCodeQualitySetupUpdateStateTest() {
        super(
                GitHubCodeQualitySetupUpdateState.class,
                GitHubCodeQualitySetupUpdateState::of,
                GitHubCodeQualitySetupUpdateState::value,
                "unknown-value");
    }
}
