package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSecretScanningAlertStateTest extends AbstractOpenStringEnumTest<GitHubSecretScanningAlertState> {

    GitHubSecretScanningAlertStateTest() {
        super(
                GitHubSecretScanningAlertState.class,
                GitHubSecretScanningAlertState::of,
                GitHubSecretScanningAlertState::value,
                "unknown-value",
                GitHubSecretScanningAlertState.UNRECOGNIZED);
    }
}
