package io.github.piotr_janczukowicz.github.api.codequality;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCodeQualitySetupUpdateRunnerTypeTest
        extends AbstractClosedStringEnumTest<GitHubCodeQualitySetupUpdateRunnerType> {

    GitHubCodeQualitySetupUpdateRunnerTypeTest() {
        super(
                GitHubCodeQualitySetupUpdateRunnerType.class,
                GitHubCodeQualitySetupUpdateRunnerType::of,
                GitHubCodeQualitySetupUpdateRunnerType::value,
                "unknown-value");
    }
}
