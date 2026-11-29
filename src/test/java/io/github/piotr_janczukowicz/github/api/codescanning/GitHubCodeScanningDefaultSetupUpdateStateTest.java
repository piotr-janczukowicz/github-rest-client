package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCodeScanningDefaultSetupUpdateStateTest
        extends AbstractClosedStringEnumTest<GitHubCodeScanningDefaultSetupUpdateState> {

    GitHubCodeScanningDefaultSetupUpdateStateTest() {
        super(
                GitHubCodeScanningDefaultSetupUpdateState.class,
                GitHubCodeScanningDefaultSetupUpdateState::of,
                GitHubCodeScanningDefaultSetupUpdateState::value,
                "unknown-value");
    }
}
