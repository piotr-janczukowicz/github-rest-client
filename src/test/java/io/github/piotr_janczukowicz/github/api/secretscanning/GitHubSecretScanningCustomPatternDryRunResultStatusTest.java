package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSecretScanningCustomPatternDryRunResultStatusTest
        extends AbstractOpenStringEnumTest<GitHubSecretScanningCustomPatternDryRunResultStatus> {

    GitHubSecretScanningCustomPatternDryRunResultStatusTest() {
        super(
                GitHubSecretScanningCustomPatternDryRunResultStatus.class,
                GitHubSecretScanningCustomPatternDryRunResultStatus::of,
                GitHubSecretScanningCustomPatternDryRunResultStatus::value,
                "unknown-value",
                GitHubSecretScanningCustomPatternDryRunResultStatus.UNRECOGNIZED);
    }
}
