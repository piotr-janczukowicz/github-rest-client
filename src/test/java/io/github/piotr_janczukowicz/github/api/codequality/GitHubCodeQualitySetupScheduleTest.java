package io.github.piotr_janczukowicz.github.api.codequality;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeQualitySetupScheduleTest extends AbstractOpenStringEnumTest<GitHubCodeQualitySetupSchedule> {

    GitHubCodeQualitySetupScheduleTest() {
        super(
                GitHubCodeQualitySetupSchedule.class,
                GitHubCodeQualitySetupSchedule::of,
                GitHubCodeQualitySetupSchedule::value,
                "unknown-value",
                GitHubCodeQualitySetupSchedule.UNRECOGNIZED);
    }
}
