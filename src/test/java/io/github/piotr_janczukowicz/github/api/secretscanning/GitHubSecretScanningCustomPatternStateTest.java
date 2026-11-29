package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSecretScanningCustomPatternStateTest
        extends AbstractOpenStringEnumTest<GitHubSecretScanningCustomPatternState> {

    GitHubSecretScanningCustomPatternStateTest() {
        super(
                GitHubSecretScanningCustomPatternState.class,
                GitHubSecretScanningCustomPatternState::of,
                GitHubSecretScanningCustomPatternState::value,
                "unknown-value",
                GitHubSecretScanningCustomPatternState.UNRECOGNIZED);
    }
}
