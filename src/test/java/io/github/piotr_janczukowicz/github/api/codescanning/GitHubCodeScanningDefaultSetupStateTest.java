package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeScanningDefaultSetupStateTest extends AbstractOpenStringEnumTest<GitHubCodeScanningDefaultSetupState> {

    GitHubCodeScanningDefaultSetupStateTest() {
        super(
                GitHubCodeScanningDefaultSetupState.class,
                GitHubCodeScanningDefaultSetupState::of,
                GitHubCodeScanningDefaultSetupState::value,
                "unknown-value",
                GitHubCodeScanningDefaultSetupState.UNRECOGNIZED);
    }
}
