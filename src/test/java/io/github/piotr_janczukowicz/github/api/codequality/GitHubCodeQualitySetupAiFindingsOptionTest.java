package io.github.piotr_janczukowicz.github.api.codequality;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeQualitySetupAiFindingsOptionTest
        extends AbstractOpenStringEnumTest<GitHubCodeQualitySetupAiFindingsOption> {

    GitHubCodeQualitySetupAiFindingsOptionTest() {
        super(
                GitHubCodeQualitySetupAiFindingsOption.class,
                GitHubCodeQualitySetupAiFindingsOption::of,
                GitHubCodeQualitySetupAiFindingsOption::value,
                "unknown-value",
                GitHubCodeQualitySetupAiFindingsOption.UNRECOGNIZED);
    }
}
