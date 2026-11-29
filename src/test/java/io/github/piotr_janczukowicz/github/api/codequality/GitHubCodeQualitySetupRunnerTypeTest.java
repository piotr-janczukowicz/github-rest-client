package io.github.piotr_janczukowicz.github.api.codequality;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeQualitySetupRunnerTypeTest extends AbstractOpenStringEnumTest<GitHubCodeQualitySetupRunnerType> {

    GitHubCodeQualitySetupRunnerTypeTest() {
        super(
                GitHubCodeQualitySetupRunnerType.class,
                GitHubCodeQualitySetupRunnerType::of,
                GitHubCodeQualitySetupRunnerType::value,
                "unknown-value",
                GitHubCodeQualitySetupRunnerType.UNRECOGNIZED);
    }
}
