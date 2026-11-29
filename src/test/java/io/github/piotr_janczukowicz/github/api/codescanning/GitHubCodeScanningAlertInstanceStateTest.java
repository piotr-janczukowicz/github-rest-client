package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeScanningAlertInstanceStateTest
        extends AbstractOpenStringEnumTest<GitHubCodeScanningAlertInstanceState> {

    GitHubCodeScanningAlertInstanceStateTest() {
        super(
                GitHubCodeScanningAlertInstanceState.class,
                GitHubCodeScanningAlertInstanceState::of,
                GitHubCodeScanningAlertInstanceState::value,
                "unknown-value",
                GitHubCodeScanningAlertInstanceState.UNRECOGNIZED);
    }
}
