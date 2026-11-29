package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeScanningDefaultSetupScheduleTest
        extends AbstractOpenStringEnumTest<GitHubCodeScanningDefaultSetupSchedule> {

    GitHubCodeScanningDefaultSetupScheduleTest() {
        super(
                GitHubCodeScanningDefaultSetupSchedule.class,
                GitHubCodeScanningDefaultSetupSchedule::of,
                GitHubCodeScanningDefaultSetupSchedule::value,
                "unknown-value",
                GitHubCodeScanningDefaultSetupSchedule.UNRECOGNIZED);
    }
}
