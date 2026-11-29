package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeScanningAlertStateTest extends AbstractOpenStringEnumTest<GitHubCodeScanningAlertState> {

    GitHubCodeScanningAlertStateTest() {
        super(
                GitHubCodeScanningAlertState.class,
                GitHubCodeScanningAlertState::of,
                GitHubCodeScanningAlertState::value,
                "unknown-value",
                GitHubCodeScanningAlertState.UNRECOGNIZED);
    }
}
