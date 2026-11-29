package io.github.piotr_janczukowicz.github.api.codequality;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCodeQualitySetupUpdateAiFindingsOptionTest
        extends AbstractClosedStringEnumTest<GitHubCodeQualitySetupUpdateAiFindingsOption> {

    GitHubCodeQualitySetupUpdateAiFindingsOptionTest() {
        super(
                GitHubCodeQualitySetupUpdateAiFindingsOption.class,
                GitHubCodeQualitySetupUpdateAiFindingsOption::of,
                GitHubCodeQualitySetupUpdateAiFindingsOption::value,
                "unknown-value");
    }
}
