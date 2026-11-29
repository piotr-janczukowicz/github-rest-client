package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeScanningDefaultSetupRunnerTypeTest
        extends AbstractOpenStringEnumTest<GitHubCodeScanningDefaultSetupRunnerType> {

    GitHubCodeScanningDefaultSetupRunnerTypeTest() {
        super(
                GitHubCodeScanningDefaultSetupRunnerType.class,
                GitHubCodeScanningDefaultSetupRunnerType::of,
                GitHubCodeScanningDefaultSetupRunnerType::value,
                "unknown-value",
                GitHubCodeScanningDefaultSetupRunnerType.UNRECOGNIZED);
    }
}
