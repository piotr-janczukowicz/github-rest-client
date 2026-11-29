package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCodeScanningDefaultSetupUpdateRunnerTypeTest
        extends AbstractClosedStringEnumTest<GitHubCodeScanningDefaultSetupUpdateRunnerType> {

    GitHubCodeScanningDefaultSetupUpdateRunnerTypeTest() {
        super(
                GitHubCodeScanningDefaultSetupUpdateRunnerType.class,
                GitHubCodeScanningDefaultSetupUpdateRunnerType::of,
                GitHubCodeScanningDefaultSetupUpdateRunnerType::value,
                "unknown-value");
    }
}
