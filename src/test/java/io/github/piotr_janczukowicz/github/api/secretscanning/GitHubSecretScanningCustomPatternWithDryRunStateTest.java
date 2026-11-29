package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSecretScanningCustomPatternWithDryRunStateTest
        extends AbstractOpenStringEnumTest<GitHubSecretScanningCustomPatternWithDryRunState> {

    GitHubSecretScanningCustomPatternWithDryRunStateTest() {
        super(
                GitHubSecretScanningCustomPatternWithDryRunState.class,
                GitHubSecretScanningCustomPatternWithDryRunState::of,
                GitHubSecretScanningCustomPatternWithDryRunState::value,
                "unknown-value",
                GitHubSecretScanningCustomPatternWithDryRunState.UNRECOGNIZED);
    }
}
