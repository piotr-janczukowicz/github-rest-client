package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCodeScanningAlertSetStateTest extends AbstractClosedStringEnumTest<GitHubCodeScanningAlertSetState> {

    GitHubCodeScanningAlertSetStateTest() {
        super(
                GitHubCodeScanningAlertSetState.class,
                GitHubCodeScanningAlertSetState::of,
                GitHubCodeScanningAlertSetState::value,
                "unknown-value");
    }
}
